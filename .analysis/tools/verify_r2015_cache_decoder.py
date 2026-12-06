#!/usr/bin/env python3
"""Compare the archived native cache initializer with the managed reconstruction."""
import hashlib
import json
import os
from pathlib import Path
import re
import subprocess

from verify_r2008_startup_f import KEY, PE, ROOT, decode, pe_bytes, text
from verify_r2009_startup_submit import OWNER
from verify_r2010_cache_init import now
from verify_r2012_cache_resolver_dispatch import state, target

SCRATCH = ROOT / '.analysis/tmp-r2015'


def run(cmd, cwd=SCRATCH):
    start = now()
    env = dict(os.environ, TEMP=str(SCRATCH), TMP=str(SCRATCH), TMPDIR=str(SCRATCH))
    result = subprocess.run(cmd, cwd=cwd, env=env, encoding='utf-8', errors='replace', capture_output=True)
    if result.returncode:
        raise RuntimeError(f'{cmd} exited {result.returncode}\n{result.stdout}\n{result.stderr}')
    return {'cmd': cmd, 'cwd': cwd.relative_to(ROOT).as_posix(), 'started_utc': start, 'finished_utc': now(),
            'exit_code': result.returncode, 'stdout': result.stdout.splitlines(), 'stderr': result.stderr.splitlines()}


def javap(cp):
    cmd = ['javap', '-J-Duser.language=en', '-J-Duser.country=US', '-p', '-c', '-s', '-cp', cp, OWNER.replace('/', '.')]
    result = subprocess.run(cmd, check=True, cwd=ROOT, capture_output=True)
    # Assertions concern ASCII descriptors/opcodes. Ignore host-dependent string-display encoding.
    return cmd, result.stdout.decode('latin-1').replace('\r', '')


def main():
    import sys
    SCRATCH.mkdir(exist_ok=True)
    holder = text(0x15fb9d,106,0x38a68)
    minecraft_field = text(0x15fc08,85,0x38ad2)
    orig_cmd, orig = javap('.analysis/cracked.jar')
    built_cmd, built = javap('.analysis/fast-out-r2015-final')
    assert 'private static native java.lang.String a(int, int);\n    descriptor: (II)Ljava/lang/String;' in orig
    assert 'private static java.lang.String a(int, int);\n    descriptor: (II)Ljava/lang/String;\n    Code:' in built
    fixture = SCRATCH / 'fixture'
    fixture.mkdir(exist_ok=True)
    holder_short = holder.rsplit('/',1)[1]
    (fixture/'Minecraft.java').write_bytes(b'package net.minecraft.client; public final class Minecraft { public final java.io.File gameDirectory = new java.io.File(System.getProperty("r2014.gameDir")); }\n')
    (fixture/(holder_short+'.java')).write_bytes((f'package me.octo.client.utils; public final class {holder_short} {{ public static final net.minecraft.client.Minecraft {minecraft_field} = new net.minecraft.client.Minecraft(); }}\n').encode())
    compile_result = run(['javac', '-J-Djava.io.tmpdir=.', '-d', 'fixture-classes', 'fixture/Minecraft.java','fixture/'+holder_short+'.java'])
    dep_cp = [os.path.relpath(p,SCRATCH) for p in (ROOT/'.analysis/cp.txt').read_text(encoding='utf-8').strip().split(';')
              if re.search(r'[/\\](asm-\d[^/\\]*|kotlin-stdlib-[^/\\]*|gson-\d[^/\\]*)\.jar$',p)]
    assert all(not Path(p).is_absolute() for p in dep_cp) and len(dep_cp)==3
    cp = ';'.join(['fixture-classes','../cracked.jar',*dep_cp])
    runs = {}
    fixtures = {
        'valid': 'OK cold=2063 selectorCoverage=256 actualSlots=15 warmIdentity=4126',
        'empty': 'java.lang.ArrayIndexOutOfBoundsException: Array region 0..1 out of bounds for length 0',
        'oob': 'java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15',
        'null': 'java.lang.NullPointerException: null',
    }
    for case in sys.argv[1:] or fixtures:
        extra = [] if case == 'valid' else [case]
        result = run(['java','--enable-native-access=ALL-UNNAMED','-Xmx192m','-XX:ActiveProcessorCount=2',
                      '-Djava.io.tmpdir=.','-Dr2014.gameDir=missing-fixture-directory','-cp',cp,
                      '../tools/R2015CacheDecoderProbe.java','../fast-out-r2015-final',*extra])
        expected = fixtures[case]
        assert not result['stderr'], result['stderr']
        if case == 'valid':
            assert result['stdout'] == [expected], result['stdout']
        else:
            assert result['stdout'] == ['original=' + expected, 'rebuilt=' + expected], result['stdout']
        runs[case] = result
    print(json.dumps({'owner':OWNER,'method':'a(II)Ljava/lang/String;', 'native_range':['0x104d9f','0x10aa00'],
                      'pe_sha256':hashlib.sha256(PE).hexdigest(),'javap':[orig_cmd,built_cmd],
                      'fixture_compile':compile_result,'runs':runs},indent=2))


if __name__ == '__main__':
    main()
