import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/** Exercises the original/rebuilt startup method without Minecraft or network requests. */
public class R2018MacroSchedulerProbe {
    private static final String OWNER = "me.octo.client.utils.IIllIIIlllllIlIIIIlIllllIIlIlllIlIllIlllllllIIIIlIlIIlIllIlIIllllIlllIlIIllIIlIlllIlI";
    private static final String EXECUTOR = "lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll";
    private static final String NAME = "polinex-macro-safety";

    public static void main(String[] args) throws Exception {
        Class<?> type = Class.forName(OWNER);
        Method init = type.getDeclaredMethod("a");
        Method factory = type.getDeclaredMethod("lambda$init$0", Runnable.class);
        factory.setAccessible(true);
        Field published = type.getDeclaredField(EXECUTOR);
        published.setAccessible(true);
        check(published.get(null) == null, "initial executor must be null");

        AtomicInteger runs = new AtomicInteger();
        for (Runnable action : new Runnable[]{null, runs::incrementAndGet}) {
            Thread thread = (Thread) factory.invoke(null, (Object) action);
            check(thread.getState() == Thread.State.NEW, "factory started its thread");
            check(thread.isDaemon() && thread.getName().equals(NAME), "wrong factory thread identity");
            check(runs.get() == 0, "factory invoked target synchronously");
            thread.start();
            thread.join(4000);
            check(thread.getState() == Thread.State.TERMINATED, "factory worker did not terminate");
            check(runs.get() == (action == null ? 0 : 1), "target run count mismatch");
            System.out.println("factory " + (action == null ? "null" : "supplied") + ": NEW; daemon; exact name; expected target count");
        }

        List<ScheduledExecutorService> created = new ArrayList<>();
        try {
            for (int i = 0; i < 2; i++) {
                try {
                    init.invoke(null);
                } finally {
                    ScheduledExecutorService current = (ScheduledExecutorService) published.get(null);
                    if (current != null && !created.contains(current)) created.add(current);
                }
                check(created.size() == i + 1, "startup reused executor");
                ScheduledExecutorService current = created.get(i);
                Field wrapped = current.getClass().getSuperclass().getDeclaredField("e");
                wrapped.setAccessible(true);
                ScheduledThreadPoolExecutor backing = (ScheduledThreadPoolExecutor) wrapped.get(current);
                Future<String> worker = current.submit(() -> Thread.currentThread().getName() + ":" + Thread.currentThread().isDaemon());
                check(worker.get(4, TimeUnit.SECONDS).equals(NAME + ":true"), "worker identity mismatch");
                check(backing.getCorePoolSize() == 1, "not single-threaded");
                check(backing.getQueue().size() == 1, "expected one recurring task");
                RunnableScheduledFuture<?> periodic = (RunnableScheduledFuture<?>) backing.getQueue().peek();
                check(periodic.isPeriodic() && !periodic.isDone(), "task not pending as periodic");
                Field period = periodic.getClass().getDeclaredField("period");
                period.setAccessible(true);
                check(period.getLong(periodic) == TimeUnit.MINUTES.toNanos(5), "wrong fixed-rate period");
                long remaining = periodic.getDelay(TimeUnit.SECONDS);
                check(remaining > 280 && remaining <= 300, "wrong next due time after immediate first execution: " + remaining);
                check(backing.getCompletedTaskCount() >= 1, "initial tick was not completed before observer task");
                if (i != 0) check(!created.get(i - 1).isShutdown(), "second startup changed original executor lifecycle");
                System.out.printf("startup %d: fresh executor; one daemon worker; initial tick completed; fixed rate 5 min; previous executor untouched%n", i + 1);
            }
        } finally {
            for (ScheduledExecutorService executor : created) executor.shutdownNow();
            for (ScheduledExecutorService executor : created) check(executor.awaitTermination(4, TimeUnit.SECONDS), "fixture cleanup timed out");
        }
    }

    static void check(boolean ok, String detail) {
        if (!ok) throw new AssertionError(detail);
    }
}
