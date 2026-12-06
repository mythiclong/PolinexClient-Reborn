#!/usr/bin/env python3
"""Decode the first gate and exists() paths; do not execute the native resolver."""
import hashlib
import json
import struct
import subprocess

from verify_r2008_startup_f import ARTIFACTS, KEY, PE, ROOT, decode, pe_bytes, text
from verify_r2009_startup_submit import OWNER, javap
from verify_r2010_cache_init import now
from verify_r2011_cache_enum_labels import ENUM, resolve_prefix


def state(offset, mask):
    bits = struct.unpack_from('<I', KEY, offset)[0] ^ mask
    return struct.unpack('<i', struct.pack('<I', bits))[0]


def target(base, index):
    return base + struct.unpack('<i', pe_bytes(base + index * 4, 4))[0]


def entry(offset, mask):
    value = state(offset, mask)
    assert 177 <= value <= 200
    return {'state': value, 'rva': hex(target(0x138f9c, value - 177))}


def main():
    started = now()
    prefix = resolve_prefix()
    original_cmd, original = javap('.analysis/cracked.jar', ['-p', '-c', '-s'])
    descriptor = '(L' + ENUM + ';)Ljava/io/File;'
    assert 'public static native java.io.File a(' + ENUM.replace('/', '.') + ');\n    descriptor: ' + descriptor in original
    gate_owner, _ = prefix['prefix'][0][1].rsplit('.', 1)
    gate_cmd = original_cmd[:-1] + [gate_owner.replace('/', '.')]
    # Other methods in this disassembly may contain non-ASCII constants emitted in the local code page.
    raw_gate = subprocess.check_output(gate_cmd, cwd=ROOT)
    gate = raw_gate.split(b'  public static int d();', 1)[1].split(b'  static {};', 1)[0].split(b'\n\r\n', 1)[0]
    gate_body = [x.strip().decode('ascii') for x in gate.strip().splitlines() if x.strip()]
    assert gate_body[0:2] == ['descriptor: ()I', 'Code:']
    assert [line.split('//')[0].strip().split('#')[0].split() for line in gate_body[2:]] == [
        ['0:', 'invokestatic'], ['3:', 'istore_0'], ['4:', 'iload_0'], ['5:', 'ifne', '11'],
        ['8:', 'bipush', '62'], ['10:', 'ireturn'], ['11:', 'iconst_0'], ['12:', 'ireturn']]
    assert gate_body[2].endswith('// Method c:()I')

    nonzero = entry(0x25e79, 0x6f022d2f)
    zero = entry(0x25e7d, 0x0af821a3)
    true = entry(0x25e89, 0x1e727e8b)
    false = entry(0x25e8d, 0x73c4c15b)
    exists_exception = entry(0x25e85, 0xf78c216c)
    other = state(0x25e81, 0x62c4168e)
    assert -2 <= other <= 44
    catch_alternate = {'state': other, 'rva': hex(target(0x138dcc, other + 2))}
    assert [v['rva'] for v in (nonzero, zero, true, false, exists_exception, catch_alternate)] == [
        '0xfcb67', '0xfbc08', '0xfbf1c', '0xfbdd4', '0xfc6c9', '0xfcf9d']

    exists = decode(bytes.fromhex('b23148d574ed'), 0x36c9a) + decode(bytes.fromhex('f54809'), 0x36ca0)
    throwable = decode(pe_bytes(0x15ccf7, 16) + bytes.fromhex('01b6c8'), 0x33369)
    helper = decode(bytes.fromhex('9a'), 0x341d4) + text(0x1660d9, 44, 0x341d5)
    first = decode(bytes.fromhex('3c'), 0x34201) + decode(pe_bytes(0x16630c, 31) + bytes.fromhex('d99816'), 0x34202)
    second = decode(bytes.fromhex('dc'), 0x343e4) + text(0x16632f, 0xe8, 0x343e5)
    assert (exists, throwable, helper, first, second) == (
        'exists()Z', 'java/lang/Throwable', 'a(Ljava/lang/Throwable;)Ljava/lang/Throwable;',
        'a(Ljava/io/File;)Ljava/lang/String;', 'b(L' + ENUM + ';Ljava/lang/String;)Ljava/lang/String;')

    enum_label = decode(bytes.fromhex('ea'), 0x3aa1a) + decode(pe_bytes(0x1662d3, 13) + bytes.fromhex('cef2528e2b9359'), 0x3aa1b)
    assert enum_label == 'b()Ljava/lang/String;'
    assert struct.unpack_from('<I', KEY, 0x25e91)[0] == 0x89f79bf9 != 0x95ead501
    missing_state = state(0x25e95, 0xa926f8f6)
    assert missing_state == 137 and target(0x138efc, missing_state - 123) == 0xfcf70
    assert state(0x25ea9, 0x1001d46e) == -164

    clinit = state(0x26d65, 0x9e8ec3a4)
    assert clinit == 13 and target(0x13907c, clinit + 14) == 0x10358c
    assert len(pe_bytes(0x154b22, 0x25e)) == 606
    original_sha = hashlib.sha256((ROOT / '.analysis/cracked.jar').read_bytes()).hexdigest()
    print(json.dumps({
        'id': 'R2012', 'started_utc': started, 'finished_utc': now(), 'exit_code': 0,
        'original_sha256': original_sha, 'pe_sha256': hashlib.sha256(PE).hexdigest(),
        'keystream_sha256': hashlib.sha256(KEY).hexdigest(),
        'commands': [['python', '-B', '.analysis/tools/verify_r2012_cache_resolver_dispatch.py'], original_cmd, gate_cmd],
        'owner': OWNER, 'name': 'a', 'descriptor': descriptor, 'prefix': prefix['prefix'], 'gate_body': gate_body,
        'gate_zero': dict(zero, call=['0xfbc23', 'java/io/File.' + exists], if_true=dict(true, call=['0xfbf76', enum_label, 'original_enum_argument']),
                          if_false=dict(false, selected_next_state=missing_state, selected_next_rva='0xfcf70', following_zero_state=-164)),
        'gate_nonzero': dict(nonzero, calls=[['0xfcba3', first, ['base_file']], ['0xfcbe8', second, ['original_enum_argument', 'first_result']]], next_state=state(0x2635b, 0xedc23ed3)),
        'exists_exception': {'type': throwable, 'exception_cleared_if_matched': True, 'normal_handler': exists_exception,
                             'secondary_type_check_branch': catch_alternate, 'helper_at_both_targets': helper},
        'class_init_prefix': {'range': ['0x103447', '0x104bbe'], 'state': clinit, 'block': '0x10358c',
                              'object_array_length': 15, 'new_string_utf16_units': 303},
        'probe_state': 'static only; native methods not run', 'production_source_changes': False,
        'acceptance': {'static': 'bounded prefix only', 'build': 'not rerun; no production edits',
                       'direct_runtime_probe': 'not run', 'normal_user_path': 'not run',
                       'original_runtime_comparison': 'not run', 'server': 'not run', 'screenshots': []},
        'open': ['Complete both gate paths and exception edges before transcription.',
                 'Decode a(File), b(enum,String), and class initialization dependencies as needed.',
                 'Verify actual filesystem effects and normal Pathfinder cache lifecycle.']
    }, indent=2))


if __name__ == '__main__':
    main()
