package p000;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class n81 extends bd2 {

    /* JADX INFO: renamed from: b */
    public static final za2 f8284b;

    /* JADX INFO: renamed from: c */
    public static final za2 f8285c;

    /* JADX INFO: renamed from: d */
    public static final long f8286d = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* JADX INFO: renamed from: e */
    public static final m81 f8287e;

    /* JADX INFO: renamed from: f */
    public static final boolean f8288f;

    /* JADX INFO: renamed from: g */
    public static final k81 f8289g;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f8290a;

    static {
        m81 m81Var = new m81(new za2("RxCachedThreadSchedulerShutdown"));
        f8287e = m81Var;
        m81Var.mo724c();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        za2 za2Var = new za2(iMax, "RxCachedThreadScheduler", false);
        f8284b = za2Var;
        f8285c = new za2(iMax, "RxCachedWorkerPoolEvictor", false);
        f8288f = Boolean.getBoolean("rx2.io-scheduled-release");
        k81 k81Var = new k81(0L, null, za2Var);
        f8289g = k81Var;
        k81Var.f6665c.mo724c();
        ScheduledFuture scheduledFuture = k81Var.f6667e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = k81Var.f6666d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public n81() {
        k81 k81Var = f8289g;
        AtomicReference atomicReference = new AtomicReference(k81Var);
        this.f8290a = atomicReference;
        k81 k81Var2 = new k81(f8286d, TimeUnit.SECONDS, f8284b);
        while (!atomicReference.compareAndSet(k81Var, k81Var2)) {
            if (atomicReference.get() != k81Var) {
                k81Var2.f6665c.mo724c();
                ScheduledFuture scheduledFuture = k81Var2.f6667e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = k81Var2.f6666d;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    return;
                }
                return;
            }
        }
    }

    @Override // p000.bd2
    /* JADX INFO: renamed from: a */
    public final ad2 mo1016a() {
        return new l81((k81) this.f8290a.get());
    }
}
