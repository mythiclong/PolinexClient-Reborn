#!/usr/bin/env python3
"""Check the Pathfinder cache hash's native operands and managed JVM call sequence."""
import hashlib
import json
import re
import struct
import subprocess

from verify_r2012_cache_resolver_dispatch import ARTIFACTS, KEY, ROOT, decode, pe_bytes, state, target, text
from verify_r2015_cache_decoder import javap


def imm(value, size):
    return value.to_bytes(size, 'little')


def check():
    pe = (ARTIFACTS/'jnic-windows-x64.static-pe.bin').relative_to(ROOT).as_posix()
    commands = []

    def objdump(lo, hi):
        cmd = ['llvm-objdump', '-d', '--no-show-raw-insn', f'--start-address={0x180000000+lo:#x}',
               f'--stop-address={0x180000000+hi:#x}', pe]
        commands.append(cmd)
        raw = subprocess.check_output(cmd, cwd=ROOT, text=True, encoding='ascii')
        return {int(addr,16)-0x180000000:' '.join(re.split(r' [<#]', op, 1)[0].split())
                for addr,op in re.findall(r'(?m)^([a-f0-9]+):\s+([^\n]+)', raw)}

    body = objdump(0xf8f14,0xfaecb)
    helpers = objdump(0xfaecb,0xfb52b)
    assert len(body) == 1817 and body[0xfaec9] == 'retq'
    assert helpers[0xfaf9a] == 'movq 0x388(%rax), %rdi'
    assert helpers[0xfb110] == 'callq 0x180101cb4'

    cases = (
        ('entry',0x25b11,0x02665a0a,6,0xf9379),
        ('nonzero to exists',0x25b15,0x34058760,46,0xf905c),
        ('zero to null guard',0x25b19,0x41aeb728,-10,0xf944f),
        ('zero nonnull after opaque branch',0x25b29,0x86c85656,-40,0xf9055),
        ('nonzero after exists',0x25b35,0x2311ac29,-18,0xf9437),
        ('zero after exists',0x25b39,0x60902df5,-25,0xf941f),
        ('zero exists true via opaque branch',0x25b65,0xac6f2356,9,0xf9256),
        ('zero after isFile',0x25b7d,0x3c4be095,-18,0xf9437),
        ('eligible File to toPath',0x25b85,0xf2037b9b,-16,0xf9468),
        ('exists Exception',0x25b31,0x2641518a,18,0xf9130),
        ('isFile Exception',0x25b75,0x872006c3,-30,0xfa858),
        ('toPath Exception',0x25b8d,0x2cdd55c8,2,0xfa8b5),
        ('loop before end',0x25bc3,0x9e8e5870,37,0xf954e),
        ('loop end',0x25bbf,0xd71e0c2d,-8,0xf91c7),
        ('nonzero after append',0x25c03,0xb5aff911,13,0xf91ce),
        ('zero after append',0x25c07,0xe3740bc3,33,0xf9605),
        ('zero loop continuation',0x25c0b,0x126f4164,-4,0xf9505),
    )
    # The opaque conditionals along the zero-gate File validation path all take JNE.
    for offset, immediate in ((0x25b25,0xabbee8b5), (0x25b45,0xddb49e20), (0x25b61,0xed02e5f8),
                              (0x25b79,0x7ffc760f), (0x25c13,0x3ecd9045)):
        assert struct.unpack_from('<I',KEY,offset)[0] != immediate
    for _, offset, mask, expected_state, expected_pc in cases:
        value = state(offset,mask)
        pc = (target(0x138b50,value+31) if -31 <= value <= 38 else
              0xf9055 if value == -40 else 0xf946f if value < -31 else 0xf905c)
        assert (value,pc) == (expected_state,expected_pc)

    gate = text(0x16606e,0x6a,0x37f83)
    builder = decode(pe_bytes(0x165899,16)+imm(0xe9d926defe66f1,7),0x2ee8b)
    exc = decode(pe_bytes(0x15c890,16)+imm(0x1cba86,3),0x3403f)
    file = 'java/io/File.'
    utf16 = lambda data, offset: bytes(x^y for x,y in zip(data,KEY[offset:])).decode('utf-16le')
    calls = [
        (0xf939f,'callq *%rbx',gate+'.'+decode(bytes.fromhex('05b62e95'),0x37ff1)),
        (0xf9077,'callq *%rbx',file+decode(bytes.fromhex('b23148d574edf54809'),0x36c9a)),
        (0xf9276,'callq *%rbx',file+decode(bytes.fromhex('af1f0d3ad032d4120b'),0x36c5a)),
        (0xf9492,'callq *%rbx',file+decode(imm(0x2c719429,4)+imm(0xdc65,2)+pe_bytes(0x166106,15)+imm(0x83bfdfc359173d,7),0x36c7e)),
        (0xf9665,'callq *%r14',decode(pe_bytes(0x16611d,16)+imm(0xb41370,3),0x3044b)+'.'+
            decode(imm(0xeeaaa04a0992d98,8)+imm(0x57a40a90,4)+pe_bytes(0x166131,24),0x3045e)),
        (0xf9d1b,'callq *%rbx',text(0x16614a,27,0x3c150)+'.'+
            decode(imm(0x6ca974f3b64027cf,8)+imm(0xb153dd,3)+pe_bytes(0x166166,48)+b'\x0f',0x3c177)),
        (0xf9e78,'callq *%rbx','java/security/MessageDigest.'+decode(bytes.fromhex('25163e508d060c340a08cc79'),0x3c16b)),
        (0xfa257,'callq *%r15',builder+'.'+decode(bytes.fromhex('5bb02dcc336ac7acafb8'),0x2eea2)),
        (0xf9aea,'callq *%r13','java/lang/Byte.'+decode(imm(0x98144b07dcf53c,7)+pe_bytes(0x166198,16)+imm(0x2590c8,3),0x35103)),
        (0xf9f25,'callq *%r15','java/lang/String.'+decode(imm(0x2df9e5a5,4)+imm(0x19f8,2)+pe_bytes(0x1661ac,57),0x34bcb)),
        (0xfa084,'callq *%r14',builder+'.'+decode(imm(0x7c800ab1,4)+imm(0xca4a,2)+pe_bytes(0x1661e6,45),0x2eeac)),
        (0xf91e9,'callq *%rbx',builder+'.'+decode(imm(0xd9b3c7da112206ff,8)+pe_bytes(0x1658ce,13)+imm(0xd2b93edddf1368,7),0x2ef01)),
    ]
    for addr,instruction,_ in calls:
        assert body[addr] == instruction, (hex(addr),body[addr],instruction)
    assert (body[0xf9538],body[0xfa1d0],body[0xf9605],body[0xfa231]) == (
        'jge 0x1800f970a','je 0x1800fa2c3','incl 0x280(%rbp)','addl %r13d, %r13d')
    algo = utf16(bytes.fromhex('f13f704287702679e626d779e744'),0x25b95)
    fmt = utf16(imm(0xc77cd7cb8d08465,8),0x25bcb)
    prefix = utf16(pe_bytes(0x153ea1,0x4a),0x25c2b)
    assert (algo,fmt,prefix,exc) == ('SHA-256','%02x','Error hashing local pathfinder file: ','java/lang/Exception')

    cmd, built = javap('.analysis/fast-out-r2016-final')
    method = built.split('  private static java.lang.String a(java.io.File);',1)[1].split('\n\n',1)[0]
    actual = [line.split('// Method ',1)[1].replace('"','') for line in method.splitlines() if '// Method ' in line]
    def descriptor(operand):
        i = operand.index('(')
        return operand[:i]+':'+operand[i:]
    expected = [descriptor(calls[0][2]), 'java/util/Objects.requireNonNull:(Ljava/lang/Object;)Ljava/lang/Object;',
                descriptor(calls[1][2]), descriptor(calls[2][2]), 'a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;',
                *[descriptor(x[2]) for x in calls[3:]], 'java/lang/Exception.getMessage:()Ljava/lang/String;',
                'java/io/PrintStream.println:(Ljava/lang/String;)V']
    assert actual == expected, (actual,expected)
    assert re.findall(r'\bClass java/lang/Exception\b',method) == ['Class java/lang/Exception']*2
    assert 'Field java/lang/System.err:Ljava/io/PrintStream;' in method
    assert all(f'String {s}' in method for s in (algo,fmt))
    return dict(commands=commands+[cmd], native_instructions=len(body),
                native_assembly_sha256=hashlib.sha256(repr(body).encode()).hexdigest(),
                states=[dict(path=label,key_offset=hex(off),state=value,rva=hex(pc)) for label,off,_,value,pc in cases],
                native_calls=[dict(rva=hex(addr), operand=op) for addr,_,op in calls],
                exception_class=exc,algorithm=algo,formatter=fmt,log_prefix=prefix,managed_calls=actual)


if __name__ == '__main__':
    print(json.dumps(check(),indent=2))
