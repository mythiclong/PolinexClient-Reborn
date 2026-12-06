#!/usr/bin/env python3
"""Verify three cache dependencies; run the two leaf native bodies in a test DLL only."""
import argparse
import hashlib
import json
from pathlib import Path
import re
import subprocess
import zipfile

from verify_r2008_startup_f import ARTIFACTS, PE, ROOT, decode, pe_bytes, text
from verify_r2009_startup_submit import OWNER, javap
from verify_r2010_cache_init import now
from verify_r2011_cache_enum_labels import ENUM


def methods(listing):
    return {match[1]: (match[2], block) for block in listing.split('\n\n')
            if (match := re.search(r'^  .*? (a|b)\([^\n]*\);\n    descriptor: (\S+)', block, re.M))}


def method(listing, name, desc):
    found = [block for block in listing.split('\n\n') if methods(block).get(name, (None,))[0] == desc]
    assert len(found) == 1, (name, desc, len(found))
    return found[0]


def ops(block):
    return re.findall(r'^\s+\d+: (\w+)', block, re.M)


def run(cmd):
    start = now()
    result = subprocess.run(cmd, cwd=ROOT, capture_output=True, encoding='utf-8', errors='replace')
    if result.returncode:
        raise RuntimeError(f'{cmd} exited {result.returncode}\n{result.stdout}\n{result.stderr}')
    return {'cmd': cmd, 'start_utc': start, 'end_utc': now(), 'exit_code': result.returncode,
            'stdout': result.stdout.splitlines(), 'stderr': result.stderr.splitlines()}


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--clang', required=True)
    opts = parser.parse_args()
    scratch = ROOT / '.analysis/tmp-r2013'
    scratch.mkdir(exist_ok=True)
    tree = '.analysis/fast-out-r2013'
    orig_cmd, orig = javap('.analysis/cracked.jar', ['-p', '-c', '-s'])
    new_cmd, built = javap(tree, ['-p', '-c', '-s'])
    cache_sig = '(L' + ENUM + ';Ljava/lang/String;)Ljava/lang/String;'
    throw_sig = '(Ljava/lang/Throwable;)Ljava/lang/Throwable;'
    http_class = text(0x15c7fe, 106, 0x37442)
    http_method = decode(bytes.fromhex('39'), 0x374ac) + decode(pe_bytes(0x15c869, 31) + bytes.fromhex('55cd08b80e01a2'), 0x374ad)
    forwards = decode(bytes.fromhex('7d'), 0x342fb) + text(0x165f85, 232, 0x342fc)
    assert forwards == 'a' + cache_sig and http_method == 'd(Ljava/lang/String;)Ljava/lang/String;'
    specs = [
        ('a', cache_sig, 0xf8d94, 0xf8dd5, ['new','dup','invokespecial','areturn']),
        ('b', cache_sig, 0xf8dd5, 0xf8f14, ['aload_0','aload_1','invokestatic','invokestatic','areturn']),
        ('a', throw_sig, 0x104d96, 0x104d9f, ['aload_0','areturn']),
    ]
    result = []
    for name, desc, lo, hi, expected in specs:
        old = method(orig, name, desc)
        new = method(built, name, desc)
        assert ' native ' in old and not ops(old)
        assert expected == ops(new), new
        if name == 'b':
            assert 'Method a:' + cache_sig in new and 'Method ' + http_class + '.d:(Ljava/lang/String;)Ljava/lang/String;' in new
        elif desc == cache_sig:
            assert 'java/lang/String."<init>":()V' in new
        result.append({'owner': OWNER, 'name': name, 'descriptor': desc, 'rva': [hex(lo), hex(hi)],
                       'native_body_sha256': hashlib.sha256(pe_bytes(lo,hi-lo)).hexdigest(),
                       'original_javap': old.splitlines(), 'rebuilt_javap': new.splitlines()})
    with zipfile.ZipFile(ROOT / '.analysis/cracked.jar') as jar, zipfile.ZipFile(ROOT / '.analysis/me-octo-only.jar') as subset:
        assert jar.read(OWNER + '.class') == subset.read(OWNER + '.class')
    registration = json.loads((ROOT / '.analysis/reports/native-rva-map.json').read_text(encoding='utf-8'))
    entries = next(v for v in registration['classes'] if v['class'] == OWNER.replace('/','.'))
    assert entries['confidence'] == 'exact'
    assert all(any(e['name']==n and e['descriptor']==d and e['rva']==lo for e in entries['methods']) for n,d,lo,_,_ in specs)

    # These are data-independent instruction slices, not the original DLL or loader.
    leaves = [('empty', 0xf8d94, 0xf8dd5), ('identity', 0x104d96, 0x104d9f)]
    assert pe_bytes(0x104d96, 9) == bytes.fromhex('554889e54c89c05dc3')
    assert pe_bytes(0xf8da7, 13) == bytes.fromhex('31db31d24531c0ff9018050000')
    asm = ['.text']
    exports = []
    for label, lo, hi in leaves:
        symbol = 'Java_R2013CacheHelpersProbe_' + label
        asm.extend(['.globl ' + symbol, symbol + ':', '.byte ' + ','.join(hex(x) for x in pe_bytes(lo,hi-lo))])
        exports.append('-export:' + symbol)
    asm.extend(['.section .drectve', ' .ascii " ' + ' '.join(exports) + '"'])
    (scratch / 'oracle.S').write_bytes(('\n'.join(asm)+'\n').encode())
    build = run([opts.clang, '-shared', '-o', '.analysis/tmp-r2013/oracle.dll', '.analysis/tmp-r2013/oracle.S'])
    # The executable tool location is host-specific, not part of the repository evidence.
    build['cmd'][0] = Path(opts.clang).name
    cp = ';'.join(str(Path(p).relative_to(ROOT)) for p in (ROOT/'.analysis/cp.txt').read_text(encoding='utf-8').strip().split(';')
                  if re.search(r'[/\\](asm-\d[^/\\]*|kotlin-stdlib-[^/\\]*)\.jar$',p))
    probe = run(['java','-Xcheck:jni','--enable-native-access=ALL-UNNAMED','-Xmx192m','-XX:ActiveProcessorCount=2',
                 '-Djava.io.tmpdir=.analysis/tmp-r2013','-cp',cp,'.analysis/tools/R2013CacheHelpersProbe.java',tree,'.analysis/tmp-r2013/oracle.dll'])
    assert not probe['stderr'], probe['stderr']
    assert probe['stdout'] == ['40 original/rebuilt fresh-empty comparisons; 4 original/rebuilt Throwable identities;',
                               '40 forwarding result/receiver checks and 2 propagation checks against an isolated HTTP fixture; no HTTP traffic.']
    print(json.dumps({'javap': [orig_cmd, new_cmd], 'methods': result, 'pe_sha256': hashlib.sha256(PE).hexdigest(),
                      'native_jni_review': [
                          '0xf8d94: ignore both Java arguments; JNI NewString at 0xf8dae receives null pointer and length 0; pending VM exception is not cleared.',
                          '0xf8dd5: 0xf8e2a calls the private helper with the original arguments; pending exception returns immediately, no clearing. 0xf8e6d calls the decoded HTTP receiver with the helper result only; returns that result or preserves the pending exception.',
                          '0x104d96: move %r8 (first Java argument) to %rax and return; no calls, allocation, branch or exception handling.'
                      ], 'test_dll_build': build, 'isolated_probe': probe}, indent=2))


if __name__ == '__main__':
    main()
