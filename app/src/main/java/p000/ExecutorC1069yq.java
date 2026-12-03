package p000;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: yq */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1069yq extends ConcurrentLinkedQueue implements Executor {

    /* JADX INFO: renamed from: b */
    public static final Logger f15083b = Logger.getLogger(ExecutorC1069yq.class.getName());

    /* JADX INFO: renamed from: c */
    public static final Object f15084c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Object f15085a;

    /* JADX INFO: renamed from: a */
    public final void m8907a() throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Runnable runnable = (Runnable) poll();
        if (runnable == null) {
            this.f15085a = Thread.currentThread();
            while (true) {
                try {
                    Runnable runnable2 = (Runnable) poll();
                    if (runnable2 != null) {
                        this.f15085a = null;
                        runnable = runnable2;
                        break;
                    } else {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            throw new InterruptedException();
                        }
                    }
                } catch (Throwable th) {
                    this.f15085a = null;
                    throw th;
                }
            }
        }
        do {
            try {
                runnable.run();
            } catch (Throwable th2) {
                f15083b.log(Level.WARNING, "Runnable threw exception", th2);
            }
            runnable = (Runnable) poll();
        } while (runnable != null);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        add(runnable);
        Object obj = this.f15085a;
        if (obj != f15084c) {
            LockSupport.unpark((Thread) obj);
        } else if (remove(runnable) && AbstractC0043ar.f942b) {
            throw new RejectedExecutionException();
        }
    }

    public final void shutdown() {
        this.f15085a = f15084c;
        while (true) {
            Runnable runnable = (Runnable) poll();
            if (runnable == null) {
                return;
            }
            try {
                runnable.run();
            } catch (Throwable th) {
                f15083b.log(Level.WARNING, "Runnable threw exception", th);
            }
        }
    }
}
