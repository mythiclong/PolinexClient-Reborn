import java.lang.reflect.*;
import java.util.*;
class PacketProbe {
  static void check(boolean yes, String message) { if (!yes) throw new AssertionError(message); }
  public static void main(String[] args) throws Exception {
    var outer = Class.forName(args[0]);
    var type = Arrays.stream(outer.getDeclaredClasses()).filter(c -> c.getSimpleName().startsWith("llIIllll")).findFirst().orElseThrow();
    var ctor = type.getDeclaredConstructor(long.class, String.class, List.class);
    var add = outer.getMethod("a", type); var read = outer.getMethod("a");
    var owner = outer.getDeclaredConstructor(); owner.setAccessible(true);
    var instance = owner.newInstance();
    var ancient = ctor.newInstance(Long.MIN_VALUE,"old",List.of());
    var future = ctor.newInstance(Long.MAX_VALUE,"future",List.of());
    var fresh = ctor.newInstance(System.currentTimeMillis() - 150_000L,"fresh",List.of());
    if (args.length == 1) for (String name : List.of("b","c")) {
      var predicate = outer.getDeclaredMethod(name,type); predicate.setAccessible(true);
      check((Boolean)predicate.invoke(null,ancient), name + " Long.MIN_VALUE expires without overflow");
      check(!(Boolean)predicate.invoke(null,future), name + " Long.MAX_VALUE retained");
      check(!(Boolean)predicate.invoke(null,fresh), name + " fresh retained");
    }
    var storage = Arrays.stream(outer.getDeclaredFields()).filter(f -> f.getType()==List.class).findFirst().orElseThrow();
    storage.setAccessible(true);
    @SuppressWarnings("unchecked") var list = (List<Object>)storage.get(null);
    list.clear(); list.add(ancient);
    add.invoke(instance,fresh);
    check(list.size()==1 && list.getFirst()==fresh, "append expires ancient, retains fresh");
    list.add(ancient); list.add(future);
    check(read.invoke(instance)==list && list.equals(List.of(fresh,future)), "read expires ancient, preserves identity/order");
    try { add.invoke(instance,(Object)null); throw new AssertionError("null append accepted"); }
    catch (InvocationTargetException e) { check(e.getCause() instanceof NullPointerException && list.size()==2,"null append rejects before touching history"); }
    System.out.println("PASS: both predicates, append/read pruning, identity/order and null append");
  }
}
