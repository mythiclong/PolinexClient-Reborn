#!/usr/bin/env python3
"""Run the real startup event registration in two isolated JVMs with a flag watchpoint."""
import argparse
import datetime as dt
import hashlib
import json
import os
from pathlib import Path
import shutil
import subprocess
import uuid

ROOT = Path(__file__).resolve().parents[2]
OWNER = 'me.octo.client.IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII'
EXPECTED = [
    'WATCH flag=false', 'closed-cold flag=false listeners=0',
    'WATCH flag=true', 'open-cold flag=true listeners=2',
    'open-repeat flag=true listeners=2',
    'WATCH flag=true', 'closed-after-registration flag=true listeners=2',
    'guard-open bus exception propagated by identity; flag=false',
    'WATCH flag=true', 'retry-after-failure flag=true listeners=2',
]


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--compiled', default='.analysis/fast-out-r2023-startup-d')
    args = parser.parse_args()
    classes = (ROOT / args.compiled).resolve()
    assert ROOT in classes.parents and (classes / (OWNER.replace('.', '/') + '.class')).is_file()
    home = ROOT / '.analysis' / 'tmp-r2023' / ('probe-' + uuid.uuid4().hex[:12])
    home.mkdir(parents=True)
    env = dict(os.environ, TEMP=str(home), TMP=str(home), TMPDIR=str(home))
    env.pop('JDK_JAVA_OPTIONS', None)
    env.pop('JAVA_TOOL_OPTIONS', None)
    javac = shutil.which('javac')
    assert javac
    env['R2023_JDK_INCLUDE'] = str(Path(javac).resolve().parents[1] / 'include')
    relative = lambda path: os.path.relpath(path, home).replace('\\', '/')
    now = lambda: dt.datetime.now(dt.timezone.utc).isoformat()
    sha = lambda data: hashlib.sha256(data).hexdigest()

    def run(cmd, limit=False, subst=None):
        start = now()
        p = subprocess.run(subst or cmd, cwd=home, env=env, capture_output=True, timeout=40)
        result = dict(cmd=cmd, started_utc=start, finished_utc=now(), exit_code=p.returncode,
                      stderr=p.stderr.decode('utf-8', errors='replace').splitlines())
        if limit:
            result['stdout_sha256'] = sha(p.stdout)
        else:
            result['stdout'] = p.stdout.decode('utf-8', errors='replace').splitlines()
        return result, p.stdout

    agent = ROOT / '.analysis/tools/r2023_registration_watch.c'
    probe = ROOT / '.analysis/tools/R2023StartupRegistrationProbe.java'
    cc = ['clang', '-shared', '-O2', '-I${R2023_JDK_INCLUDE}', '-I${R2023_JDK_INCLUDE}/win32',
          '-o', 'watch.dll', relative(agent)]
    compiled, _ = run(cc, subst=[x.replace('${R2023_JDK_INCLUDE}', env['R2023_JDK_INCLUDE']) for x in cc])
    assert compiled['exit_code'] == 0, compiled
    jars = (ROOT / '.analysis/cp.txt').read_text(encoding='utf-8').strip().split(';')
    assert jars and all(Path(jar).is_file() for jar in jars)
    archive = relative(ROOT / '.analysis/cracked.jar')
    flags = ['-XX:-UsePerfData', '-Djava.io.tmpdir=.', '-Duser.home=.']
    runs = {}
    disassembly = {}
    for key, prepend in [('original', []), ('rebuilt', [relative(classes)])]:
        info, raw = run(['javap', *['-J' + option for option in flags], '-p', '-s', '-c', '-cp', (prepend or [archive])[0], OWNER], limit=True)
        (home / (key + '.javap.txt')).write_bytes(raw)
        disassembly[key] = info
        jar_cp = ';'.join([*prepend, archive, *(relative(jar) for jar in jars)])
        options = [*flags, '-Xmx512m', '-XX:ActiveProcessorCount=2', '--enable-native-access=ALL-UNNAMED',
                   '-XX:ErrorFile=./hs_err_pid%p.log', '-agentpath:./watch.dll', '-cp', f'"{jar_cp}"', relative(probe)]
        argfile = home / (key + '.args')
        argfile.write_bytes(('\n'.join(options) + '\n').encode())
        runs[key], _ = run(['java', '@' + argfile.name])
        runs[key]['argfile_sha256'] = sha(argfile.read_bytes())
        runs[key]['arg_template'] = [*options[:-2], '<repository original/rebuilt classes and local Minecraft classpath>', options[-1]]
    passed = all(x['exit_code'] == 0 and not x['stderr'] for x in disassembly.values())
    passed &= all(x['exit_code'] == 0 and not x['stderr'] and x['stdout'] == EXPECTED for x in runs.values())
    print(json.dumps({'owner': OWNER, 'method': 'd()V', 'cwd': home.relative_to(ROOT).as_posix(),
                      'agent_source_sha256': sha(agent.read_bytes()), 'probe_sha256': sha(probe.read_bytes()),
                      'agent_compile': compiled, 'disassembly': disassembly, 'runs': runs, 'pass': passed}, indent=2))
    raise SystemExit(not passed)


if __name__ == '__main__':
    main()
