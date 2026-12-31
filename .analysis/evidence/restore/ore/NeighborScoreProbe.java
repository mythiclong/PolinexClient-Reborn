import java.io.*;
import java.lang.reflect.*;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import it.unimi.dsi.fastutil.bytes.Byte2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.longs.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Run the primary solver's expansion and scoring, including its own node and heap.
 * The test supplies a preclassified, fully cached area and the costs of unrelated
 * terrain in isolated scoring cases. No Minecraft world or original binary is
 * needed for the frozen trace. A separate harness covers physical terrain.
 */
public final class NeighborScoreProbe {
    static final String U="me/octo/client/utils/", G=U+"player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",
            N=G+"$llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll", D=G+"$IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI", H=G+"$IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll", A=G+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", PACK=U+"IIllIIIIllIlIIIlIIIIlIIlIIllIlIIlIIlIlIlIlIIIIlllIIIIlIllllIlIllIIIIIIlllIlllIIIIllII";
    private static final String NODE="L"+N+";", DIR="L"+D+";";
    private static final String EDGE="("+NODE+NODE+"DZ)Lkotlin/Unit;";
    private static final String ADJ="("+NODE+"Lkotlin/jvm/functions/Function3;)V";
    private static final String GUARD=U+"llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll";
    private static final String[] names={G,N,D,H,A,A+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",PACK,GUARD,GUARD+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll"};
    static long key(int x,int y,int z) {return ((x&0x3ffffffL)<<38)|((y&4095L)<<26)|(z&0x3ffffffL);}
    private static final long SOURCE=key(0,64,0),TARGET=key(6,65,3);
    private static void require(boolean ok,String reason){if(!ok)throw new AssertionError(reason);}
    /** Leave the guard initializer and its accessors intact in both archives.
     * Verify signed X/Y/Z independently before comparing two implementations. */
    static void verifyCoordinates(Loader loader,Class<?> packed)throws Exception{
        var lookup=java.lang.invoke.MethodHandles.publicLookup();
        var type=java.lang.invoke.MethodType.methodType(int.class);
        Class<?> aux=loader.type(GUARD);
        var positive=lookup.findStatic(aux,"c",type);
        var zero=lookup.findStatic(aux,"d",type);
        try {
            require((int)positive.invokeExact()==104 && (int)zero.invokeExact()==0,"coordinate initialization");
        } catch(Error|Exception failure) {
            throw failure;
        } catch(Throwable failure) {
            throw new AssertionError(failure);
        }
        Object codec=packed.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").get(null);
        Method pack=method(packed,"a",int.class,int.class,int.class);
        Method x=method(packed,"b",long.class),y=method(packed,"c",long.class),z=method(packed,"d",long.class);
        for(int i:new int[]{-33554432,-201,-1,0,1,33554431})
            for(int j:new int[]{-2048,-64,-1,0,1,2047})
                for(int k:new int[]{-33554432,-33,-1,0,1,33554431}){
                    long code=(long)pack.invoke(codec,i,j,k);
                    require(code==key(i,j,k) && (int)x.invoke(codec,code)==i && (int)y.invoke(codec,code)==j
                            && (int)z.invoke(codec,code)==k,"packed coordinate "+i+","+j+","+k);
                }
    }
    static final class Loader extends ClassLoader {
        final Map<String,byte[]> definitions=new HashMap<>();
        Loader(Path path,boolean isolatedLookup)throws Exception{
            super(NeighborScoreProbe.class.getClassLoader());
            try(JarFile jar=new JarFile(path.toFile())){
                for(String owner:names){
                    try(var stream=jar.getInputStream(Objects.requireNonNull(jar.getJarEntry(owner+".class"),owner))){
                        byte[] original=stream.readAllBytes();
                        byte[] data=owner.equals(G)||owner.equals(PACK)?project(owner,original,isolatedLookup):original;
                        definitions.put(owner.replace('/','.'),data);
                    }
                }
            }
        }
        protected Class<?> findClass(String name)throws ClassNotFoundException{
            byte[] b=definitions.get(name);
            if(b==null)throw new ClassNotFoundException(name);
            return defineClass(name,b,0,b.length);
        }
        Class<?> type(String owner)throws Exception{
            Class<?> c=Class.forName(owner.replace('/','.'),true,this);
            require(c.getClassLoader()==this,"classpath leaked "+owner);
            return c;
        }
        static byte[] project(String owner,byte[] data,boolean isolatedLookup){
            boolean grid=owner.equals(G);
            ClassNode original=new ClassNode();
            new ClassReader(data).accept(original,ClassReader.SKIP_DEBUG);
            Set<String> keep=new HashSet<>(grid?
                    List.of("a"+EDGE,"a"+ADJ,"a(J"+DIR+")"+NODE,"b("+NODE+")D","b(J)D","e(J)B","c(J)Z","d(J)Z"):
                    List.of("a(III)J","b(J)I","c(J)I","d(J)I","a(JIII)J","b(JJ)J"));
            Set<String> fields=new HashSet<>(grid?
                    List.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll","lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll","IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll","IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII","IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll","llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI","lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII","IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll","IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI","lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI","lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI","llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll","llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll"):
                    List.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"));
            ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            writer.visit(original.version,ACC_SUPER|ACC_PUBLIC,owner,null,"java/lang/Object",null);
            for(FieldNode f:original.fields)if(fields.remove(f.name))
                writer.visitField(ACC_PUBLIC|ACC_STATIC,f.name,f.desc,null,null).visitEnd();
            MethodVisitor init=writer.visitMethod(ACC_PUBLIC,"<init>","()V",null,null);
            init.visitCode();init.visitVarInsn(ALOAD,0);
            init.visitMethodInsn(INVOKESPECIAL,"java/lang/Object","<init>","()V",false);
            init.visitInsn(RETURN);init.visitMaxs(1,1);init.visitEnd();
            // In alternate-guard tests the lookup itself would go past the cache
            // and access a live chunk. Isolate the two arithmetic methods there.
            if(grid && isolatedLookup) {
                require(keep.remove("e(J)B"),"lookup");
                MethodVisitor mv=writer.visitMethod(ACC_PRIVATE|ACC_FINAL,"e","(J)B",null,null);
                mv.visitCode();
                mv.visitFieldInsn(GETSTATIC,G,"IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll","Lit/unimi/dsi/fastutil/longs/Long2ByteOpenHashMap;");
                mv.visitVarInsn(LLOAD,1);
                mv.visitMethodInsn(INVOKEVIRTUAL,"it/unimi/dsi/fastutil/longs/Long2ByteOpenHashMap","get","(J)B",false);
                mv.visitInsn(IRETURN);mv.visitMaxs(3,3);mv.visitEnd();
            }
            for(MethodNode m:original.methods)if(keep.remove(m.name+m.desc)){
                // Packed-coordinate reads go to the unmodified guard class in this archive.
                m.accept(writer);
            }
            require(keep.isEmpty()&&fields.isEmpty(),"missing symbols "+keep+fields);
            writer.visitEnd();return writer.toByteArray();
        }
    }
    static final class Terrain extends Long2ByteOpenHashMap {
        final List<Long> reads=new ArrayList<>();
        public byte get(long pos){reads.add(pos);return super.get(pos);}
        void reset(){clear();reads.clear();}
    }
    static Method method(Class<?> owner,String name,Class<?>... args)throws Exception{
        Method method=owner.getDeclaredMethod(name,args);
        method.setAccessible(true);return method;
    }
    static final class Run {
        final Class<?> solver,node,delta,heap;
        final Object grid;
        Object queue;
        final Constructor<?> nodeCtor,deltaCtor;
        final Method guard,terrain,score,expand,offer,check,get,count,g,h,f,parent,step,altitude,price,block,position,offset,y;
        final Terrain area=new Terrain();
        final Long2DoubleOpenHashMap costs=new Long2DoubleOpenHashMap(),heuristics=new Long2DoubleOpenHashMap(),surroundings=new Long2DoubleOpenHashMap();
        final HashMap<Long,Object> closed=new HashMap<>();
        final HashMap<Long,List<Long>> links=new HashMap<>();
        final Byte2DoubleOpenHashMap heights=new Byte2DoubleOpenHashMap();
        Object direction(int x,int y,int z)throws Exception{return deltaCtor.newInstance(x,y,z);}
        void set(String name,Object v)throws Exception{solver.getField(name).set(null,v);}
        Object create(long pos,int type,int dx,int dy,int dz,double height)throws Exception{
            return nodeCtor.newInstance(pos,(byte)type,direction(dx,dy,dz),height);
        }
        Run(Path input,boolean isolatedLookup)throws Exception{
            this(new Loader(input,isolatedLookup));
        }
        Run(Loader loader)throws Exception{
            Class<?> packed=loader.type(PACK);
            packed.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,packed.getConstructor().newInstance());
            verifyCoordinates(loader,packed);
            Class<?> bounds=loader.type(A);
            require((int)method(bounds,"j").invoke(null)==0&&(int)method(bounds,"k").invoke(null)!=0,"unexpected search guard");
            solver=loader.type(G);node=loader.type(N);delta=loader.type(D);heap=loader.type(H);
            grid=solver.getConstructor().newInstance();
            nodeCtor=node.getConstructor(long.class,byte.class,delta,double.class);
            deltaCtor=delta.getConstructor(int.class,int.class,int.class);
            guard=method(bounds,"b",int.class);terrain=method(solver,"b",node);
            score=method(solver,"a",node,node,double.class,boolean.class);
            expand=method(solver,"a",node,Function3.class);
            offer=method(heap,"a",node);check=method(heap,"b",long.class);get=method(heap,"a",long.class);count=method(heap,"c");
            g=method(node,"g");h=method(node,"f");f=method(node,"e");parent=method(node,"h");step=method(node,"c",double.class);
            price=method(node,"b",double.class);altitude=method(node,"d");block=method(node,"b");position=method(node,"a");
            offset=method(node,"c");y=method(delta,"b");
            heuristics.defaultReturnValue(-1);surroundings.defaultReturnValue(-1);
            set("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI",grid);set("IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll",bounds.getConstructor(int.class,int.class,int.class,int.class)
                    .newInstance(Integer.MAX_VALUE,Integer.MIN_VALUE,Integer.MAX_VALUE,Integer.MIN_VALUE));
            set("lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll",8.0);set("IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII",List.of(direction(1,0,0),direction(-1,0,0),direction(0,0,1),direction(0,0,-1)));
            set("lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll",new HashSet<>(Arrays.asList((byte)7,(byte)8,(byte)9,(byte)10,(byte)11,(byte)12,(byte)13,(byte)14)));
            double[] support={1,1,.5,1,.0625,1,1.1,0,.125,.25,.375,.5,.625,.75,.875,1};
            for(int i=0;i<support.length;i++)heights.put((byte)i,support[i]);
            set("IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll",heights);set("IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll",area);set("llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI",costs);set("IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll",closed);
            set("IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI",heuristics);set("lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI",surroundings);set("lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI",TARGET);set("llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll",links);
        }
        void reset()throws Exception{
            guard.invoke(null,0);
            costs.clear();closed.clear();heuristics.clear();surroundings.clear();area.reset();links.clear();
            set("llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll",false);queue=heap.getConstructor().newInstance();set("lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII",queue);
        }
        String describe(Object n)throws ReflectiveOperationException{
            if(n==null)return "-";
            return position.invoke(n)+"/"+block.invoke(n)+"/"+y.invoke(offset.invoke(n))+"/"+altitude.invoke(n)+"/"
                 + g.invoke(n)+"/"+h.invoke(n)+"/"+f.invoke(n)+"/"+parent.invoke(n);
        }
        String state(Object test,long pos)throws Exception{
            boolean open=(boolean)check.invoke(queue,pos);
            Object value=open?get.invoke(queue,pos):null;
            return describe(test)+"|"+count.invoke(queue)+"|"+(open?(value==test?"new":"old"):"none")+"|"+describe(value)
                 +"|"+closed.containsKey(pos)+"|"+(costs.containsKey(pos)?costs.get(pos):"missing")+"|"+heuristics.get(pos)
                 +"|"+surroundings.get(pos)+"|"+area.reads;
        }

        Snapshot score(Edge edge)throws Exception{
            reset();
            int dy=(int)Math.floor(edge.rise);
            double offsetY=edge.rise-dy+1;
            long pos=key(1,64+dy,0);
            Object from=create(SOURCE,edge.from,0,0,0,1),next=create(pos,edge.to,1,dy,0,offsetY);
            step.invoke(from,4.625);
            surroundings.put(pos,edge.terrain);
            if(edge.front!=0)area.put(key(2,64+dy+(edge.to==2?-1:dy),0),(byte)edge.front);
            if(edge.status!=0) {
                double old=edge.existing;
                Object other=create(pos,edge.to,1,dy,0,offsetY);
                price.invoke(other,17.25);step.invoke(other,old);
                costs.put(pos,old);heuristics.put(pos,17.25);
                if(edge.status==1)offer.invoke(queue,other);else closed.put(pos,other);
            }
            guard.invoke(null,edge.guard);
            Object result=score.invoke(null,from,next,edge.distance,edge.special);
            require(result==Unit.INSTANCE,"bad callback return");
            return new Snapshot(state(next,pos),parent.invoke(next)!=null,(double)g.invoke(next));
        }


        String local(Shape s)throws Exception{
            reset();
            long pos=key(-201,74,388);
            Object next=create(pos,s.kind,1,s.dy,0,heights.get((byte)s.kind));
            area.put(pos,(byte)s.kind);
            int seq=0;
            SplittableRandom random=new SplittableRandom(s.seed);
            for(int x=-1;x<=1;x++)for(int z=-1;z<=1;z++){
                if(x==0&&z==0)continue;
                if(Math.abs(x)+Math.abs(z)==1){
                    area.put(key(-201+x,74,388+z),(byte)(seq++<s.match?s.support:1));
                }
                for(int level:new int[]{-1,2,Math.max(-s.dy,3),Math.max(-s.dy,3)-1}){
                    int type=s.seed==0?0:random.nextInt(3)==0?0:random.nextInt(1,16);
                    area.put(key(-201+x,74+level,388+z),(byte)type);
                }
            }
            area.put(key(-201,75,388),(byte)s.head);area.put(key(-201,76,388),(byte)s.above);
            if(s.cached)surroundings.put(pos,3.75);
            guard.invoke(null,s.guard);
            double first=(double)terrain.invoke(grid,next);
            int before=area.reads.size();
            double second=(double)terrain.invoke(grid,next);
            return first+"|"+second+"|"+surroundings.get(pos)+"|"+before+"|"+area.reads;
        }
        String exceptional(int which)throws Exception{
            reset();
            Object from=create(SOURCE,1,0,0,0,1);
            Object next=create(key(1,64,0),1,1,0,0,1);
            try{
                if(which==2)terrain.invoke(grid,new Object[]{null});
                else score.invoke(null,which==0?null:from,which==1?null:next,1,false);
                throw new AssertionError("expected null failure "+which);
            }catch(InvocationTargetException e){
                return e.getCause().getClass().getName()+"|"+state(next,key(1,64,0));
            }
        }
        String knownRoute(int mode)throws Exception {
            reset();
            long origin=key(41,127,41);
            long target=key(51,161,59);
            Object from=create(origin,1,0,0,0,1.0);
            step.invoke(from,0.0);
            area.put(origin,(byte)1);
            set("llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll",mode!=0);
            if(mode!=1)links.put(origin,switch(mode){
                case 2 -> List.of();
                case 4 -> List.of(target,key(45,129,45),target);
                default -> List.of(target);
            });
            return visitNeighbors(from,target);
        }

        String levelOrDrop(boolean flat)throws Exception {
            reset();
            long pos=key(1,64,0);
            Object next=create(pos,1,1,flat?0:-3,0,1.0);
            if(flat){
                for(int x=0;x<=2;x++)for(int y=63;y<=64;y++)for(int z=-1;z<=1;z++)area.put(key(x,y,z),(byte)1);
            }else{
                area.put(key(0,67,0),(byte)1);
                area.put(pos,(byte)1);
            }
            double cost=(double)terrain.invoke(grid,next);
            return cost+"|"+surroundings.get(pos)+"|"+area.reads;
        }
        String expand(Area spec)throws Exception{
            reset();
            int type=spec.base;
            Object from=create(SOURCE,type,0,0,0,heights.get((byte)type));
            step.invoke(from,1.25);
            area.put(SOURCE,(byte)type);
            long dest=key(1,64+spec.dy,0);
            for(int i=1;i<=5;i++)area.put(key(i,64+spec.dy,0),(byte)spec.top);
            if(spec.sides){
                for(int x=-1;x<=1;x++)for(int z:new int[]{-1,1})area.put(key(x,64,z),(byte)1);
                area.put(key(-1,64,0),(byte)1);
            }
            if(spec.roof)area.put(key(0,67,0),(byte)1);
            if(spec.link){
                set("llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll",true);
                links.put(SOURCE,List.of(key(4,68,0)));
            }
            return visitNeighbors(from,dest);
        }
        String signedBoundary(int mode)throws Exception{
            reset();
            if(mode==0){
                expand(new Area(1,1,0,true,false,false));
                long north=key(0,64,-1);
                Object value=get.invoke(queue,north);
                require(value!=null && Math.abs((double)h.invoke(value)-7.6)<1e-9,"north "+describe(value));
                return state(value,north);
            }
            int base=mode==1?0:-62;
            int z=mode==1?0:-33;
            long origin=key(0,base,z),dest=key(1,base-1,z);
            Object from=create(origin,1,0,0,0,1);
            step.invoke(from,0.0);
            area.put(origin,(byte)1);
            area.put(dest,(byte)1);
            String result=visitNeighbors(from,dest);
            Object value=get.invoke(queue,dest);
            require(value!=null && (double)altitude.invoke(value)==base && (double)g.invoke(value)==19.0,
                    "signed descent "+describe(value));
            return result;
        }
        String visitNeighbors(Object from,long dest)throws Exception{
            List<String> seen=new ArrayList<>();
            Function3<Object,Double,Boolean,Unit> visitor=(next,distance,special)->{
                try{
                    long pos=(long)position.invoke(next);
                    String before=describe(next);
                    Unit value=(Unit)score.invoke(null,from,next,distance.doubleValue(),special.booleanValue());
                    require(value==Unit.INSTANCE,"return");
                    seen.add(before+"*"+distance+":"+special+"->"+describe(next));
                    return value;
                }catch(ReflectiveOperationException e){throw new AssertionError(e);}
            };
            expand.invoke(grid,from,visitor);
            return seen.toString()+"|"+state(null,dest);
        }
    }
    record Shape(int kind,int dy,int match,int support,int head,int above,long seed,boolean cached,int guard){}
    record Area(int base,int top,int dy,boolean sides,boolean roof,boolean link){}
    record Edge(int from,int to,double rise,boolean special,double distance,double terrain,int front,int status,double existing,int guard){}
    record Snapshot(String state,boolean accepted,double cost){}

    @FunctionalInterface interface Trial { String run(Run r) throws Exception; }
    public record Trace(int cases,String sha256,Map<String,Integer> groups){}
    static final class Checks {
        final Run original,other,altOriginal,altOther;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final Map<String,Integer> counts=new LinkedHashMap<>(),differences=new LinkedHashMap<>();
        int total;
        Checks(Path a,Path b)throws Exception{
            original=new Run(a,false);other=b==null?null:new Run(b,false);
            altOriginal=new Run(a,true);altOther=b==null?null:new Run(b,true);
        }
        void test(String group,Object data,Trial trial)throws Exception{
            boolean alt=group.endsWith("-alt");
            String ref=trial.run(alt?altOriginal:original);
            digest.update((group+"\t"+data+"\t"+ref+"\n").getBytes(java.nio.charset.StandardCharsets.UTF_8));
            total++;counts.merge(group,1,Integer::sum);
            if(other!=null){
                String actual;
                try{
                    actual=trial.run(alt?altOther:other);
                }catch(InvocationTargetException failure){
                    if(!(group.equals("expand") || group.equals("preset")) || !(failure.getCause() instanceof ClassCastException))throw failure;
                    // Always fail on the previous build's invalid List-to-Node cast.
                    differences.merge("expand-ClassCastException",1,Integer::sum);
                    return;
                }
                if(!ref.equals(actual)){
                    if(differences.merge(group,1,Integer::sum)==1){
                        int i=0;
                        while(i<Math.min(ref.length(),actual.length())&&ref.charAt(i)==actual.charAt(i))i++;
                        System.out.println("first "+group+" "+data+" at "+i+" expected="+snippet(ref,i)+" actual="+snippet(actual,i));
                    }
                }
            }
        }
        static String snippet(String s,int i){return s.substring(Math.max(0,i-16),Math.min(s.length(),i+60));}
        void edge(String group,Edge e)throws Exception{test(group,e,r->r.score(e).toString());}
        void shape(String group,Shape s)throws Exception{test(group,s,r->r.local(s));}
        void map(Area spec)throws Exception{test("expand",spec,r->r.expand(spec));}
        Trace tests()throws Exception{
            for(int i=0;i<3;i++){
                int mode=i;
                test("signed",mode,r->r.signedBoundary(mode));
            }
            for(int i=0;i<3;i++){
                int invalid=i;
                test("null",i,r->r.exceptional(invalid));
            }
            for(int i=0;i<5;i++) {
                int mode=i;
                test("preset",mode,r->r.knownRoute(mode));
            }
            for(boolean flat:new boolean[]{false,true})test("known-cost",flat,r->r.levelOrDrop(flat));
            // Rise boundary is evaluated after adding the packed Y. ULPs around a raw zero would disappear.
            double u=Math.ulp(66.0);
            double[] rises={-20,-4,-2,-1.5,-1,-.75,-.5625-u,-.5625,-.5625+u,-.5,-.125,0,.125,.5,
                    .5625-u,.5625,.5625+u,.625,.875,1-u,1,1+u,1.5,2,12,Double.NaN};
            for(double rise:rises)for(int src:new int[]{1,3})for(int dst:new int[]{1,2,3,8})
                for(int ahead:new int[]{0,1,3})for(boolean special:new boolean[]{false,true})
                for(double distance:new double[]{1.0,1.4,8.0})
                    edge(special?"linked":"ordinary",new Edge(src,dst,rise,special,distance,3.75,ahead,0,0,0));
            for(int status:new int[]{1,2})for(double rise:new double[]{-1.5,-.5625,0,.625,1.25})
                for(int src:new int[]{2,3})for(int dst:new int[]{1,2,3})for(boolean special:new boolean[]{false,true})
                for(double previous:new double[]{0,4.625,5.625,7.625,8.625,15.625,1000,Double.NaN,Double.POSITIVE_INFINITY}){
                    edge(status==1?"open":"closed",new Edge(src,dst,rise,special,1,0,3,status,previous,0));
                }
            for(int status:new int[]{0,1,2})for(boolean special:new boolean[]{false,true})
                for(int src:new int[]{1,3})for(int dst:new int[]{1,3})
                for(double rise:new double[]{-1,.5,1.25})for(int ahead:new int[]{-2,0,3})
                    edge("edge-alt",new Edge(src,dst,rise,special,1,1.5,ahead,status,6.5,-1));
            for(int ground:new int[]{1,2,3,4,6,7,8,11,14,15})
                for(int dy:new int[]{-20,-4,-3,-2,-1,0,1})
                for(int matching=0;matching<=4;matching++)
                for(int support:new int[]{2,3,7,15})for(int h:new int[]{0,5})for(int top:new int[]{0,1,5}){
                    long seed=matching==0?0:78013L*support+6367L*ground+333*dy+matching;
                    shape(dy < -2?"drop":"terrain",new Shape(ground,dy,matching,support,h,top,seed,false,0));
                }
            for(int ground:new int[]{1,2,3,8})for(int dy:new int[]{-3,-1,0,1,2})
                for(int head:new int[]{0,5})for(int cap:new int[]{0,5})for(boolean cached:new boolean[]{true,false}){
                    shape("cost-alt",new Shape(ground,dy,2,15,head,cap,44,cached,1));
                    if(cached)shape("cached",new Shape(ground,dy,2,15,head,cap,44,true,0));
                }
            for(int from:new int[]{1,2,3,8,14})for(int to:new int[]{1,2,3,5,8,12,15})
                for(int dy:new int[]{-4,-2,-1,0,1,2})for(boolean side:new boolean[]{true,false})
                for(boolean roof:new boolean[]{true,false})for(boolean link:new boolean[]{true,false})
                    map(new Area(from,to,dy,side,roof,link));
            SplittableRandom holdout=new SplittableRandom(0x412ff9e76ac5123L);
            for(int i=0;i<1024;i++){
                edge("edge-random",new Edge(holdout.nextInt(1,16),holdout.nextInt(1,16),holdout.nextDouble(-20,3),
                        holdout.nextInt(4)==0,holdout.nextDouble(.5,9),holdout.nextDouble(0,18),holdout.nextInt(16),
                        holdout.nextInt(3),holdout.nextDouble(0,48),0));
                shape("shape-random",new Shape(holdout.nextInt(1,16),holdout.nextInt(-20,2),holdout.nextInt(5),holdout.nextInt(1,16),
                        holdout.nextInt(16),holdout.nextInt(16),holdout.nextLong(),false,0));
            }
            return new Trace(total,HexFormat.of().formatHex(digest.digest()),counts);
        }
    }
    public static Trace fingerprint(Path jar)throws Exception{return new Checks(jar,null).tests();}
    public static void main(String... args)throws Exception{
        Checks checks=new Checks(Path.of(args[0]),Path.of(args[1]));
        for(int base:new int[]{1,2}){
            Area spec=new Area(base,1,1,false,false,false);
            for(var r:new Run[]{checks.original,checks.other}){
                r.expand(spec);
                System.out.println("corridor "+(r==checks.original?"reference":"candidate")+" base="+base
                        +" queue="+r.count.invoke(r.queue)+" costs="+r.costs.size()+" value="+r.costs.get(key(1,65,0)));
            }
        }
        for(boolean flat:new boolean[]{true,false})
            System.out.println("local flat="+flat+" reference="+checks.original.levelOrDrop(flat).split("\\|")[0]
                    +" candidate="+checks.other.levelOrDrop(flat).split("\\|")[0]);
        Trace trace=checks.tests();
        System.out.println("reference "+trace);
        System.out.println("differences "+checks.differences);
        if(!checks.differences.isEmpty())throw new AssertionError("changed neighbor decisions or effects");
        System.out.println("PASS "+trace.cases()+" neighbor scoring, frontier, terrain and expansion cases");
    }
}
