package p000;

import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class nh2 extends bd2 {

    /* JADX INFO: renamed from: b */
    public static final za2 f8481b;

    /* JADX INFO: renamed from: c */
    public static final ScheduledExecutorService f8482c;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f8483a;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f8482c = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f8481b = new za2(Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), "RxSingleScheduler", true);
    }

    public nh2() {
        AtomicReference atomicReference = new AtomicReference();
        this.f8483a = atomicReference;
        boolean z = ed2.f3459a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, f8481b);
        if (ed2.f3459a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            ed2.f3462d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        atomicReference.lazySet(scheduledExecutorServiceNewScheduledThreadPool);
    }

    @Override // p000.bd2
    /* JADX INFO: renamed from: a */
    public final ad2 mo1016a() {
        return new mh2((ScheduledExecutorService) this.f8483a.get());
    }

    @Override // p000.bd2
    /* JADX INFO: renamed from: c */
    public final ra0 mo1018c(Runnable runnable) {
        xc2 xc2Var = new xc2(runnable);
        try {
            xc2Var.m8529a(((ScheduledExecutorService) this.f8483a.get()).submit(xc2Var));
            return xc2Var;
        } catch (RejectedExecutionException e) {
            AbstractC0694on.m6246n(e);
            return ff0.f3909a;
        }
    }
}
