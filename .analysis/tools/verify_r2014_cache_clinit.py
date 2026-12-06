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

SCRATCH = ROOT / '.analysis/tmp-r2014'


def run(cmd, cwd=SCRATCH):
    start = now()
    env = dict(os.environ, TEMP=str(SCRATCH), TMP=str(SCRATCH), TMPDIR=str(SCRATCH))
    result = subprocess.run(cmd, cwd=cwd, env=env, encoding='utf-8', errors='replace', capture_output=True)
    if result.returncode:
        raise RuntimeError(f'{cmd} exited {result.returncode}\n{result.stdout}\n{result.stderr}')
    return {'cmd': cmd, 'cwd': cwd.relative_to(ROOT).as_posix(), 'started_utc': start, 'finished_utc': now(),
            'exit_code': result.returncode, 'stdout': result.stdout.splitlines(), 'stderr': result.stderr.splitlines()}


def javap(cp, flags):
    cmd = ['javap', '-J-Duser.language=en', '-J-Duser.country=US', '-p', '-c', '-s', '-cp', cp, OWNER.replace('/', '.')]
    result = subprocess.run(cmd, check=True, cwd=ROOT, capture_output=True)
    # Assertions concern ASCII descriptors/opcodes. Ignore host-dependent string-display encoding.
    return cmd, result.stdout.decode('latin-1').replace('\r', '')


def seed(rva, size, offset):
    return bytes(c ^ k for c, k in zip(pe_bytes(rva, size), KEY[offset:])).decode('utf-16le')


def slots(original, size, key):
    mask = (0x43, 0x40, 0x68, 0x42, 0x58, 0x20, 0x5b)
    out = []
    while True:
        assert 0 < size <= len(original)
        value = ''.join(chr(ord(c) ^ key ^ mask[i % len(mask)]) for i, c in enumerate(original[:size]))
        out.append([size, hashlib.sha256(value.encode('utf-16le')).hexdigest()])
        if size == len(original):
            return out
        size, original = ord(original[size]), original[size+1:]


def main():
    SCRATCH.mkdir(exist_ok=True)
    orig_cmd, orig = javap('.analysis/cracked.jar', ['-p', '-c', '-s'])
    built_cmd, built = javap('.analysis/fast-out-r2014-final', ['-p', '-c', '-s'])
    assert 'static native void $jnicClinit();\n    descriptor: ()V' in orig
    body = built.split('  static void $jnicClinit();\n', 1)[1].split('\n\n', 1)[0]
    assert body.startswith('    descriptor: ()V\n    Code:')
    helper = built.split('  private static int polinex$expandCacheStrings(', 1)[1].split('\n\n', 1)[0]
    assert all(item in helper for item in ('String.substring:(II)Ljava/lang/String;', 'String.toCharArray:()[C', 'String."<init>":([C)V', 'String.intern:()Ljava/lang/String;'))
    assert 'iastore' not in helper and 'castore' in helper and 'aastore' in helper
    stores = re.findall(r'putstatic\s+#\d+\s+// Field (.*)', body)
    holder = text(0x15fb9d,106,0x38a68)
    minecraft_field = text(0x15fc08,85,0x38ad2)
    assert text(0x15fc5e,32,0x38b27) == 'Lnet/minecraft/client/Minecraft;'
    assert decode(bytes.fromhex('d8e491f68d9240737c805c2439'),0x2fb3b) == 'gameDirectory'
    assert decode(bytes.fromhex('37089cffb9af48e2d61a577e9ba6'),0x2fb48) == 'Ljava/io/File;'
    path_suffix = seed(0x154daa,46,0x270cb)
    assert path_suffix == '/polinex/pathfind-cache'
    gson = decode(pe_bytes(0x15cc78,13)+bytes.fromhex('81878d0ccae917'),0x2fbd0)
    assert gson == 'com/google/gson/Gson'
    assert decode(bytes.fromhex('0f07d5a58f97'),0x2fc23) + decode(bytes.fromhex('8b10bd'),0x2fc29) == '<init>()V'
    assert stores[:2] == ['a:[Ljava/lang/String;', 'b:[Ljava/lang/String;'] and len(stores)==4
    assert stores[2].endswith(':Ljava/lang/String;') and stores[3] == text(0x166418,85,0x34169) + ':L' + gson + ';'
    assert holder + '.' + minecraft_field + ':Lnet/minecraft/client/Minecraft;' in body
    assert 'Minecraft.gameDirectory:Ljava/io/File;' in body and 'File.getAbsolutePath:()Ljava/lang/String;' in body
    assert 'Gson."<init>":()V' in body
    assert state(0x26d65,0x9e8ec3a4)==13 and target(0x13907c,27)==0x10358c
    assert state(0x26fd3,0x0ceffb41)==-1 and target(0x13907c,13)==0x103784
    assert state(0x2701b,0x47226d4f)==-21 and target(0x139040,12)==0x104169
    assert state(0x27033,0x8544134c)==6 and target(0x13907c,20)==0x1044c4

    first = slots(seed(0x154b22,606,0x26d69),42,0x32)
    second = slots(seed(0x154d81,40,0x26fe7),11,0x47)
    assert (len(first),len(second)) == (13,2)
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
    existing = SCRATCH / 'fixture games' / 'case \u03a9'
    existing.mkdir(parents=True,exist_ok=True)
    marker = existing / 'keep.txt'
    marker.write_bytes(b'preserve this cache directory fixture\n')
    runs = []
    for directory, exists in [('missing-fixture-directory',False), (existing.relative_to(SCRATCH).as_posix(),True)]:
        assert (SCRATCH/directory).exists() == exists
        probe = run(['java','--enable-native-access=ALL-UNNAMED','-Xmx192m','-XX:ActiveProcessorCount=2','-Djava.io.tmpdir=.',
                     '-Dr2014.gameDir='+directory,'-cp',cp,'../tools/R2014CacheClinitProbe.java','../fast-out-r2014-final'])
        actual = [line.split()[2:] for line in probe['stdout'] if line.startswith('slot ')]
        assert actual == [[str(n),h] for n,h in first+second], actual
        assert probe['stdout'][-1] == f'OK gameDirExists={str(exists).lower()} poolInterns=15 nullSlots=15 gsonSamples=4 pathsEqual=true directoryTreeUnchanged=true'
        assert not probe['stderr'], probe['stderr']
        runs.append(probe)
    assert marker.read_bytes() == b'preserve this cache directory fixture\n'
    print(json.dumps({'owner':OWNER,'method':'$jnicClinit()V','native_range':['0x103447','0x104bbe'],
                      'pe_sha256':hashlib.sha256(PE).hexdigest(),'javap':[orig_cmd,built_cmd],
                      'pool_segments':[{'seed_rva':'0x154b22','key_offset':'0x26d69','lengths':[n for n,_ in first]},
                                       {'seed_rva':'0x154d81','key_offset':'0x26fe7','lengths':[n for n,_ in second]}],
                      'static_store_order':stores,'path_suffix':path_suffix,'fixture_compile':compile_result,'runs':runs},indent=2))


if __name__ == '__main__':
    main()
