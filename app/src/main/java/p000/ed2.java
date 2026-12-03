package p000;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class ed2 {

    /* JADX INFO: renamed from: a */
    public static final boolean f3459a;

    /* JADX INFO: renamed from: b */
    public static final int f3460b;

    /* JADX INFO: renamed from: c */
    public static final AtomicReference f3461c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap f3462d = new ConcurrentHashMap();

    static {
        boolean zEquals;
        int i;
        try {
            String property = System.getProperty("rx2.purge-enabled");
            zEquals = property == null ? true : "true".equals(property);
        } catch (Throwable unused) {
        }
        f3459a = zEquals;
        if (zEquals) {
            try {
                String property2 = System.getProperty("rx2.purge-period-seconds");
                i = property2 == null ? 1 : Integer.parseInt(property2);
            } catch (Throwable unused2) {
            }
        }
        f3460b = i;
        if (!f3459a) {
            return;
        }
        while (true) {
            AtomicReference atomicReference = f3461c;
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) atomicReference.get();
            if (scheduledExecutorService != null) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new za2("RxSchedulerPurge"));
            do {
                if (atomicReference.compareAndSet(scheduledExecutorService, scheduledExecutorServiceNewScheduledThreadPool)) {
                    me0 me0Var = new me0(2);
                    long j = f3460b;
                    scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(me0Var, j, j, TimeUnit.SECONDS);
                    return;
                }
            } while (atomicReference.get() == scheduledExecutorService);
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
    }
}
