"""Differential execution of the two actual JVM instruction bodies with deterministic stand-ins for external calls.
Not a Minecraft integration test. Production fields are not written by this tool.
"""
import itertools, math, pathlib, re, struct, sys
# Inputs: javap -p -s -c outputs for the original and the rebuilt player utility class.
# Emit the full declaring class with javap; this script selects only the tick descriptor.
ALIASES = {'IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI': 'F0', 'lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl': 'F1', 'lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI': 'F2', 'lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl': 'F3', 'lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI': 'F4', 'IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII': 'F5', 'lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI': 'F6', 'llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI': 'F7', 'lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII': 'F8', 'IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll': 'F9', 'llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll': 'F10', 'lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll': 'F11', 'llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl': 'F12', 'llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII': 'F13', 'lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll': 'F14', 'IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI': 'F15'}
TICK = next(k for k, v in ALIASES.items() if v == 'F13')
if len(sys.argv) != 3:
 raise SystemExit('usage: python -B differential.py <original.javap> <rebuilt.javap>')
def code(which):
 raw=pathlib.Path(which).read_text(encoding='utf-8-sig')
 marker='  public final void a(me.octo.client.events.impl.'+TICK+');'
 start=raw.index(marker); end=re.search(r'^  \S.*;$',raw[start+3:],re.M).start()+start+3
 raw=re.sub(r'(?<!\w)[Il]{12,}(?!\w)',lambda x:ALIASES.get(x[0],x[0]),raw[start:end]).replace('me/octo/client/','pn/').replace('net/minecraft/','mc/')
 return [(int(a),b,c.strip()) for a,b,c in re.findall(r'^\s*(\d+):[ \t]+(\w+)([^\n]*)$',raw,re.M)]
def semantic(a): return a.split('//',1)[1].strip().split(' ',1)[1]
def calldesc(m):
 d=m.split(':',1)[1]; return len(re.findall(r'\[*[BCDFIJSZ]|\[*L[^;]+;',d[1:d.index(')')])), d.endswith('V')
def float32(x): return struct.unpack('f',struct.pack('f',x))[0]
def i32(x): return (x+2**31)%2**32-2**31
def run(c,cfg):
 locals={0:'receiver',1:None if cfg.get('null_event') else 'event'}; stack=[]; index={a:j for j,(a,_,__) in enumerate(c)}; traces=[]
 fs={'F1':cfg['counter'],'F3':cfg['jumping'],'F4':cfg['armed'],'F11':cfg['lastground'],'F7':True,'F5':'timer','F0':'receiver'}
 cov=set(); visits=0; ip=0
 def call(name,receiver,args):
  if 'Intrinsics.check' in name:
   if args[0] is None: raise RuntimeError(name.split('.')[1].split(':')[0]);
   return
  if name.startswith('kotlin/ranges/IntRange.'):
   receiver.extend(range(args[0],args[1]+1)); return
  if '.iterator:' in name: return [iter(receiver),None]
  if name.startswith('java/util/Iterator.hasNext:'):
   receiver[1]=next(receiver[0],None);return receiver[1] is not None
  if '/Iterator.next:' in name or '/IntIterator.nextInt:' in name: return receiver[1]
  if name.startswith('java/util/Collection.isEmpty:'):return len(receiver)==0
  if 'CollectionsKt.arrayListOf:' in name:return args[0]
  if 'Integer.valueOf:' in name:return args[0]
  traces.append((name,args))
  if '.h:()' in name:return 'gate' if cfg['gate'] else None
  if name.startswith('a:()'):return 'mc'
  if '.m:()Z' in name:return cfg['active']
  if '.onGround:' in name:return cfg['ground']
  if '.getDeltaMovement:' in name:return (0.,cfg['dy'],0.)
  if name=='w:()Z':return cfg['allowed']
  if '.O:()' in name:return 'target' if cfg['target'] else None
  if '.getYRot:' in name:return cfg['yaw']
  if name=='a:(Ljava/lang/String;)Z':return args[0] in cfg['keys']
  if name.startswith('pn/utils/player/F8.d:'):return 'directions'
  if name.startswith('pn/utils/player/F8$F10.'):return {'b':(1.,0.,0.),'c':(0.,0.,1.),'d':(0.,0.,-1.)}[name.split('.')[-1][0]]
  if name.startswith('pn/utils/player/F9.w:'):return (0.,1.,0.)
  if 'Vec3.scale:' in name:return tuple(x*args[0] for x in receiver)
  if 'Vec3.add:' in name:return tuple(x+y for x,y in zip(receiver,args[0] if len(args)==1 else args))
  if name.startswith('pn/utils/F2.a:'):return tuple(args[0])+(0,)
  if name.startswith('pn/utils/F2.g:'):return (0.,cfg['height'],0.)
  if '.getBlockState:' in name:return args[0]
  if '.offset:' in name:return receiver[:3]+(args[1],)
  if '.isAir:' in name:
   if receiver[-1]==0:return (cfg['air'] or receiver[0] < cfg['min_forward'])
   return receiver[-1]==cfg['air_at']
  if name=='pn/utils/F6.f:()V':return
  if name.startswith('pn/utils/F6.a:'):return cfg['timer_result']
  raise AssertionError(name)
 try:
  while True:
   addr,op,arg=c[ip]; cov.add(addr); ip+=1;visits+=1
   assert visits<12000
   n=arg.split('//')[0].strip()
   rx=re.fullmatch(r'([aidf])(load|store)(?:_(\d))?',op)
   if rx:
    slot=int(rx[3] or n)
    if rx[2]=='load':stack.append(locals[slot]);
    else:locals[slot]=stack.pop()
   elif op.startswith(('iconst_','dconst_')):stack.append({'m1':-1}.get(op[7:],0) if op.endswith('m1') else int(op[-1]))
   elif op in ('sipush','bipush'):stack.append(int(n))
   elif op.startswith('ldc'):
    kind,value=arg.split('//',1)[1].strip().split(' ',1); stack.append(value if kind=='String' else float(value[:-1]))
   elif op=='dup':stack.append(stack[-1])
   elif op=='pop':stack.pop()
   elif op=='pop2':stack.pop();stack.pop()
   elif op in ('fadd','fsub','dsub','dcmpl','iadd'):
    b=stack.pop();a=stack.pop(); stack.append({'fadd':lambda:float32(a+b),'fsub':lambda:float32(a-b),'dsub':lambda:a-b,'dcmpl':lambda:-1 if math.isnan(a) or math.isnan(b) else (a>b)-(a<b),'iadd':lambda:i32(a+b)}[op]())
   elif op=='goto':ip=index[int(n)]
   elif op.startswith('if'):
    b=stack.pop()
    if op in ('ifnonnull','ifnull'): take=(b is None)==(op=='ifnull')
    else:
     a,b=(stack.pop(),b) if op.startswith('if_icmp') else (b,0)
     take={'eq':a==b,'ne':a!=b,'lt':a<b,'le':a<=b,'gt':a>b,'ge':a>=b}[op[-2:]]
    if take:ip=index[int(n)]
   elif op=='iinc':slot,inc=map(int,n.split(','));locals[slot]=i32(locals[slot]+inc)
   elif op in ('getstatic','putstatic'):
    f=semantic(arg).split(':')[0].split('.')[-1]
    if op=='getstatic':stack.append(fs[f]);
    else:fs[f]=stack.pop();traces.append(('write',f,fs[f]))
   elif op=='getfield':
    name=semantic(arg).split(':',1)[0].split('.')[-1]; recv=stack.pop();
    stack.append((None if cfg.get('null_player') else 'player') if name=='player' else 'level' if name=='level' else recv[1])
   elif op.startswith('invoke'):
    name=semantic(arg); argc,void=calldesc(name); args=[stack.pop() for _ in range(argc)][::-1]; receiver=stack.pop() if op!='invokestatic' else None
    res=call(name,receiver,args)
    if not void:stack.append(res)
   elif op=='new':stack.append([])
   elif op=='instanceof':stack.append(False) # IntRange implements Iterable, not Collection.
   elif op=='anewarray':stack.append([None]*stack.pop())
   elif op=='aastore':v=stack.pop();i=stack.pop();stack.pop()[i]=v
   elif op in ('checkcast','nop'):pass
   elif op=='return':break
   else:raise AssertionError(op)
 except RuntimeError as err:traces.append(('exception',str(err)))
 return traces,fs,cov
orig, rebuilt=map(code,sys.argv[1:])
base=dict(gate=True,active=True,ground=True,dy=0.,allowed=True,target=True,yaw=13.25,keys=(),height=1.6,air=False,min_forward=0.,air_at=0,timer_result=True,counter=-1,jumping=False,armed=False,lastground=False)
variants=[dict(zip(('gate','active','ground','lastground','jumping','armed','counter','dy'),v)) for v in itertools.product((False,True),(False,True),(False,True),(False,True),(False,True),(False,True),(-1,0,499,500,2**31-1),(-1.,0.,1.,float('nan')))]
variants.extend(dict(zip(('allowed','target','air_at','min_forward','timer_result','height','keys'),v)) for v in itertools.product((False,True),(False,True),(0,2,7),(0.,1.4,10.),(False,True),(1.5,1.5001,float('nan')),((),('forward','left'),('forward','right'),('forward','left','right'),('backward','left'),('backward','right'),('left','right'),('right',),('shift',))))
variants.extend([{'null_event':True},{'null_player':True},{'null_player':True,'active':False}]); cov1=set(); cov2=set()
for val in variants:
 cfg=base|val; a,af,ac=run(orig,cfg); b,bf,bc=run(rebuilt,cfg); cov1|=ac; cov2|=bc
 assert (a,af)==(b,bf),(cfg,next(((i,x,y) for i,(x,y) in enumerate(itertools.zip_longest(a,b)) if x!=y),None),af,bf)
print(f'PASS: {len(variants)} deterministic abstract cases; original/rebuilt invocation and write traces match; visited {len(cov1)}/{len(orig)} original and {len(cov2)}/{len(rebuilt)} rebuilt instruction offsets.')
print('Assumptions: deterministic external methods; IntRange is not a Collection; modeled casts use valid JVM types. Not an original client or route-execution test.')
