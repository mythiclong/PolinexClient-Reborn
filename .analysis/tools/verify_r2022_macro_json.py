#!/usr/bin/env python3
"""Compare macro JSON ingress, partial writes and notification order in isolated JVMs."""
import argparse
import datetime as dt
import difflib
import hashlib
import json
import os
import re
import subprocess
import uuid

from verify_r2020_macro_decoder import OWNER, ROOT

INNER = 'llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll'
METHODS = ['(Lcom/google/gson/JsonObject;)V', '(Lcom/google/gson/JsonObject;)Lkotlin/Unit;',
           '(L' + OWNER.replace('.', '/') + '$' + INNER + ';)Ljava/lang/String;']


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--compiled', default='.analysis/fast-out-r2022-macro-json')
    args = parser.parse_args()
    classes = (ROOT / args.compiled).resolve()
    assert ROOT in classes.parents and (classes / (OWNER.replace('.', '/') + '.class')).is_file()
    home = ROOT / '.analysis' / 'tmp-r2022' / ('probe-' + uuid.uuid4().hex[:12])
    home.mkdir(parents=True)
    env = dict(os.environ, TEMP=str(home), TMP=str(home), TMPDIR=str(home))
    env.pop('JDK_JAVA_OPTIONS', None)
    env.pop('JAVA_TOOL_OPTIONS', None)
    now = lambda: dt.datetime.now(dt.timezone.utc).isoformat()
    relative = lambda path: os.path.relpath(path, home)

    def run(cmd, limit=False):
        start = now()
        p = subprocess.run(cmd, cwd=home, env=env, capture_output=True, timeout=30)
        result = dict(cmd=cmd, started_utc=start, finished_utc=now(), exit_code=p.returncode)
        if limit:
            result['stdout_sha256'] = hashlib.sha256(p.stdout).hexdigest()
        else:
            result['stdout'] = p.stdout.decode('utf-8', errors='replace').splitlines()
        result['stderr'] = p.stderr.decode('utf-8', errors='replace').splitlines()
        return result, p.stdout

    jars = (ROOT / '.analysis/cp.txt').read_text(encoding='utf-8').strip().split(';')
    deps = [relative(p) for p in jars if re.search(r'[/\\](kotlin-stdlib-[^/\\]*|gson-\d[^/\\]*)\.jar$', p)]
    assert len(deps) == 2
    archive = relative(ROOT / '.analysis/cracked.jar')
    flags = ['-XX:-UsePerfData', '-Djava.io.tmpdir=.', '-Duser.home=.']
    jvm = ['java', *flags, '-Xmx192m', '-XX:ErrorFile=./hs_err_pid%p.log', '--enable-native-access=ALL-UNNAMED']
    disassembly, cases = {}, {}
    for key, prepend in [('original', []), ('rebuilt', [relative(classes)])]:
        info, raw = run(['javap', *['-J' + option for option in flags], '-p', '-s', '-c', '-cp', (prepend or [archive])[0], OWNER], limit=True)
        (home / (key + '.javap.txt')).write_bytes(raw)
        bodies = raw.replace(b'\r\n', b'\n').split(b'\n\n')
        info['descriptor_native_flags'] = {}
        for desc in METHODS:
            match = [block for block in bodies if b'    descriptor: ' + desc.encode('ascii') + b'\n' in block or block.endswith(b'    descriptor: ' + desc.encode('ascii'))]
            assert len(match) == 1, (key, desc)
            declaration = match[0].split(b'\n', 1)[0]
            assert b' native ' in declaration if key == 'original' else b'    Code:' in match[0]
            info['descriptor_native_flags'][desc] = b' native ' in declaration
        disassembly[key] = info
        for name in ['R2022MacroNotificationProbe.java', 'R2022MacroJsonProbe.java']:
            probe = ROOT / '.analysis/tools' / name
            case = cases.setdefault(name, {'probe_sha256': hashlib.sha256(probe.read_bytes()).hexdigest(), 'runs': {}})
            case['runs'][key], _ = run([*jvm, '-cp', ';'.join([*prepend, archive, *deps]), relative(probe), OWNER])
    passed = all(x['exit_code'] == 0 and not x['stderr'] for x in disassembly.values())
    for case in cases.values():
        orig, rebuilt = (case['runs'][key] for key in ('original', 'rebuilt'))
        case['differences'] = list(difflib.unified_diff(orig['stdout'], rebuilt['stdout'], fromfile='original', tofile='rebuilt', lineterm=''))
        passed = passed and all(x['exit_code'] == 0 and not x['stderr'] for x in (orig, rebuilt)) and bool(orig['stdout']) and not case['differences']
    print(json.dumps({'owner': OWNER, 'methods': METHODS, 'cwd': home.relative_to(ROOT).as_posix(),
                      'disassembly': disassembly, 'cases': cases, 'pass': passed}, indent=2))
    raise SystemExit(not passed)


if __name__ == '__main__':
    main()
