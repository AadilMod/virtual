package p000;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class p50 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10151a;

    /* JADX INFO: renamed from: b */
    public final Object f10152b;

    public p50() {
        this.f10151a = 1;
        this.f10152b = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f10151a) {
            case 0:
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                threadNewThread.setName("FirebaseDatabaseWorker");
                threadNewThread.setDaemon(true);
                threadNewThread.setUncaughtExceptionHandler(new o50(this, 0));
                return threadNewThread;
            default:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + ((AtomicInteger) this.f10152b).getAndIncrement());
                return thread;
        }
    }

    public p50(o51 o51Var) {
        this.f10151a = 0;
        this.f10152b = o51Var;
    }
}
