package p000;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class k81 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final long f6663a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue f6664b;

    /* JADX INFO: renamed from: c */
    public final C0962vu f6665c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f6666d;

    /* JADX INFO: renamed from: e */
    public final ScheduledFuture f6667e;

    /* JADX INFO: renamed from: f */
    public final ThreadFactory f6668f;

    public k81(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
        k81 k81Var;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
        this.f6663a = nanos;
        this.f6664b = new ConcurrentLinkedQueue();
        this.f6665c = new C0962vu(0);
        this.f6668f = threadFactory;
        if (timeUnit != null) {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, n81.f8285c);
            k81Var = this;
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(k81Var, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            k81Var = this;
            scheduledExecutorServiceNewScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        k81Var.f6666d = scheduledExecutorServiceNewScheduledThreadPool;
        k81Var.f6667e = scheduledFutureScheduleWithFixedDelay;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue<m81> concurrentLinkedQueue = this.f6664b;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        for (m81 m81Var : concurrentLinkedQueue) {
            if (m81Var.f7659c > jNanoTime) {
                return;
            }
            if (concurrentLinkedQueue.remove(m81Var)) {
                this.f6665c.m8042d(m81Var);
            }
        }
    }
}
