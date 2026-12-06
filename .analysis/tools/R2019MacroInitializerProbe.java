import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
import java.util.concurrent.*;

/** Checks the exact static state and re-entry effects without launching Minecraft or using HTTP. */
public class R2019MacroInitializerProbe {
    private static final String OWNER = "me.octo.client.utils.IIllIIIlllllIlIIIIlIllllIIlIlllIlIllIlllllllIIIIlIlIIlIllIlIIllllIlllIlIIllIIlIlllIlI";
    static void check(boolean ok, String detail) { if (!ok) throw new AssertionError(detail); }
    static String hex(String s) {
        char[] chars = s.toCharArray();
        byte[] raw = new byte[chars.length * 2];
        for (int i=0; i<chars.length; i++) { raw[2*i]=(byte)chars[i]; raw[2*i+1]=(byte)(chars[i]>>>8); }
        return HexFormat.of().formatHex(raw);
    }
    static String digest(String s) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8)));
    }
    static String snapshot(Field[] f) throws Exception {
        List<String> data=new ArrayList<>();
        check(f.length == 12, "unexpected static fields");
        for (int i=0; i<f.length; i++) {
            Object v=f[i].get(null);
            String result;
            if (v instanceof String[] table) {
                check(table.length==46, "wrong array size");
                StringJoiner rows=new StringJoiner(",");
                for (String value:table) {
                    check(i==10 ? value!=null && value.intern()==value : value==null,"unexpected array value or identity");
                    rows.add(value==null ? "null" : hex(value));
                }
                result=table.length+":"+digest(rows.toString());
            } else if (v instanceof Map<?,?> m) {
                StringJoiner rows=new StringJoiner(",");
                for (var entry:m.entrySet()) rows.add(hex((String)entry.getKey())+"="+hex((String)entry.getValue()));
                check(m.size()==(i==2 ? 15 : 0), "incorrect map count");
                result=v.getClass().getName()+":"+m.size()+":"+digest(rows.toString());
            } else if (v instanceof List<?> l) {
                check(l.isEmpty(), "list not empty"); result=v.getClass().getName()+":0";
            } else if (v instanceof ScheduledExecutorService) {
                result="sentinel executor";
            } else {
                result=v instanceof String str ? digest(hex(str)) : String.valueOf(v);
            }
            data.add(f[i].getName()+"="+result);
        }
        return String.join(";",data);
    }
    static Object[] read(Field[] fs) throws Exception {
        Object[] out=new Object[fs.length];
        for(int i=0;i<fs.length;i++) out[i]=fs[i].get(null);
        return out;
    }
    public static void main(String[] args) throws Exception {
        Class<?> c=Class.forName(OWNER);
        Field[] fields=Arrays.stream(c.getDeclaredFields()).filter(x->Modifier.isStatic(x.getModifiers())).toArray(Field[]::new);
        for(Field f:fields) f.setAccessible(true);
        Method init=c.getDeclaredMethod("$jnicClinit"); init.setAccessible(true);
        String initial=snapshot(fields);
        Object[] before=read(fields);
        check(before[1].equals(600000L) && before[7]==null && before[8].equals(false) && before[9].equals(0L),"cold scalars");
        ScheduledThreadPoolExecutor sentinel=new ScheduledThreadPoolExecutor(1);
        try {
            fields[1].setLong(null,731L);
            fields[7].set(null,sentinel);
            fields[8].setBoolean(null,true);
            fields[9].setLong(null,192L);
            init.invoke(null);
            Object[] after=read(fields);
            for(int i:new int[]{0,2,3,4,5,6,10,11}) check(after[i]!=before[i],"missing replacement for "+fields[i]);
            String[] originalTable=(String[])before[10], newTable=(String[])after[10];
            for(int i=0;i<46;i++) check(originalTable[i]==newTable[i],"intern identity mismatch at "+i);
            var oldAliases=((Map<?,?>)before[2]).entrySet().iterator(); var newAliases=((Map<?,?>)after[2]).entrySet().iterator();
            while (oldAliases.hasNext()) {
                var old=oldAliases.next(); var next=newAliases.next();
                check(old.equals(next) && old.getKey()!=next.getKey() && old.getValue()!=next.getValue(),"alias identity/order");
            }
            check(after[1].equals(731L) && after[7]==sentinel && after[8].equals(false) && after[9].equals(0L),"re-entry scalars");
            String repeated=snapshot(fields);
            System.out.println("cold="+digest(initial));
            System.out.println("re-entry="+digest(repeated));
            System.out.println("46 interned strings, 46 null cache slots, 15 fresh alias pairs; executor and timeout untouched on re-entry");
        } finally { sentinel.shutdownNow(); }
    }
}
