#!/usr/bin/env python3
"""Compare the archived native cache resolver with the managed reconstruction."""
import hashlib
import json
import os
from pathlib import Path
import re
import subprocess

from verify_r2008_startup_f import KEY, PE, ROOT, decode, pe_bytes, text
from verify_r2009_startup_submit import OWNER
from verify_r2010_cache_init import now
from verify_r2012_cache_resolver_dispatch import ENUM

SCRATCH = ROOT / '.analysis/tmp-r2017'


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



HTTP = 'IllIIIIIIIllIlIlIllIlIlllllllIlIIlIllIlIlIIIIlIlIllllIIIIIllIllIIlIIIllllIIlllllIIllI'
HTTP_SOURCE = r'''
package me.octo.client.utils; public final class @HTTP@ { public static int calls;
 public static String arg; public static String d(String value) { calls++; arg=value; String mode=System.getProperty("r2017.http");
 return switch(mode) {case "throw" -> throw new IllegalStateException("fixture-http");case "error" -> throw new AssertionError("fixture-http-error");case "null" -> null; case "whitespace" -> " \t\n"; case "flag-null" -> "{\"upToDate\":null,\"data\":\"AQD/\"}"; case "flag-number" -> "{\"upToDate\":1,\"data\":\"AQD/\"}"; case "data-number" -> "{\"data\":12}"; case "array" -> "[]";case "empty" -> "";case "text" -> "fixture payload";case "current" -> "{\"upToDate\":true}"; case "update" -> "{\"upToDate\":false,\"data\":\"AQD/\"}";
 case "data" -> "{\"data\":\"AQD/\"}"; case "bad64" -> "{\"upToDate\":false,\"data\":\"@\"}"; case "data-null" -> "{\"upToDate\":false,\"data\":null}";
 case "new-empty" -> "{\"upToDate\":false,\"data\":\"\"}"; case "json-null" -> "null"; case "current-data" -> "{\"upToDate\":true,\"data\":\"AQD/\"}";case "json" -> "{\"fixture\":true}";default -> throw new AssertionError("unknown fixture "+mode);}; } }
'''

def fixtures():
    for gate in (0,62):
        for shape in ('missing','directory','target','base-file'):
            yield (gate,gate,shape,'null',False,0)
        for shape in ('missing','directory'):
            yield (gate,gate,shape,'null',True,0)
        for shape in ('missing','target'):
            for response in ('current','update','data','bad64','data-null','new-empty','json-null','current-data','empty','text','whitespace','json','throw','error'):
                yield (gate,gate,shape,response,False,0)
    for shape in ('target-directory','parent-file','base-file','target-empty'):
        yield (0,0,shape,'update',False,0)
    for response in ('flag-null','flag-number','data-number','array'):
        yield (0,0,'missing',response,False,0)
    yield (0,62,'target','update',False,0)
    yield (62,0,'target','update',False,0)
    for label in range(1,9):
        yield (0,0,'missing','update',False,label)


def main():
    import argparse
    import uuid
    from concurrent.futures import ThreadPoolExecutor
    parser = argparse.ArgumentParser()
    parser.add_argument('--original-only', action='store_true')
    parser.add_argument('--faults', action='store_true')
    parser.add_argument('--compiled', default='../fast-out-r2017-final')
    args = parser.parse_args()
    SCRATCH.mkdir(exist_ok=True)
    nonce = 'matrix-' + uuid.uuid4().hex[:12]
    home = SCRATCH/nonce
    home.mkdir()
    source = home/'fixture'
    source.mkdir()
    compiled = (SCRATCH/args.compiled).resolve()
    if not args.original_only:
        assert compiled.is_dir() and ROOT in compiled.parents
    holder = text(0x15fb9d,106,0x38a68).rsplit('/',1)[1]
    field = text(0x15fc08,85,0x38ad2)
    gate = text(0x16606e,0x6a,0x37f83).rsplit('/',1)[1]
    java = {
        'Minecraft.java': 'package net.minecraft.client; public final class Minecraft { public final java.io.File gameDirectory = new java.io.File(System.getProperty("r2017.fixture")); }',
        holder+'.java': f'package me.octo.client.utils; public final class {holder} {{ public static final net.minecraft.client.Minecraft {field} = new net.minecraft.client.Minecraft(); }}',
        gate+'.java': f'''package me.octo.client.utils; public final class {gate} {{
           public static int calls; public static int d() {{ return ++calls == 1 ? Integer.getInteger("r2017.gate") : Integer.getInteger("r2017.hashGate"); }} }}''',
        HTTP+'.java': HTTP_SOURCE.replace('@HTTP@',HTTP),
    }
    for name, body in java.items():
        (source/name).write_bytes((body+'\n').encode())
    dependencies = [os.path.relpath(p,home) for p in (ROOT/'.analysis/cp.txt').read_text(encoding='utf-8').strip().split(';')
                    if re.search(r'[/\\](asm-\d[^/\\]*|kotlin-stdlib-[^/\\]*|gson-\d[^/\\]*)\.jar$',p)]
    assert len(dependencies)==3 and all(not Path(p).is_absolute() for p in dependencies)
    compile_result = run(['javac','-J-Djava.io.tmpdir=.','-cp',';'.join(dependencies),'-d','fixture-classes',
                          '../../tools/R2017CacheResolverProbe.java',*['fixture/'+name for name in java]],home)
    assert compile_result['exit_code']==0,compile_result
    cp = ';'.join(['fixture-classes','../../cracked.jar',*dependencies])
    signature = 'java.io.File a('+ENUM.replace('/','.')+');\n    descriptor: (L'+ENUM+';)Ljava/io/File;'
    orig_cmd, orig = javap('.analysis/cracked.jar')
    assert 'public static native '+signature in orig
    commands = [orig_cmd]
    if not args.original_only:
        built_cmd, built = javap(compiled.relative_to(ROOT).as_posix())
        assert 'public static '+signature+'\n    Code:' in built
        commands.append(built_cmd)
    jvm = ['java','--enable-native-access=ALL-UNNAMED','-Xmx192m','-XX:ActiveProcessorCount=2',
           '-Djava.io.tmpdir=.','-Duser.home=.','-Dstdout.encoding=UTF-8','-Dstderr.encoding=UTF-8']

    def compare(entry):
        i,(value, hash_value, shape, response, null, label) = entry
        command = [*jvm,f'-Dr2017.gate={value}',f'-Dr2017.hashGate={hash_value}',f'-Dr2017.http={response}',
                   f'-Dr2017.null={str(null).lower()}',f'-Dr2017.region={label}','-cp',cp,'R2017CacheResolverProbe',shape]
        variants = [('original',[])] + ([] if args.original_only else [('rebuilt',[os.path.relpath(compiled,home)])])
        record = dict(gate=value,hash_gate=hash_value,shape=shape,response=response,null_region=null,region_index=label)
        for key,extra in variants:
            directory = f'{key}-{i:03d}'
            args2 = command[:1] + [f'-Dr2017.fixture={directory}'] + command[1:] + extra
            result = run(args2,home)
            result['stderr'] = [line.replace(str(home/directory),'<fixture>') for line in result['stderr']]
            record[key] = result
        comparison = ('exit_code','stdout','stderr')
        first = record['original']
        record['pass'] = (first['exit_code']==0 and len(first['stdout'])>0 and first['stdout'][0].startswith('label=')
                          and all(first[k]==record.get('rebuilt',first)[k] for k in comparison))
        return record

    fault_fixture = []
    fault_cases = []
    if args.faults:
        (home/'faults').mkdir()
        (home/'parse-fixture').mkdir()
        (home/'parse-fixture/Gson.java').write_bytes(b"""package com.google.gson;
public final class Gson {
 public <T> T fromJson(String input, Class<T> target) throws Throwable {
   switch (System.getProperty("r2017.fault")) {
     case "error": throw new AssertionError("r2017-parse");
     case "io": throw new java.io.IOException("r2017-parse");
     case "throwable": throw new Throwable("r2017-parse");
     default: throw new AssertionError("Unexpected fixture fault");
   }
 }
}""")
        (home/'fault-agent.mf').write_bytes(b'Premain-Class: R2017WriteFault\nCan-Retransform-Classes: true\n\n')
        for command in [
            ['javac','-J-Djava.io.tmpdir=.','-d','parse-fixture','parse-fixture/Gson.java'],
            ['javac','-J-Djava.io.tmpdir=.','-cp',';'.join(dependencies),'-d','faults','../../tools/R2017WriteFault.java'],
            ['jar','-J-Djava.io.tmpdir=.','cfm','write-fault.jar','fault-agent.mf','-C','faults','.'],
        ]:
            record = run(command,home)
            assert record['exit_code']==0,record
            fault_fixture.append(record)
        injected = [
            ('parse-error','throws:java.lang.AssertionError:r2017-parse',None),
            ('parse-io','null','r2017-parse'),
            ('parse-throwable','throws:java.lang.Throwable:r2017-parse',None),
            ('write=error','throws:java.lang.AssertionError:r2017-write',None),
            ('write=io','polinex/pathfind-cache/HUB.dat','r2017-write'),
            ('close=error','throws:java.lang.AssertionError:r2017-close',None),
            ('close=io','polinex/pathfind-cache/HUB.dat','r2017-close'),
            ('write=error,close=io','throws:java.lang.AssertionError:r2017-write;suppressed:java.io.IOException:r2017-close',None),
            ('write=io,close=error','polinex/pathfind-cache/HUB.dat','r2017-write'),
        ]
        for i,(mode, expected, diagnostic) in enumerate(injected):
            variants = [('original',[])] + ([] if args.original_only else [('rebuilt',[os.path.relpath(compiled,home)])])
            test = dict(mode=mode,expected_return_or_throw=expected,expected_diagnostic=diagnostic)
            for key,extra in variants:
                parsing = mode.startswith('parse-')
                options = ['-Dr2017.fault='+mode[6:]] if parsing else ['-javaagent:write-fault.jar='+mode]
                classpath = ('parse-fixture;' if parsing else '') + cp
                cmd = [*jvm,*options,f'-Dr2017.fixture={key}-fault-{i}','-Dr2017.gate=0','-Dr2017.hashGate=0',
                       '-Dr2017.http=update','-cp',classpath,'R2017CacheResolverProbe','missing',*extra]
                test[key] = run(cmd,home)
            stdout = test['original']['stdout']
            diagnostic = [] if diagnostic is None else ['Error parsing/saving pathfinder response: '+diagnostic]
            test['pass'] = bool(stdout and stdout[0]=='label=HUB gateCalls=2 httpCalls=1 httpArg= result='+expected
                  and test['original']['stderr']==diagnostic and test['original']['exit_code']==0
                  and all(test['original'][k]==test.get('rebuilt',test['original'])[k] for k in ('exit_code','stdout','stderr')))
            fault_cases.append(test)

    with ThreadPoolExecutor(max_workers=3) as executor:
        results = list(executor.map(compare,enumerate(fixtures())))
    failed = [i for i,r in enumerate(results) if not r['pass']]
    print(json.dumps({'owner':OWNER,'method':signature.splitlines()[-1].strip(),'native_range':['0xfb52b','0x101cb4'],
                      'pe_sha256':hashlib.sha256(PE).hexdigest(),'javap':commands,'fixture_compile':compile_result,
                      'comparison':'Only per-run fixture directory is normalized in paths; return value, file tree/bytes, diagnostics, gate and fixture HTTP call counts otherwise compared as reported.',
                      'runs':results,'failures':failed,'fault_fixture':fault_fixture,'fault_cases':fault_cases},indent=2))
    raise SystemExit(bool(failed) or any(not r['pass'] for r in fault_cases))

if __name__ == '__main__':
    main()
