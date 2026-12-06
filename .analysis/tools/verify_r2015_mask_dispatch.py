#!/usr/bin/env python3
"""Replay the cache decoder's native 256-way mask dispatch against the managed table."""
import hashlib
import json
import re
import struct
import subprocess

from verify_r2012_cache_resolver_dispatch import ARTIFACTS, KEY, OWNER, ROOT, state, target


def disasm():
    cmd = ['llvm-objdump', '-d', '--no-show-raw-insn', '--start-address=0x180104d9f',
           '--stop-address=0x18010aa00', (ARTIFACTS/'jnic-windows-x64.static-pe.bin').relative_to(ROOT).as_posix()]
    result = subprocess.run(cmd, cwd=ROOT, check=True, capture_output=True, text=True, encoding='ascii')
    lines = {}
    for line in result.stdout.splitlines():
        if m := re.match(r'^([0-9a-f]+):\s+(.*)', line):
            lines[int(m[1], 16) - 0x180000000] = tuple(' '.join(re.sub(r' <[^>]+>', '', m[2]).split()).split('#', 1))
    assert min(lines) == 0x104d9f and max(lines) < 0x10aa00
    return cmd, lines


def dispatch(lines, scan, value):
    pc=0x104e34
    eax=0xffffffff&value; ecx=rdx=0
    flag=(0,0)
    def s32(i): return i if i<2**31 else i-2**32
    trace=[]
    for i in range(100):
        trace.append(pc)
        asm=lines[pc][0].strip()
        op,arg=asm.split(' ',1)
        if op=='cmpl':
            v,r=arg.split(', '); a=(eax if r=='%eax' else ecx); b=int(v[1:],0)&0xffffffff; flag=(a,b)
        elif op=='leal':
            im,r=arg.split(', '); assert r=='%ecx' and im.endswith('(%rax)'); ecx=(eax+int(im[:-6],0))&0xffffffff
        elif op=='addl':
            v,r=arg.split(', '); assert r=='%eax'; eax=(eax+int(v[1:],0))&0xffffffff
        elif op=='leaq':
            r=arg.split(', ')[1]; assert '%rip' in arg; v=int(lines[pc][1].strip(),16)-0x180000000
            if r=='%rcx': ecx=v
            elif r=='%rdx': rdx=v
            else: raise ValueError(asm)
        elif op=='movslq':
            if arg=='(%rdx,%rcx,4), %rax': eax=target(rdx,ecx)-rdx
            elif arg=='(%rcx,%rax,4), %rax': eax=target(ecx,eax)-ecx
            else: raise ValueError(asm)
        elif op=='addq':
            if arg=='%rdx, %rax': eax+=rdx
            elif arg=='%rcx, %rax': eax+=ecx
            else: raise ValueError(asm)
        elif asm=='andq %rbx, %r15':
            pass
        elif op=='jmpq':
            assert arg=='*%rax'; pc=eax; continue
        elif op.startswith('j') and arg.startswith('0x180'):
            a,b=flag
            if {'jmp':True,'je':a==b,'jne':a!=b,'ja':a>b,'jbe':a<=b,'jg':s32(a)>s32(b),'jle':s32(a)<=s32(b),'jl':s32(a)<s32(b),'jge':s32(a)>=s32(b)}[op]:
                pc=int(arg,16)-0x180000000; continue
        else:
            return pc,trace
        pc=scan[pc]
    raise ValueError(trace)


def verify():
    cmd, lines = disasm()
    scan = dict(zip(lines, list(lines)[1:]))
    asm = lambda pc: lines[pc][0].strip()
    assert asm(0x109871) == 'xorl %r15d, %r15d'
    assert asm(0x107f27) == 'movl %r15d, %ecx'
    assert asm(0x107f3e) == 'subl %ecx, %r14d'
    assert asm(0x106481) == 'subl %edx, %ecx'
    result = []
    for selector in range(256):
        pc = target(0x139880, selector)
        immediate = re.fullmatch(r'movl \$(0x[0-9a-f]+), %eax', asm(pc))
        offset = re.fullmatch(r'xorl (0x[0-9a-f]+)\(%rcx\), %eax', asm(scan[pc]))
        assert immediate and offset
        entry, trace = dispatch(lines, scan, state(int(offset[1],16), int(immediate[1],16)))
        if entry == 0x105f6d:
            assert selector == 114 and not any('orq' in asm(x) for x in trace)
            mask, next_pc = 0, entry
        else:
            match = re.fullmatch(r'orq \$(0x[0-9a-f]+), %r15', asm(entry))
            assert match and any(asm(pc) == 'andq %rbx, %r15' for pc in trace)
            mask, next_pc = int(match[1],16), scan[entry]
        if next_pc != 0x107f27:
            assert re.fullmatch(r'movq .*\(%rip\), %rax', asm(next_pc))
            cmp = scan[next_pc]
            match = re.fullmatch(r'cmpl \$(0x[0-9a-f]+), (0x[0-9a-f]+)\(%rax\)', asm(cmp))
            assert match and struct.unpack_from('<I', KEY, int(match[2],16))[0] != int(match[1],16)
            branch = re.fullmatch(r'jne (0x[0-9a-f]+)', asm(scan[cmp]))
            assert branch
            target_pc = int(branch[1],16) - 0x180000000
            offset = re.fullmatch(r'movl (0x[0-9a-f]+)\(%rax\), %eax', asm(target_pc))
            xorkey = re.fullmatch(r'movl \$(0x[0-9a-f]+), %ecx', asm(scan[target_pc]))
            assert offset and xorkey
            tail = scan[scan[target_pc]]
            if m := re.fullmatch(r'jmp (0x[0-9a-f]+)', asm(tail)):
                tail = int(m[1],16) - 0x180000000
            assert asm(tail) == 'xorl %ecx, %eax' and asm(scan[tail]) == 'jmp 0x180104e34'
            next_state = state(int(offset[1],16), int(xorkey[1],16))
            assert next_state == 81 and dispatch(lines, scan, next_state)[0] == 0x107f27
        result.append(mask)
    path = ROOT/'polinex-src/src/main/java'/(OWNER+'.java')
    literal = path.read_text(encoding='utf-8').split('String polinex$cacheKeyMasks =',1)[1].split(';',1)[0]
    assert result == [int(token,8) for token in re.findall(r'\\([0-3][0-7]{2})',literal)]
    return {'cmd':cmd,'selectors':len(result),'common_setup_rva':'0x107f27',
            'direct_selector':255,'zero_selector':114,'mask_sha256':hashlib.sha256(bytes(result)).hexdigest()}


if __name__ == '__main__':
    print(json.dumps(verify(),indent=2))
