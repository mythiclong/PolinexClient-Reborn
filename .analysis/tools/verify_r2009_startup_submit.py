#!/usr/bin/env python3
"""Verify the first utility call under Polinex.f() without running its native lambda."""
import json
import re
import subprocess

from verify_r2008_startup_f import KEY, ROOT, decode, pe_bytes, text

OWNER = 'me/octo/client/utils/IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII'


def utf16(cipher, offset):
    return bytes(a ^ b for a, b in zip(cipher, KEY[offset:offset + len(cipher)])).decode('utf-16le')


def javap(classpath, flags):
    command = ['javap', '-J-Duser.language=en', '-J-Duser.country=US', '-J-Dfile.encoding=UTF-8', *flags, '-cp', classpath, OWNER.replace('/', '.')]
    result = subprocess.run(command, cwd=ROOT, check=True, capture_output=True, encoding='utf-8')
    return command, result.stdout


def main():
    executor = text(0x15b99a, 0x6a, 0x384dc)
    field = text(0x15ba05, 0x55, 0x38546)
    field_type = text(0x15ba5b, 0x6c, 0x3859b)
    submit = decode(bytes([0xcb]), 0x38607)
    submit_type = text(0x15bbb8, 0x3f, 0x38608)
    invoked_name = utf16(bytes.fromhex('028af8a31270aab8e8e73d6b'), 0x269cf)
    invoked_type = utf16(pe_bytes(0x1547be, 68), 0x269db)
    erased_type = utf16(pe_bytes(0x154803, 40), 0x26a1f)
    impl = utf16(pe_bytes(0x15482c, 26), 0x26a47)
    impl_type = utf16(pe_bytes(0x154847, 30), 0x26a61)
    specialized_type = utf16(pe_bytes(0x154866, 30), 0x26a7f)
    assert decode(bytes.fromhex('04ce8363a32c6a06595a'), 0x3ab51) == 'findStatic'
    assert text(0x15af52, 97, 0x3ab5b) == '(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;'
    assert decode(pe_bytes(0x15bac8, 31) + bytes.fromhex('2ac768'), 0x34d56) == 'java/lang/invoke/LambdaMetafactory'
    assert decode(bytes.fromhex('3e6f7c1db76b75493cbd70'), 0x34d78) == 'metafactory'
    orig_cmd, orig = javap('.analysis/cracked.jar', ['-p', '-c', '-s'])
    assert 'public static native void a();\n    descriptor: ()V' in orig
    assert f'private static native kotlin.Unit {impl}();\n    descriptor: {impl_type}' in orig
    cmd, dump = javap('.analysis/fast-out-r2009', ['-p', '-c', '-s', '-v'])
    lines = dump.split('  public static void a();\n', 1)[1].split('      LineNumberTable:', 1)[0].splitlines()
    assert lines[:4] == ['    descriptor: ()V', '    flags: (0x0009) ACC_PUBLIC, ACC_STATIC', '    Code:', '      stack=2, locals=0, args_size=0'], lines
    actual = []
    for line in lines[4:]:
        match = re.fullmatch(r'\s*\d+:\s+(\w+)(?:\s+#\d+(?:,\s+0)?\s+// (?:Field|Method|InvokeDynamic) (.*))?\s*', line)
        assert match, line
        actual.append([match[1], match[2] or ''])
    expected = [['getstatic', f'{executor}.{field}:{field_type}'], ['invokedynamic', f'#0:{invoked_name}:{invoked_type}'], ['invokevirtual', f'{executor}.{submit}:{submit_type}'], ['pop', ''], ['return', '']]
    assert actual == expected, (actual, expected)
    bootstrap = dump.split('BootstrapMethods:\n', 1)[1].splitlines()[:5]
    assert [re.sub(r'^\s*(?:0: )?#\d+\s+', '', line).strip() for line in bootstrap] == [
        'REF_invokeStatic java/lang/invoke/LambdaMetafactory.metafactory:' + text(0x15baeb, 204, 0x34d83),
        'Method arguments:', erased_type, f'REF_invokeStatic {OWNER}.{impl}:{impl_type}', specialized_type,
    ], bootstrap
    print(json.dumps({
        'method': OWNER.replace('/', '.') + '#a()V',
        'rva_range': ['0x102279', '0x10279f'],
        'original_javap': orig_cmd, 'compiled_javap': cmd,
        'javap_exit_codes': [0, 0], 'decoded_operations_match': actual, 'compiled_bootstrap': bootstrap,
        'native_sequence': [
            ['0x1022ba', 'GetStaticObjectField executor singleton; pending exception returns'],
            ['0x1026cf', 'cold path: LambdaMetafactory.metafactory(lookup, invoke, ()Function0, ()Object, findStatic(owner, lambda$init$0, ()Unit), ()Unit)'],
            ['0x1026e1', 'cache CallSite global ref; warm path skips linking'],
            ['0x102726', 'CallSite.getTarget()'],
            ['0x102749', 'MethodHandle.invokeWithArguments(null Object[]); pending exception returns'],
            ['0x10277c', 'executor.a(Function0)Future; Future unused, exception remains pending'],
        ],
        'limitations': 'Java indy uses JVM linkage caching; native linker uses its own CallSite cache. Normal successful linkage statically matched; bootstrap failures and threading not runtime tested. Native lambda and class initialization remain open.',
    }, indent=2))


if __name__ == '__main__':
    main()
