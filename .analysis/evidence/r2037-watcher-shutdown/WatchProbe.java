import java.nio.file.*;
import java.util.*;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.*;
import me.octo.client.lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII;
class WatchProbe {
  static final class TestSetting extends lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<Integer> {
    private final Path path;
    TestSetting(Path path) { super("Watch test", "", new String[0], "", "", ""); this.path=path; }
    protected Path E(){return path;}
    protected Object a(Continuation<? super Map<String,? extends Integer>> c){return Map.of();}
    public String a(Integer s){return s.toString();}
    public String b(Integer s){return s.toString();}
  }
  static final class FaultKey implements WatchKey {
    final Path path; boolean called;
    FaultKey(Path path) {this.path=path;}
    public boolean isValid(){return true;}
    public List<WatchEvent<?>> pollEvents(){return List.of();}
    public boolean reset(){return true;}
    public Watchable watchable(){return path;}
    public void cancel(){called=true;throw new IllegalStateException("fixture key failure");}
  }
  static void check(boolean yes,String msg){if(!yes)throw new AssertionError(msg);}
  public static void main(String[] args) throws Exception {
    var dir=Files.createDirectories(Path.of(args[0])); var setting=new TestSetting(dir);
    String mode=args.length>1?args[1]:"normal";
    WatchService service=null; java.lang.reflect.Field serviceField=null; CoroutineScope scope=null;
    Map<Path,WatchKey> keys=null; var jobs=new ArrayList<Job>(); var jobFields=new ArrayList<java.lang.reflect.Field>();
    for (var field:TestSetting.class.getSuperclass().getDeclaredFields()) {
      field.setAccessible(true);
      if(field.getType()==WatchService.class){serviceField=field;service=(WatchService)field.get(setting);}
      if(field.getType()==CoroutineScope.class)scope=(CoroutineScope)field.get(setting);
      if(field.getType()==Job.class)jobFields.add(field);
      if(field.getGenericType().getTypeName().contains("WatchKey"))keys=(Map<Path,WatchKey>)field.get(setting);
    }
    check(service!=null&&scope!=null&&keys!=null&&jobFields.size()==2,"setup");
    // The constructor launches asynchronous field initialization. Wait for both writers before injecting isolated jobs.
    long deadline=System.nanoTime()+java.util.concurrent.TimeUnit.SECONDS.toNanos(3);
    while((jobFields.get(0).get(setting)==null||jobFields.get(1).get(setting)==null)&&System.nanoTime()<deadline)Thread.sleep(10);
    for(var field:jobFields){var job=JobKt.Job((Job)null);jobs.add(job);field.set(setting,job);}
    var key=dir.register(service,StandardWatchEventKinds.ENTRY_CREATE);keys.put(dir,key);
    check(key.isValid() && CoroutineScopeKt.isActive(scope),"watch resources initially active");
    var broken=new FaultKey(dir.resolve("fake"));
    if(mode.equals("key-failure"))keys.put(broken.path,broken);
    if(mode.equals("close-failure")){
      var actual=service;
      serviceField.set(setting,new WatchService(){
        boolean thrown;
        public WatchKey poll(){return actual.poll();}
        public WatchKey poll(long time,java.util.concurrent.TimeUnit unit) throws InterruptedException{return actual.poll(time,unit);}
        public WatchKey take() throws InterruptedException{return actual.take();}
        public void close() throws java.io.IOException{actual.close();if(!thrown){thrown=true;throw new java.io.IOException("fixture close failure");}}
      });
    }
    boolean gated=mode.equals("non-null");
    var oldGate=me.octo.client.IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
    check(oldGate==null,"unexpected baseline gate");
    if(gated)me.octo.client.IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.b(new String[0]);
    var console=System.out; var message=new java.io.ByteArrayOutputStream();
    if(mode.equals("close-failure"))System.setOut(new java.io.PrintStream(message));
    try { setting.G(); } finally { System.setOut(console); me.octo.client.IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.b(oldGate); }
    check(!key.isValid() && (gated?keys.get(dir)==key&&keys.size()==1:keys.isEmpty()),"watch key invalidated and map semantics");
    check(!mode.equals("key-failure")||broken.called,"failed key was visited");
    check(!mode.equals("close-failure")||message.toString().strip().equals("[WatchDrivenDropdownSetting] Failed to close WatchService: fixture close failure"),"original close failure output");
    check(jobFields.get(0).get(setting)==jobs.get(0)&&jobFields.get(1).get(setting)==jobs.get(1),"fixture jobs not replaced concurrently");
    check(jobs.get(0).isCancelled()!=gated && jobs.get(1).isCancelled() && !CoroutineScopeKt.isActive(scope),"jobs and scope cancelled according to gate");
    try { service.poll(); throw new AssertionError("service still open"); }
    catch(ClosedWatchServiceException expected) { }
    setting.G();
    check(keys.isEmpty(),"second G() clears map with null gate");
    System.out.println("PASS: "+mode);
  }
}
