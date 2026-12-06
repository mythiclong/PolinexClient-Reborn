import com.google.gson.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.function.*;

public class R2022MacroJsonProbe {
    static String trace(Object x) throws Exception {
        if (x instanceof Enum<?> v) return "enum/"+v.ordinal();
        if (x == null || x instanceof String || x instanceof Number || x instanceof Boolean) return String.valueOf(x);
        if (x instanceof Map<?,?> m) {
            var j = new StringJoiner(",", "{", "}");
            for (var e : m.entrySet()) j.add(trace(e.getKey())+"="+trace(e.getValue()));
            return j.toString();
        }
        if (x instanceof List<?> xs) {
            var j = new StringJoiner(",", "[", "]");
            for (var e : xs) j.add(trace(e));
            return j.toString();
        }
        if (x instanceof BiConsumer<?,?>) return "callback";
        var j = new StringJoiner(",", "(", ")");
        for (var f : x.getClass().getDeclaredFields()) {
            if (Modifier.isStatic(f.getModifiers())) continue;
            f.setAccessible(true);
            j.add(trace(f.get(x)));
        }
        return j.toString();
    }

    public static void main(String[] args) throws Exception {
        Class<?> c = Class.forName(args[0]);
        Method init = c.getDeclaredMethod("$jnicClinit"), callback = c.getDeclaredMethod("lambda$init$1", JsonObject.class), apply = c.getDeclaredMethod("a", JsonObject.class);
        init.setAccessible(true);
        callback.setAccessible(true);
        var fields = Arrays.stream(c.getDeclaredFields()).filter(f -> f.getType() == List.class || f.getType() == Map.class || f.getType().isPrimitive() || f.getType() == String.class && !Modifier.isFinal(f.getModifiers())).toList();
        for (var f : fields) f.setAccessible(true);
        Map<String,String> fixtures = new LinkedHashMap<>();
        fixtures.put("missing", "{}");
        fixtures.put("null", "{macros:null,order:null}");
        fixtures.put("wrong-container", "{macros:42,order:false}");
        fixtures.put("empty", "{macros:[],order:[]}");
        fixtures.put("object-empty", "{macros:{}}");
        fixtures.put("item-empty", "{macros:[{}]}");
        fixtures.put("item-scalar", "{macros:[7]}");
        fixtures.put("item-id", "{macros:[{id:'one'}]}");
        fixtures.put("item-status", "{macros:[{id:'one',displayName:'One',status:'enabled',statusDescription:'Info'}],order:['one']}");
        fixtures.put("item-order", "{macros:[{id:'one',displayName:'One',status:'enabled',statusDescription:'Info',order:2},{id:'two',displayName:'Two',status:'DISABLED',order:1}],order:['two','one','one','unlisted']}");
        fixtures.put("valid-alone", "{macros:[{id:'one',displayName:'One',status:'enabled',statusDescription:'Info'}]}");
        fixtures.put("valid-empty-order", "{macros:[{id:'one',displayName:'One',status:'enabled',statusDescription:'Info'}],order:[]}");
        fixtures.put("valid-object-order", "{macros:[{id:'one',displayName:'One',status:'enabled',statusDescription:'Info'}],order:[{macro:'one'}]}");
        fixtures.put("duplicate-order", "{macros:[{id:'one',displayName:'One',status:'enabled',statusDescription:'Info'}],order:[{macro:'one'},{macro:'one'},{macro:'missing'}]}");
        fixtures.put("description-absent", "{macros:[{id:'two',displayName:'Two',status:'DISABLED'}],order:[]}");
        fixtures.put("description-null", "{macros:[{id:'two',displayName:'Two',status:'DISABLED',statusDescription:null}],order:[]}");
        fixtures.put("order-missing-macro", "{macros:[],order:[{}]}");
        fixtures.put("mixed-items", "{macros:[{id:'one',displayName:'One',status:'enabled',statusDescription:'Info'},{}]}");
        fixtures.put("macro-alias", "{macro:'one',status:'disabled',displayName:'One'}");
        fixtures.put("order-only", "{order:['two','one']}");
        fixtures.put("wrong-type", "{type:'other',macros:[{id:'one'}]}");
        fixtures.put("callback-no-type", "{type:'remove sentinel',macros:[]}");
        fixtures.put("callback-null-type", "{type:null,macros:[]}");
        fixtures.put("callback-array-type", "{type:['macro_safety_update'],macros:[{id:'one',displayName:'One',status:'safe',statusDescription:'Info'}]}");
        fixtures.put("callback-empty-array-type", "{type:[],macros:[]}");
        fixtures.put("callback-object-type", "{type:{},macros:[]}");
        fixtures.put("callback-numeric-type", "{type:12345,macros:[]}");
        fixtures.put("duplicate-id", "{macros:[{id:'one',displayName:'First',status:'safe',statusDescription:'X'},{id:'one',displayName:'Second',status:'risky',statusDescription:'Y'}]}");
        fixtures.put("gson-coercions", "{macros:[{id:7,displayName:[4],status:'unsafe',statusDescription:false}],order:[{macro:true}]}");
        fixtures.put("order-null", "{macros:[],order:null}");
        fixtures.put("order-valid-then-malformed", "{macros:[],order:[{macro:'one'},{}]}");
        fixtures.put("order-published-before-macros-fault", "{macros:null,order:[{macro:'one'}]}");
        for (var entry : fixtures.entrySet()) {
            init.invoke(null);
            var o = JsonParser.parseString(entry.getValue()).getAsJsonObject();
            if (!o.has("type")) o.addProperty("type", "macro_safety_update");
            if (entry.getKey().equals("callback-no-type")) o.remove("type");
            var before = new LinkedHashMap<Field,String>();
            for (var field : fields) before.put(field, trace(field.get(null)));
            long lo=System.currentTimeMillis();
            try {
                Object result = callback.invoke(null,o);
                if (result != kotlin.Unit.INSTANCE) throw new AssertionError("callback not singleton");
                System.out.println(entry.getKey()+" => "+result);
            }
            catch (InvocationTargetException e) { var t=e.getCause(); System.out.println(entry.getKey()+" => "+t.getClass().getName()+": "+t.getMessage()); }
            long hi=System.currentTimeMillis();
            for (var field : fields) {
                String value = trace(field.get(null));
                if (field.getName().startsWith("llIllIllIlll") && !value.equals("0")) {
                    long observed=Long.parseLong(value);
                    if (observed < lo || observed > hi) throw new AssertionError("timestamp out of observed call range");
                    value="timestamp-within-call";
                }
                if (!value.equals(before.get(field))) System.out.println("  "+field.getName().substring(0,12)+" "+value);
            }
        }
        try { apply.invoke(null,(Object)null); System.out.println("direct-null => void"); }
        catch (InvocationTargetException e) { var t=e.getCause(); System.out.println("direct-null => "+t.getClass().getName()+": "+t.getMessage()); }
    }
}
