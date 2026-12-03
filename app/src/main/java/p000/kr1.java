package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class kr1 extends ad2 {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f6913a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f6914b;

    public kr1(ThreadFactory threadFactory) {
        boolean z = ed2.f3459a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (ed2.f3459a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            ed2.f3462d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.f6913a = scheduledExecutorServiceNewScheduledThreadPool;
    }

    @Override // p000.ad2
    /* JADX INFO: renamed from: a */
    public final ra0 mo148a(Runnable runnable, TimeUnit timeUnit) {
        return this.f6914b ? ff0.f3909a : m4855d(runnable, timeUnit, null);
    }

    @Override // p000.ad2
    /* JADX INFO: renamed from: b */
    public final void mo149b(mq0 mq0Var) {
        mo148a(mq0Var, null);
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        if (this.f6914b) {
            return;
        }
        this.f6914b = true;
        this.f6913a.shutdownNow();
    }

    /* JADX INFO: renamed from: d */
    public final yc2 m4855d(Runnable runnable, TimeUnit timeUnit, C0962vu c0962vu) {
        yc2 yc2Var = new yc2(runnable, c0962vu);
        if (c0962vu != null && !c0962vu.m8040a(yc2Var)) {
            return yc2Var;
        }
        try {
            yc2Var.m8807a(this.f6913a.submit((Callable) yc2Var));
            return yc2Var;
        } catch (RejectedExecutionException e) {
            if (c0962vu != null) {
                c0962vu.m8042d(yc2Var);
            }
            AbstractC0694on.m6246n(e);
            return yc2Var;
        }
    }
}
