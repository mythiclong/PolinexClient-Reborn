#!/usr/bin/env python3
"""Decode the original enum constructor slots and verify labels in the R2011 build."""
import json
from pathlib import Path
import re
import struct
import subprocess

from verify_r2008_startup_f import KEY, ROOT, decode, pe_bytes, text
from verify_r2009_startup_submit import OWNER
from verify_r2010_cache_init import now

ENUM = OWNER + '$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll'


def javap(cp):
    command = ['javap', '-J-Duser.language=en', '-J-Dfile.encoding=UTF-8', '-p', '-c', '-s', '-cp', cp, ENUM.replace('/', '.')]
    result = subprocess.run(command, cwd=ROOT, check=True, capture_output=True, encoding='utf-8')
    return command, result.stdout.split('  static {};\n', 1)[1]


def ints(line):
    token = re.search(r'\b(?:iconst_(\d)|bipush\s+(\d+))\s*$', line)
    assert token, line
    return int(token[1] or token[2])


def resolve_prefix():
    state = struct.unpack('<i', struct.pack('<I', struct.unpack_from('<I', KEY, 0x25e75)[0] ^ 0xbb4b84e9))[0]
    assert state == -34  # state+50 out of range at 0xfb8d5 -> 0xfc846
    gate = text(0x16606e, 0x6a, 0x37f83) + '.' + decode(b'\x05', 0x37ff1) + decode(bytes.fromhex('b62e95'), 0x37ff2)
    file = decode(bytes.fromhex('b9f299a6781d972e2cd8e157'), 0x36bf9)
    field = text(0x16623f, 0x55, 0x340da) + ':' + decode(pe_bytes(0x166295, 15) + bytes.fromhex('1fd1e4'), 0x3412f)
    ctor = decode(bytes.fromhex('73c4ed0cf164'), 0x36c63) + decode(pe_bytes(0x1662a8, 14) + bytes.fromhex('0f17e655327389'), 0x36c69)
    assert file == 'java/io/File' and ctor == '<init>(Ljava/lang/String;)V'
    return {'native_range': ['0xfb52b', '0x101cb4'], 'entry_state': state, 'entry_block': '0xfc846',
            'prefix': [['0xfc86c', gate], ['0xfc8a3', 'JNI AllocObject ' + file], ['0xfc8e8', 'GetStaticObjectField ' + OWNER + '.' + field], ['0xfc92a', file + '.' + ctor]],
            'remaining': 'No subsequent resolver branches or file effects claimed.'}


def main():
    orig_cmd, orig = javap('.analysis/cracked.jar')
    cmp_cmd, rebuilt = javap('.analysis/fast-out-r2011')
    tokens = re.findall(r'// String (.*)', orig)
    assert len(tokens) == 2
    lengths, keys, masks = [3, 7], [120, 79], [117, 7, 75, 29, 8, 20, 90]
    pool = []
    for token, count, key in zip(tokens, lengths, keys):
        data = token.encode('ascii').decode('unicode_escape')
        offset = 0
        while offset < len(data):
            assert count > 0 and offset + count <= len(data)
            pool.append(''.join(chr(ord(c) ^ key ^ masks[j % 7]) for j, c in enumerate(data[offset:offset+count])))
            offset += count
            if offset < len(data):
                count = ord(data[offset]); offset += 1
    assert len(pool) == 18
    ctor = r'invokespecial\s+#\d+\s+// Method "<init>":\(Ljava/lang/String;ILjava/lang/String;\)V'
    orig_rows = re.findall(r'(?m)^([^\n]*\n)[^\n]*\baaload\n([^\n]*\n)[^\n]*\baload_0\n([^\n]*\n)[^\n]*\baaload\n[^\n]*' + ctor + r'\n[^\n]*// Field ([Il]+):', orig)
    assert len(orig_rows) == 9, orig_rows
    built_rows = re.findall(r'// String ([Il]+)\n([^\n]*\n)[^\n]*// String ([A-Z_]+)\n[^\n]*' + ctor + r'\n[^\n]*// Field ([Il]+):', rebuilt)
    rows = []
    for name_i, ordinal, label_i, field in orig_rows:
        rows.append({'field': field, 'ordinal': ints(ordinal), 'name_slot': ints(name_i), 'label_slot': ints(label_i),
                     'original_name': pool[ints(name_i)], 'label': pool[ints(label_i)]})
    assert len(built_rows) == 9
    assert [(field, ints(ordinal), label, static) for field, ordinal, label, static in built_rows] == [
        (row['field'], row['ordinal'], row['label'], row['field']) for row in rows]
    cp = ';'.join(str(Path(p).relative_to(ROOT)) for p in (ROOT / '.analysis/cp.txt').read_text(encoding='utf-8').strip().split(';')
                  if re.search(r'[/\\](asm-[0-9][^/\\]*|kotlin-stdlib-[^/\\]*|gson-[^/\\]*)\.jar$', p))
    probe_cmd = ['java', '-XX:ActiveProcessorCount=2', '-Xmx256m', '-Djava.io.tmpdir=.analysis/tmp-r2011', '-cp', cp,
                 '.analysis/tools/R2010CacheInitProbe.java', '.analysis/fast-out-r2011', '.analysis/cracked.jar', '--require-labels']
    started = now()
    result = subprocess.run(probe_cmd, cwd=ROOT, capture_output=True, encoding='utf-8')
    if result.returncode:
        raise RuntimeError(f'Probe exit {result.returncode}\n{result.stdout}\n{result.stderr}')
    print(json.dumps({'enum': ENUM.replace('/', '.'), 'method': '<clinit>()V', 'javap': [orig_cmd, cmp_cmd],
                      'constructor_operands': rows, 'resolver_investigation': resolve_prefix(),
                      'probe': {'command': probe_cmd, 'started_utc': started, 'finished_utc': now(), 'exit_code': result.returncode,
                                'stdout': result.stdout.splitlines(), 'stderr': result.stderr.splitlines()},
                      'known_difference': 'Enum.name() and the original a(String) lookup still differ; labels and intern identity matched.'}, indent=2))


if __name__ == '__main__':
    main()
