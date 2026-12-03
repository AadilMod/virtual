package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class xc2 extends AtomicReference implements Callable, ra0 {

    /* JADX INFO: renamed from: c */
    public static final FutureTask f14339c;

    /* JADX INFO: renamed from: d */
    public static final FutureTask f14340d;

    /* JADX INFO: renamed from: a */
    public final Runnable f14341a;

    /* JADX INFO: renamed from: b */
    public Thread f14342b;

    static {
        me0 me0Var = xx0.f14610f;
        f14339c = new FutureTask(me0Var, null);
        f14340d = new FutureTask(me0Var, null);
    }

    public xc2(Runnable runnable) {
        this.f14341a = runnable;
    }

    /* JADX INFO: renamed from: a */
    public final void m8529a(Future future) {
        Future future2;
        do {
            future2 = (Future) get();
            if (future2 == f14339c) {
                return;
            }
            if (future2 == f14340d) {
                future.cancel(this.f14342b != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        FutureTask futureTask;
        Future future = (Future) get();
        if (future == f14339c || future == (futureTask = f14340d) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f14342b != Thread.currentThread());
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        FutureTask futureTask = f14339c;
        this.f14342b = Thread.currentThread();
        try {
            this.f14341a.run();
            return null;
        } finally {
            lazySet(futureTask);
            this.f14342b = null;
        }
    }
}
