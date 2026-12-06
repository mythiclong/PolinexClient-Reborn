#!/usr/bin/env python3
"""R2019: compare the archived and rebuilt macro status initializer in separate JVMs."""
import argparse
import datetime as dt
import hashlib
import json
import os
from pathlib import Path
import re
import subprocess
import uuid

ROOT = Path(__file__).resolve().parents[2]
OWNER = 'me.octo.client.utils.IIllIIIlllllIlIIIIlIllllIIlIlllIlIllIlllllllIIIIlIlIIlIllIlIIllllIlllIlIIllIIlIlllIlI'
NOW = lambda: dt.datetime.now(dt.timezone.utc).isoformat()


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--compiled', default='.analysis/fast-out-r2019-final')
    args = parser.parse_args()
    classes = (ROOT / args.compiled).resolve()
    assert ROOT in classes.parents and (classes / (OWNER.replace('.', '/') + '.class')).is_file()
    home = ROOT / '.analysis' / 'tmp-r2019' / ('probe-' + uuid.uuid4().hex[:12])
    home.mkdir(parents=True)
    env = dict(os.environ, TEMP=str(home), TMP=str(home), TMPDIR=str(home))
    def run(cmd, timeout=30):
        start = NOW()
        p = subprocess.run(cmd, cwd=home, env=env, encoding='utf-8', errors='replace', capture_output=True, timeout=timeout)
        return {'cmd': cmd, 'started_utc': start, 'finished_utc': NOW(), 'exit_code': p.returncode,
                'stdout': p.stdout.splitlines(), 'stderr': p.stderr.splitlines()}

    jars = (ROOT / '.analysis/cp.txt').read_text(encoding='utf-8').strip().split(';')
    deps = [os.path.relpath(jar, home) for jar in jars if re.search(r'[/\\](kotlin-stdlib-[^/\\]*|gson-\d[^/\\]*)\.jar$', jar)]
    assert len(deps) == 2
    archive = ROOT / '.analysis/cracked.jar'
    probe = ROOT / '.analysis/tools/R2019MacroInitializerProbe.java'
    common = ['-XX:-UsePerfData', '-Djava.io.tmpdir=.']
    compiled = run(['javac', *['-J' + option for option in common], '-d', '.', os.path.relpath(probe, home)])
    assert compiled['exit_code'] == 0, compiled
    jvm = ['java', *common, '-Xmx192m', '-XX:ActiveProcessorCount=2', '-Duser.home=.', '-XX:ErrorFile=./hs_err_pid%p.log',
           '--enable-native-access=ALL-UNNAMED', '--add-opens=java.base/java.util.concurrent=ALL-UNNAMED']
    attempts = {}
    for key, prepend in [('original', []), ('rebuilt', [os.path.relpath(classes, home)])]:
        cp = ';'.join(['.', *prepend, os.path.relpath(archive, home), *deps])
        attempts[key] = run([*jvm, '-cp', cp, 'R2019MacroInitializerProbe'])
    passed = all(x['exit_code'] == 0 and not x['stderr'] and len(x['stdout']) == 3 for x in attempts.values())
    passed = passed and attempts['original']['stdout'] == attempts['rebuilt']['stdout']
    print(json.dumps({'owner': OWNER, 'probe_state': 'Unmodified original/rebuilt classes; separate JVMs. Probe checks cold initialization plus reflective re-entry with an inert executor sentinel.',
                      'source_probe_sha256': hashlib.sha256(probe.read_bytes()).hexdigest(),
                      'cwd': home.relative_to(ROOT).as_posix(), 'compile': compiled, 'runs': attempts, 'pass': passed}, indent=2))
    raise SystemExit(not passed)


if __name__ == '__main__':
    main()
