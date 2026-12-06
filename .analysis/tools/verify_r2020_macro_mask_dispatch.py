#!/usr/bin/env python3
"""Replay the macro-status decoder's native 256-way mask dispatch against the managed table."""
import hashlib
import json
import re
import struct
import subprocess

from verify_r2012_cache_resolver_dispatch import ARTIFACTS, KEY, ROOT, state, target


def disasm():
    cmd = ['llvm-objdump', '-d', '--no-show-raw-insn', '--start-address=0x1800b4aeb',
           '--stop-address=0x1800badf0', (ARTIFACTS/'jnic-windows-x64.static-pe.bin').relative_to(ROOT).as_posix()]
    result = subprocess.run(cmd, cwd=ROOT, check=True, capture_output=True, text=True, encoding='ascii')
    lines = {}
    for line in result.stdout.splitlines():
        if m := re.match(r'^([0-9a-f]+):\s+(.*)', line):
            lines[int(m[1], 16) - 0x180000000] = tuple(' '.join(re.sub(r' <[^>]+>', '', m[2]).split()).split('#', 1))
    assert min(lines) == 0xb4aeb and max(lines) < 0xbadf0
    return cmd, lines


def dispatch(lines, scan, value):
    pc=0xb4b87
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
            im,r=arg.split(', '); assert r=='%ecx' and im.endswith('(%rax)'); ecx=(eax+int(im[:-6] or '0',0))&0xffffffff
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
            elif arg=='(%rdi,%rax,4), %rax': eax=target(0x136f94,eax)-0x136f94
            else: raise ValueError(asm)
        elif op=='addq':
            if arg=='%rdx, %rax': eax+=rdx
            elif arg=='%rcx, %rax': eax+=ecx
            elif arg=='%rdi, %rax': eax+=0x136f94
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


from verify_r2020_macro_decoder import OWNER


def verify():
    cmd, lines = disasm()
    scan = dict(zip(lines, list(lines)[1:]))
    asm = lambda pc: lines[pc][0].strip()
    assert asm(0xb4b44) == 'xorl $0xb78a, %ecx'
    assert asm(0xb4b79) == 'xorl %r15d, %r15d'
    assert asm(0xb67b6) == 'movl %r15d, %ecx'
    masks = []
    for selector in range(256):
        pc = target(0x137470, selector)
        immediate = re.fullmatch(r'movl \$(0x[0-9a-f]+), %eax', asm(pc))
        offset = re.fullmatch(r'xorl (0x[0-9a-f]+)\(%rcx\), %eax', asm(scan[pc]))
        assert immediate and offset
        entry, trace = dispatch(lines, scan, state(int(offset[1], 16), int(immediate[1], 16)))
        value = re.fullmatch(r'orq \$(0x[0-9a-f]+), %r15', asm(entry))
        if value:
            mask, next_pc = int(value[1], 16), scan[entry]
        else:
            assert selector == 157 and entry == 0xb7dd7 and asm(trace[-2]) == 'andq %rbx, %r15'
            mask, next_pc = 0, entry
        if next_pc != 0xb67b6:
            assert re.fullmatch(r'movq .*\(%rip\), %rax', asm(next_pc))
            cmp = scan[next_pc]
            match = re.fullmatch(r'cmpl \$(0x[0-9a-f]+), (0x[0-9a-f]+)\(%rax\)', asm(cmp))
            branch = re.fullmatch(r'jne (0x[0-9a-f]+)', asm(scan[cmp]))
            assert match and branch
            equal = struct.unpack_from('<I', KEY, int(match[2], 16))[0] == int(match[1], 16)
            head = scan[scan[cmp]] if equal else int(branch[1], 16) - 0x180000000
            offset = re.fullmatch(r'movl (0x[0-9a-f]+)\(%rax\), %eax', asm(head))
            immediate = re.fullmatch(r'movl \$(0x[0-9a-f]+), %ecx', asm(scan[head]))
            assert offset and immediate
            xor = scan[scan[head]]
            if jump := re.fullmatch(r'jmp (0x[0-9a-f]+)', asm(xor)):
                xor = int(jump[1], 16) - 0x180000000
            assert asm(xor) == 'xorl %ecx, %eax' and asm(scan[xor]) == 'jmp 0x1800b4b87'
            end, _ = dispatch(lines, scan, state(int(offset[1], 16), int(immediate[1], 16)))
            assert end == 0xb67b6
        masks.append(mask)
    assert set(masks) == set(range(256))
    source = (ROOT / 'polinex-src/src/main/java' / (OWNER.replace('.', '/') + '.java')).read_text(encoding='utf-8')
    literal = source.split('String polinex$macroKeyMasks =', 1)[1].split(';', 1)[0]
    assert masks == [int(token, 8) for token in re.findall(r'\\([0-3][0-7]{2})', literal)]
    return {'cmd': cmd, 'selectors': len(masks), 'zero_selector': 157, 'convergence_rva': '0xb67b6',
            'masks_sha256': hashlib.sha256(bytes(masks)).hexdigest()}


if __name__ == '__main__':
    print(json.dumps(verify(), indent=2))
