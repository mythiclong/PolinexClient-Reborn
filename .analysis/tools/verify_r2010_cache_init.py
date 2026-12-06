#!/usr/bin/env python3
"""Decode the cache startup callback loop and probe the compiled callback in isolation."""
import datetime
import json
from pathlib import Path
import re
import struct
import subprocess

from verify_r2008_startup_f import KEY, ROOT, decode, pe_bytes, text
from verify_r2009_startup_submit import OWNER, javap, utf16


def state(offset, operand, expected, target):
    value = struct.unpack('<i', struct.pack('<I', struct.unpack_from('<I', KEY, offset)[0] ^ operand))[0]
    table, index = (0x139024, value - 4) if 4 <= value <= 10 else (0x139010, value + 14)
    actual = table + struct.unpack('<i', pe_bytes(table + index * 4, 4))[0]
    assert (value, actual) == (expected, target)
    return {'state': value, 'target_rva': hex(actual), 'key_offset': hex(offset), 'xor': hex(operand)}


def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()


def main():
    states = {
        'entry': state(0x26a9d, 0x90fa661a, -10, 0x103116),
        'array_exhausted': state(0x26aa1, 0x4f3cf68c, -13, 0x10332c),
        'next_element': state(0x26aa5, 0xc9cfb943, 9, 0x102850),
        'caught_exception': state(0x26aa9, 0x73cee49b, 6, 0x10297a),
        'successful_operation': state(0x26ab1, 0x64e3cac4, 4, 0x102972),
        'nonzero_gate_tail': state(0x26d5d, 0xe93736de, -12, 0x1031f0),
        'zero_gate_tail': state(0x26d61, 0x704ebf7c, -13, 0x10332c),
    }
    assert struct.unpack_from('<I', KEY, 0x26aad)[0] != 0xa9477d99
    enum = text(0x16655f, 0xc0, 0x3a894)
    counter = text(0x16606e, 0x6a, 0x37f83)
    assert decode(b'\x0a', 0x37fed) + decode(bytes.fromhex('93bac9'), 0x37fee) == 'c()I'
    assert decode(b'\xd5', 0x3a954) + text(0x166620, 0xc5, 0x3a955) == f'a()[L{enum};'
    assert decode(b'\x7e', 0x34228) + text(0x1666e6, 210, 0x34229) == f'a(L{enum};)Ljava/io/File;'
    assert decode(pe_bytes(0x15c890, 16) + bytes.fromhex('86ba1c'), 0x3403f) == 'java/lang/Exception'
    assert decode(b'\xea', 0x3aa1a) + decode(pe_bytes(0x1662d3, 13) + bytes.fromhex('cef2528e2b9359'), 0x3aa1b) == 'b()Ljava/lang/String;'
    assert decode(bytes.fromhex('53f9402a0fc43ffb1d94'), 0x34052) + decode(pe_bytes(0x16622a, 13) + bytes.fromhex('c8a0c0f1f4f0d2'), 0x3405c) == 'getMessage()Ljava/lang/String;'
    prefix = utf16(pe_bytes(0x154885, 84), 0x26ab9)
    separator = utf16(bytes.fromhex('dac061b5'), 0x26b0d)
    assert utf16(bytes.fromhex('b4982396b5b85486'), 0x26bf7) == '\x01' * 4
    assert (prefix, separator) == ('Failed to initialize pathfinder cache for ', ': ')
    orig_cmd, orig = javap('.analysis/cracked.jar', ['-p', '-c', '-s'])
    assert 'private static native kotlin.Unit lambda$init$0();\n    descriptor: ()Lkotlin/Unit;' in orig
    cmd, jvm = javap('.analysis/fast-out-r2010', ['-p', '-c', '-s', '-v'])
    body = jvm.split('  private static kotlin.Unit lambda$init$0();\n', 1)[1].split('      LineNumberTable:', 1)[0].splitlines()
    ops = [comment.strip() for line in body if '//' in line for comment in [line.split('//', 1)[1]]]
    assert ops == [
        f'Method {counter}.c:()I', f'Method {enum}.a:()[L{enum};', f'Method a:(L{enum};)Ljava/io/File;',
        'Field java/lang/System.err:Ljava/io/PrintStream;', f'Method {enum}.b:()Ljava/lang/String;',
        'Method java/lang/Exception.getMessage:()Ljava/lang/String;',
        'InvokeDynamic #1:makeConcatWithConstants:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;',
        'Method java/io/PrintStream.println:(Ljava/lang/String;)V', 'Field kotlin/Unit.INSTANCE:Lkotlin/Unit;',
    ], ops
    assert re.search(r'\b23\s+29\s+32\s+Class java/lang/Exception', '\n'.join(body))
    assert re.search(r'^\s*#\d+ ' + re.escape(prefix) + r'\\u0001: \\u0001$', jvm, re.MULTILINE)
    cp = ';'.join(str(Path(p).relative_to(ROOT)) for p in (ROOT / '.analysis/cp.txt').read_text(encoding='utf-8').strip().split(';')
                  if re.search(r'[/\\](asm-[0-9][^/\\]*|kotlin-stdlib-[^/\\]*|gson-[^/\\]*)\.jar$', p))
    probe_cmd = ['java', '-XX:ActiveProcessorCount=2', '-Xmx256m', '-Djava.io.tmpdir=.analysis/tmp-r2010', '-cp', cp,
                 '.analysis/tools/R2010CacheInitProbe.java', '.analysis/fast-out-r2010', '.analysis/cracked.jar']
    started = now()
    probe = subprocess.run(probe_cmd, cwd=ROOT, check=True, capture_output=True, encoding='utf-8')
    finished = now()
    print(json.dumps({
        'method': OWNER.replace('/', '.') + '#lambda$init$0()Lkotlin/Unit;',
        'method_range': ['0x10279f', '0x10339c'], 'decoded_states': states,
        'original_javap': orig_cmd, 'compiled_javap': cmd, 'exit_codes': [0, 0], 'compiled_body': body,
        'business_path': 'Read c()I once, then enumerate array in order; a(enum) returns File and discards it. Only that call catches Exception; log through System.err then take the same gate-controlled loop tail. Errors escape. Normal return Unit.INSTANCE.',
        'probe': {'command': probe_cmd, 'started_utc': started, 'finished_utc': finished, 'exit_code': probe.returncode,
                  'stdout': probe.stdout.splitlines(), 'stderr': probe.stderr.splitlines(),
                  'scope': 'Compiled callback bytecode unmodified; fixture replaces only native File resolver and class initialization, controls c()I; uses real compiled enum and compares its static field order/ordinal/name/label to isolated original enum. Original native callback not invoked.'},
    }, indent=2))


if __name__ == '__main__':
    main()
