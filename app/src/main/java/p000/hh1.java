package p000;

import android.os.AsyncTask;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes.dex */
public final class hh1 implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4981a = 1;

    /* JADX INFO: renamed from: b */
    public Executor f4982b;

    /* JADX INFO: renamed from: c */
    public final Object f4983c;

    public hh1() {
        Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
        this.f4983c = new Semaphore(4);
        this.f4982b = executor;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m3712a() {
        Executor executor = this.f4982b;
        if (executor != null) {
            ((ys1) this.f4983c).mo4557n(executor);
            this.f4982b = null;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Executor executor;
        switch (this.f4981a) {
            case 0:
                synchronized (this) {
                    try {
                        if (this.f4982b == null) {
                            Executor executor2 = (Executor) ((ys1) this.f4983c).mo4556d();
                            Executor executor3 = this.f4982b;
                            if (executor2 == null) {
                                throw new NullPointerException(lt2.m5146B("%s.getObject()", executor3));
                            }
                            this.f4982b = executor2;
                        }
                        executor = this.f4982b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                executor.execute(runnable);
                return;
            default:
                if (!((Semaphore) this.f4983c).tryAcquire()) {
                    runnable.run();
                    return;
                }
                try {
                    this.f4982b.execute(new bo0(16, this, runnable));
                    return;
                } catch (RejectedExecutionException unused) {
                    runnable.run();
                    return;
                }
        }
    }

    public hh1(ys1 ys1Var) {
        wx0.m8388l(ys1Var, "executorPool");
        this.f4983c = ys1Var;
    }
}
