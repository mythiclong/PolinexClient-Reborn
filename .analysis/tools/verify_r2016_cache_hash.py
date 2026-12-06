#!/usr/bin/env python3
"""Compare the archived native cache file hash with the managed reconstruction."""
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

SCRATCH = ROOT / '.analysis/tmp-r2016'


def run(cmd, cwd=SCRATCH):
    start = now()
    env = dict(os.environ, TEMP=str(SCRATCH), TMP=str(SCRATCH), TMPDIR=str(SCRATCH))
    result = subprocess.run(cmd, cwd=cwd, env=env, encoding='utf-8', errors='replace', capture_output=True)
    return {'cmd': cmd, 'cwd': cwd.relative_to(ROOT).as_posix(), 'started_utc': start, 'finished_utc': now(),
            'exit_code': result.returncode, 'stdout': result.stdout.splitlines(), 'stderr': result.stderr.splitlines()}


def javap(cp):
    cmd = ['javap', '-J-Duser.language=en', '-J-Duser.country=US', '-p', '-c', '-s', '-cp', cp, OWNER.replace('/', '.')]
    result = subprocess.run(cmd, check=True, cwd=ROOT, capture_output=True)
    # Assertions concern ASCII descriptors/opcodes. Ignore host-dependent string-display encoding.
    return cmd, result.stdout.decode('latin-1').replace('\r', '')



CASES = ('bytes', 'empty', 'unicode-\u03a9.txt', 'missing', 'directory', 'exists-throw',
         'path-throw', 'null', 'isfile-throw', 'error', 'null-message', 'fake-not-file',
         'provider-empty', 'provider-signed', 'provider-fail')


def main():
    import argparse
    parser = argparse.ArgumentParser()
    parser.add_argument('--original-only', action='store_true')
    parser.add_argument('--gate', type=int, choices=(0, 62))
    parser.add_argument('cases', nargs='*')
    args = parser.parse_args()
    SCRATCH.mkdir(exist_ok=True)
    fixture = SCRATCH/'fixture'
    fixture.mkdir(exist_ok=True)
    holder = text(0x15fb9d,106,0x38a68).rsplit('/',1)[1]
    field = text(0x15fc08,85,0x38ad2)
    gate = text(0x16606e,0x6a,0x37f83).rsplit('/',1)[1]
    sources = {
        'Minecraft.java': 'package net.minecraft.client; public final class Minecraft { public final java.io.File gameDirectory = new java.io.File("missing-fixture-directory"); }',
        holder+'.java': f'package me.octo.client.utils; public final class {holder} {{ public static final net.minecraft.client.Minecraft {field} = new net.minecraft.client.Minecraft(); }}',
        gate+'.java': f'package me.octo.client.utils; public final class {gate} {{ public static int calls; public static int d() {{ calls++; return Integer.getInteger("r2016.gate"); }} }}',
    }
    for name, content in sources.items():
        (fixture/name).write_bytes((content+'\n').encode())
    dep_cp = [os.path.relpath(p,SCRATCH) for p in (ROOT/'.analysis/cp.txt').read_text(encoding='utf-8').strip().split(';')
              if re.search(r'[/\\](asm-\d[^/\\]*|kotlin-stdlib-[^/\\]*|gson-\d[^/\\]*)\.jar$',p)]
    assert len(dep_cp)==3 and all(not Path(p).is_absolute() for p in dep_cp)
    compile_result = run(['javac','-J-Djava.io.tmpdir=.','-cp',';'.join(dep_cp),'-d','fixture-classes',
                          '../tools/R2016CacheHashProbe.java',*['fixture/'+name for name in sources]])
    assert compile_result['exit_code']==0,compile_result
    cp = ';'.join(['fixture-classes','../cracked.jar',*dep_cp])
    original_cmd, original = javap('.analysis/cracked.jar')
    assert 'private static native java.lang.String a(java.io.File);\n    descriptor: (Ljava/io/File;)Ljava/lang/String;' in original
    jvm = ['java','--enable-native-access=ALL-UNNAMED','-Xmx192m','-XX:ActiveProcessorCount=2',
           '-Djava.io.tmpdir=.','-Dstdout.encoding=UTF-8','-Dstderr.encoding=UTF-8']
    runs = []
    javap_commands = [original_cmd]
    failures = []
    if not args.original_only:
        built_cmd, built = javap('.analysis/fast-out-r2016-final')
        assert 'private static java.lang.String a(java.io.File);\n    descriptor: (Ljava/io/File;)Ljava/lang/String;\n    Code:' in built
        javap_commands.append(built_cmd)
    for value in (62,0) if args.gate is None else (args.gate,):
        for case in args.cases or CASES:
            base = [*jvm,f'-Dr2016.gate={value}','-cp',cp,'R2016CacheHashProbe',case]
            native = run(base)
            result = {'gate':value,'case':case,'original':native}
            if native['exit_code'] or len(native['stdout'])!=1 or ' calls=1 ' not in native['stdout'][0]:
                failures.append([value,case,'original'])
            if not args.original_only:
                managed = run([*base,'../fast-out-r2016-final'])
                result['rebuilt'] = managed
                if any(native[key] != managed[key] for key in ('exit_code','stdout','stderr')):
                    failures.append([value,case,'differential'])
            runs.append(result)
    print(json.dumps({'owner':OWNER,'method':'a(Ljava/io/File;)Ljava/lang/String;', 'native_range':['0xf8f14','0xfaecb'],
                      'pe_sha256':hashlib.sha256(PE).hexdigest(),'javap':javap_commands,
                      'fixture_compile':compile_result,'runs':runs,'failures':failures},indent=2))
    raise SystemExit(bool(failures))

if __name__ == '__main__':
    main()
