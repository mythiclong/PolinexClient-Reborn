#!/usr/bin/env python3
"""Compare Polinex.f()V's decoded JNI operands with the compiled JVM body."""
import hashlib
import json
from pathlib import Path
import re
import struct
import subprocess

ROOT = Path(__file__).resolve().parents[2]
ARTIFACTS = ROOT / '.analysis/artifacts'
PE = (ARTIFACTS / 'jnic-windows-x64.static-pe.bin').read_bytes()
KEY = (ARTIFACTS / 'jnic-windows-x64.derived-keystream.bin').read_bytes()
HEADER = struct.unpack_from('<I', PE, 0x3c)[0]
COUNT = struct.unpack_from('<H', PE, HEADER + 6)[0]
SECTIONS = HEADER + 24 + struct.unpack_from('<H', PE, HEADER + 20)[0]
OWNER = 'me.octo.client.Polinex'


def pe_bytes(rva, size):
    for i in range(COUNT):
        _, start, raw_size, offset = struct.unpack_from('<4I', PE, SECTIONS + 40 * i + 8)
        if start <= rva and rva + size <= start + raw_size:
            index = offset + rva - start
            return PE[index:index + size]
    raise ValueError(f'Unmapped raw RVA: {rva:#x}')


def decode(cipher, offset):
    key = KEY[offset:offset + len(cipher)]
    assert len(key) == len(cipher)
    return bytes(a ^ b for a, b in zip(cipher, key)).decode('ascii')


def text(rva, size, offset):
    return decode(pe_bytes(rva, size), offset)


def member(name, desc, offset):
    return decode(bytes([name]), offset) + ':' + decode(desc.to_bytes(3, 'little'), offset + 1)


def inspect(classpath, signature):
    command = ['javap', '-p', '-c', '-s', '-cp', classpath, OWNER]
    result = subprocess.run(command, cwd=ROOT, check=True, capture_output=True, encoding='utf-8')
    body = result.stdout.split(f'  {signature}\n', 1)[1].split('\n\n', 1)[0].splitlines()
    return {'command': command, 'exit_code': result.returncode, 'body': body}


def main():
    first = text(0x15e75f, 0x64, 0x31963)
    field = text(0x15e7c4, 0x55, 0x319c7)
    field_desc = text(0x15e81a, 0x66, 0x31a1c)
    second = text(0x15e881, 0x6a, 0x34070)
    third = text(0x15e8ec, 0x6a, 0x38cd9)
    expected = [
        ('getstatic', f'{first}.{field}:{field_desc}'),
        ('invokevirtual', f'{first}.{member(0xec, 0x68fdf3, 0x31a82)}'),
        ('invokestatic', f'{second}.{member(0x0d, 0x664595, 0x34224)}'),
        ('invokestatic', f'{third}.{member(0x90, 0xa8662c, 0x391ef)}'),
        ('return', ''),
    ]
    original = inspect('.analysis/cracked.jar', 'private final native void f();')
    assert original['body'] == ['    descriptor: ()V'], original
    rebuilt = inspect('.analysis/fast-out-r2008', 'private final void f();')
    assert rebuilt['body'][:2] == ['    descriptor: ()V', '    Code:'], rebuilt
    actual = []
    for line in rebuilt['body'][2:]:
        match = re.fullmatch(r'\s*\d+:\s+(\w+)(?:\s+#\d+\s+// (?:Field|Method) (.*))?\s*', line)
        assert match, line
        actual.append((match[1], match[2] or ''))
    assert actual == expected, (actual, expected)
    print(json.dumps({
        'method': OWNER + '#f()V',
        'pe_sha256': hashlib.sha256(PE).hexdigest(),
        'keystream_sha256': hashlib.sha256(KEY).hexdigest(),
        'original': original,
        'rebuilt': rebuilt,
        'jni_rvas_in_order': ['0x43245', '0x4327e', '0x432bc', '0x432f9'],
        'expected_jvm': expected,
        'exception_behavior': 'Pending JNI exceptions prevent later business calls; rebuilt body has no handler.',
    }, indent=2))


if __name__ == '__main__':
    main()
