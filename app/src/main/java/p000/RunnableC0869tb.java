package p000;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: tb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0869tb implements Runnable, ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final CountDownLatch f12320a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b */
    public Runnable f12321b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ExecutorC0906ub f12322c;

    public RunnableC0869tb(ExecutorC0906ub executorC0906ub) {
        this.f12322c = executorC0906ub;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        iw2.m4271v(this.f12321b == null, "Only one thread may be created in an AsyncQueue.", new Object[0]);
        this.f12321b = runnable;
        this.f12320a.countDown();
        return this.f12322c.f12723b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f12320a.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        this.f12321b.run();
    }
}
