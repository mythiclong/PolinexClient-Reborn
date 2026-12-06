import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;

public final class R2023StartupRegistrationProbe {
    private static final String OWNER="me.octo.client.IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII";
    private static final String GUARD=OWNER+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    private static final String HOLDER="me.octo.client.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    private static final String INSTANCE="IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl";
    private static final String FLAG="lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII";
    private static final String REGISTRATIONS="lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI";

    static Field field(Class<?> owner, String name) throws Exception {
        Field f=owner.getDeclaredField(name); f.setAccessible(true); return f;
    }

    public static void main(String[] args) throws Exception {
        Class<?> owner=Class.forName(OWNER), guard=Class.forName(GUARD), holder=Class.forName(HOLDER);
        Object self=field(owner,INSTANCE).get(null), bus=field(holder,FLAG).get(field(holder,INSTANCE).get(null));
        Field flag=field(owner,FLAG), registrations=field(bus.getClass(),REGISTRATIONS);
        Method invoke=owner.getDeclaredMethod("d"), setGuard=guard.getDeclaredMethod("b",boolean.class);
        Method isOpen=guard.getDeclaredMethod("e"), remove=bus.getClass().getDeclaredMethod("b",Object.class);
        var live=(Map<?,?>)registrations.get(bus);
        if (flag.getBoolean(null) || live.containsKey(self)) throw new AssertionError("cold state");
        if (!owner.isInstance(self)) throw new AssertionError("receiver");
        run("closed-cold",self,invoke,flag,setGuard,isOpen,live,true,false,0);
        run("open-cold",self,invoke,flag,setGuard,isOpen,live,false,true,-1);
        Object registration=live.get(self);
        run("open-repeat",self,invoke,flag,setGuard,isOpen,live,false,true,-1);
        run("closed-after-registration",self,invoke,flag,setGuard,isOpen,live,true,true,-1);
        if (live.get(self)!=registration) throw new AssertionError("registration replaced");
        remove.invoke(bus,self);
        if (live.containsKey(self)) throw new AssertionError("fixture removal failed");
        flag.setBoolean(null,false);
        NoWhenBranchMatchedException injected=new NoWhenBranchMatchedException("bus fixture");
        registrations.set(bus,new ConcurrentHashMap<Object,Object>() {
            @Override public boolean containsKey(Object key) {
                if (key!=self || flagValue(flag)) throw new AssertionError("unexpected receiver or premature flag");
                throw injected;
            }
        });
        try {
            setGuard.invoke(null,false);
            try {
                invoke.invoke(self);
                throw new AssertionError("exception lost");
            } catch (InvocationTargetException e) {
                if(e.getCause()!=injected || flag.getBoolean(null)) throw new AssertionError("exception identity or premature flag",e);
                System.out.println("guard-open bus exception propagated by identity; flag=false");
            }
        } finally { registrations.set(bus,live); }
        run("retry-after-failure",self,invoke,flag,setGuard,isOpen,live,false,true,-1);
    }
    private static boolean flagValue(Field f) {
        try { return f.getBoolean(null); } catch(IllegalAccessException e) { throw new AssertionError(e); }
    }
    private static void run(String name,Object self,Method invoke,Field flag,Method setGuard,Method isOpen,
                            Map<?,?> live,boolean closed,boolean expectedFlag,int expectListeners) throws Exception {
        setGuard.invoke(null,closed);
        if ((boolean)isOpen.invoke(null)==closed) throw new AssertionError("guard fixture");
        invoke.invoke(self);
        List<?> found=(List<?>)live.get(self);
        int listeners=found==null?0:found.size();
        if (flag.getBoolean(null)!=expectedFlag || (expectListeners==0 ? listeners!=0 : listeners<=0)) throw new AssertionError(name+" flag="+flag.getBoolean(null)+" count="+listeners);
        System.out.println(name+" flag="+expectedFlag+" listeners="+listeners);
    }
}
