import com.google.gson.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.function.*;

public final class R2022MacroNotificationProbe {
    static Method reset, apply;
    static Field callbacks, listeners, state, time, initialized, aliases;
    static final List<String> events = new ArrayList<>();
    static final String[] STAGES = {"safe", "risky", "unsafe", "unknown"};

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        Class<?> c = Class.forName(args[0]);
        reset = c.getDeclaredMethod("$jnicClinit"); reset.setAccessible(true);
        apply = c.getDeclaredMethod("a", JsonObject.class);
        for (Field f : c.getDeclaredFields()) {
            f.setAccessible(true);
            String n=f.getName();
            if (n.startsWith("IllllIlIIIlI")) aliases=f;
            if (n.startsWith("IIIIlIlllllIl")) callbacks=f;
            if (n.startsWith("IIIIlIIIIlllll")) listeners=f;
            if (n.startsWith("lIIIlIIlIIIl")) state=f;
            if (n.startsWith("llIllIllIlll")) time=f;
            if (n.startsWith("IlIIlllIllII")) initialized=f;
        }
        for (String from : new String[]{"fresh", "safe", "risky", "unsafe", "unknown", "absent"}) {
            for (String to : STAGES) {
                setup(false, false);
                if (!from.equals("fresh")) send(from.equals("absent") ? "Other" : "Powder Ping", from, "previous");
                events.clear();
                time.setLong(null, -5);
                System.out.println(from+" -> "+to+" result="+send("Powder Ping",to,"now")+" events="+events+" time="+(time.getLong(null)>0));
            }
        }
        setup(true,false); send("Powder Ping","safe","old"); events.clear(); time.setLong(null,-5);
        System.out.println("listener throw result="+send("Powder Ping","risky","new")+" events="+events+" time="+(time.getLong(null)>0));
        setup(false,true); send("Powder Ping","safe","old"); events.clear(); time.setLong(null,-5);
        System.out.println("alias throw result="+send("Powder Ping","risky","new")+" events="+events+" time="+(time.getLong(null)>0));
        for (String desc : new String[]{"", " ", "  tabs\t", "\u00a7cX", "\u2014"}) {
            setup(false,false); send("Powder Ping","safe","old"); events.clear();
            System.out.println("desc="+escaped(desc)+" result="+send("Powder Ping","unsafe",desc)+" events="+events);
        }
        setup(false,false); send("Powder Ping","safe","old"); events.clear();
        System.out.println("case-insensitive-id="+send("powder ping","risky","new")+" events="+events);

        setup(false,false); send("Powder Ping","safe","old"); events.clear();
        Map<String,String> aliasMap = (Map<String,String>)aliases.get(null);
        aliasMap.clear(); aliasMap.put("Alternate", "Powder Ping"); aliasMap.put("Powder Macro", "Powder Ping");
        ((Map<String,BiConsumer<Enum<?>,String>>)callbacks.get(null)).put("Alternate", (status, desc) -> events.add("alternate:"+status.ordinal()));
        System.out.println("duplicate-alias="+send("Powder Ping","unsafe","new")+" events="+events+" alias-order="+aliasMap.keySet());
        setup(false,false); time.setLong(null,-5);
        state.set(null, new java.util.concurrent.ConcurrentHashMap<String,Object>() {
            @Override public void putAll(Map<? extends String,? extends Object> values) {
                try { events.add("putAll-init="+initialized.getBoolean(null)+":clock="+(time.getLong(null)>0)); }
                catch (IllegalAccessException e) { throw new AssertionError(e); }
                super.putAll(values);
            }
        });
        System.out.println("first-putAll="+send("Powder Ping","safe","old")+" events="+events+" final-init="+initialized.getBoolean(null));

        Class<?> recordType = Arrays.stream(c.getDeclaredClasses()).filter(t -> !t.isEnum() && Arrays.stream(t.getDeclaredConstructors()).anyMatch(ctor -> ctor.getParameterCount() == 4)).findFirst().orElseThrow();
        var ctor = Arrays.stream(recordType.getDeclaredConstructors()).filter(k -> k.getParameterCount() == 4).findFirst().orElseThrow();
        ctor.setAccessible(true);
        Method formatter = c.getDeclaredMethod("a", recordType);
        formatter.setAccessible(true);
        List<Enum<?>> constants = new ArrayList<>();
        for (Field field : ctor.getParameterTypes()[2].getDeclaredFields()) {
            if (!field.isEnumConstant()) continue;
            field.setAccessible(true);
            constants.add((Enum<?>)field.get(null));
        }
        constants.sort(Comparator.comparingInt(Enum::ordinal));
        if (constants.size() != 4) throw new AssertionError("enum size");
        for (Enum<?> status : constants) {
            for (String desc : new String[]{null, "", "unicode \u03b1"}) {
                var row = ctor.newInstance("ignored id", "ignored label", status, desc);
                var out = (String) formatter.invoke(null, row);
                System.out.println("formatter:"+status.ordinal()+":"+escaped(out));
            }
        }

    }

    @SuppressWarnings("unchecked")
    static void setup(boolean throwAll, boolean throwAlias) throws Exception {
        reset.invoke(null); events.clear();
        var all = (List<BiConsumer<Object,Enum<?>>>)listeners.get(null);
        var alias = (Map<String,BiConsumer<Enum<?>,String>>)callbacks.get(null);
        var live = (Map<String,Object>)state.get(null);
        all.add((row,prior)->{
            try {
                events.add("all:"+prior.ordinal()+":published="+(row==live.get("Powder Ping"))+":init="+initialized.getBoolean(null)+":clock="+(time.getLong(null)>0));
            } catch (IllegalAccessException e) { throw new AssertionError(e); }
            if(throwAll) throw new IllegalStateException("global fixture");
        });
        all.add((row,prior)->events.add("all2:"+prior.ordinal()));
        alias.put("Powder Macro",(status,desc)->{
            events.add("alias:"+status.ordinal()+":"+escaped(desc));
            if(throwAlias) throw new IllegalArgumentException("alias fixture");
        });
    }

    static String escaped(String s) {
        StringBuilder escaped = new StringBuilder();
        s.chars().forEach(x->{ if(x<32 || x>=127) escaped.append(String.format(Locale.ROOT,"\\u%04x",x)); else escaped.append((char)x); });
        return escaped.toString();
    }

    static String send(String id, String status, String description) throws Exception {
        JsonObject payload=new JsonObject(), item=new JsonObject(); JsonArray items=new JsonArray();
        item.addProperty("id",id); item.addProperty("displayName",id); item.addProperty("status",status); item.addProperty("statusDescription",description);
        items.add(item); payload.add("macros",items);
        try { apply.invoke(null,payload); return "ok"; }
        catch(InvocationTargetException e) { return e.getCause().getClass().getName()+":"+e.getCause().getMessage(); }
    }
}
