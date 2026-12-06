#!/usr/bin/env python3
"""Check the managed macro-status enum parser against the original in separate JVMs."""
import argparse
import datetime as dt
import hashlib
import json
import os
from pathlib import Path
import re
import subprocess
import uuid

from verify_r2020_macro_decoder import OWNER, ROOT

INNER = 'IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI'
GATE = 'me.octo.client.utils.IIllIlllIllIIlIIIIlIllIIlIlIIlIIlllllIlIlIllIIIllIIIIIIllllllllIIlIIllIIllIIllIlllIll'


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--compiled', default='.analysis/fast-out-r2021-status')
    args = parser.parse_args()
    classes = (ROOT / args.compiled).resolve()
    class_name = OWNER + '$' + INNER
    assert ROOT in classes.parents and (classes / (class_name.replace('.', '/') + '.class')).is_file()
    home = ROOT / '.analysis' / 'tmp-r2021' / ('probe-' + uuid.uuid4().hex[:12])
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
    probe = ROOT / '.analysis/tools/R2021MacroStatusProbe.java'
    flags = ['-XX:-UsePerfData', '-Djava.io.tmpdir=.', '-Duser.home=.']
    runs = {}
    disassembly = {}
    jvm = ['java', *flags, '-Xmx192m', '-XX:ErrorFile=./hs_err_pid%p.log', '--enable-native-access=ALL-UNNAMED']
    for key, primary in [('original', archive), ('rebuilt', relative(classes))]:
        for label, owner in [('status', class_name), ('gate', GATE + ('$' + INNER if key == 'original' else '$PXEvMid'))]:
            info, raw = run(['javap', *['-J' + option for option in flags], '-p', '-s', '-c', '-cp', primary, owner], limit=True)
            (home / (key + '-' + label + '.javap.txt')).write_bytes(raw)
            disassembly[key + '_' + label] = info
        runs[key], _ = run([*jvm, '-cp', ';'.join([primary, archive, *deps]), relative(probe), key])
    passed = all(x['exit_code'] == 0 and not x['stderr'] for x in [*runs.values(), *disassembly.values()])
    passed = passed and runs['original']['stdout'] == runs['rebuilt']['stdout'] and len(runs['original']['stdout']) == 1
    print(json.dumps({'owner': class_name, 'method': 'b(Ljava/lang/String;)L' + class_name.replace('.', '/') + ';',
                      'cwd': home.relative_to(ROOT).as_posix(), 'probe_sha256': hashlib.sha256(probe.read_bytes()).hexdigest(),
                      'disassembly': disassembly, 'runs': runs, 'pass': passed}, indent=2))
    raise SystemExit(not passed)


if __name__ == '__main__':
    main()
