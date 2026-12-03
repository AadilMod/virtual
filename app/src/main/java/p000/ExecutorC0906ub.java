package p000;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: ub */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0906ub implements Executor {

    /* JADX INFO: renamed from: a */
    public final C0831sb f12722a;

    /* JADX INFO: renamed from: b */
    public final Thread f12723b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0980wb f12724c;

    public ExecutorC0906ub(C0980wb c0980wb) {
        this.f12724c = c0980wb;
        RunnableC0869tb runnableC0869tb = new RunnableC0869tb(this);
        Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnableC0869tb);
        this.f12723b = threadNewThread;
        threadNewThread.setName("FirestoreWorker");
        threadNewThread.setDaemon(true);
        threadNewThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: rb
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                this.f11427a.f12724c.m8223d(th);
            }
        });
        C0831sb c0831sb = new C0831sb(this, runnableC0869tb, 0);
        this.f12722a = c0831sb;
        c0831sb.setKeepAliveTime(3L, TimeUnit.SECONDS);
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        this.f12722a.execute(runnable);
    }
}
