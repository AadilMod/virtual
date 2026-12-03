package p000;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class fo2 implements Executor {

    /* JADX INFO: renamed from: a */
    public final Thread.UncaughtExceptionHandler f4080a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue f4081b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c */
    public final AtomicReference f4082c = new AtomicReference();

    public fo2(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f4080a = uncaughtExceptionHandler;
    }

    /* JADX INFO: renamed from: a */
    public final void m3112a() {
        AtomicReference atomicReference;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f4081b;
        do {
            Thread threadCurrentThread = Thread.currentThread();
            do {
                atomicReference = this.f4082c;
                if (atomicReference.compareAndSet(null, threadCurrentThread)) {
                    while (true) {
                        try {
                            Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                            if (runnable == null) {
                                break;
                            }
                            try {
                                runnable.run();
                            } catch (Throwable th) {
                                this.f4080a.uncaughtException(Thread.currentThread(), th);
                            }
                        } catch (Throwable th2) {
                            atomicReference.set(null);
                            throw th2;
                        }
                    }
                    atomicReference.set(null);
                }
            } while (atomicReference.get() == null);
            return;
        } while (!concurrentLinkedQueue.isEmpty());
    }

    /* JADX INFO: renamed from: b */
    public final void m3113b(Runnable runnable) {
        wx0.m8388l(runnable, "runnable is null");
        this.f4081b.add(runnable);
    }

    /* JADX INFO: renamed from: c */
    public final ev1 m3114c(Runnable runnable, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        eo2 eo2Var = new eo2(runnable);
        return new ev1(eo2Var, scheduledExecutorService.schedule(new RunnableC0624mz(this, eo2Var, runnable, 10, false), j, timeUnit));
    }

    /* JADX INFO: renamed from: d */
    public final void m3115d() {
        wx0.m8393q("Not called from the SynchronizationContext", Thread.currentThread() == this.f4082c.get());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m3113b(runnable);
        m3112a();
    }
}
