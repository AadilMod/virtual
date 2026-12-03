package p000;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class ze2 implements Executor, Runnable {

    /* JADX INFO: renamed from: d */
    public static final Logger f15421d = Logger.getLogger(ze2.class.getName());

    /* JADX INFO: renamed from: e */
    public static final by0 f15422e;

    /* JADX INFO: renamed from: a */
    public final Executor f15423a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue f15424b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c */
    public volatile int f15425c = 0;

    static {
        by0 ye2Var;
        try {
            ye2Var = new xe2(AtomicIntegerFieldUpdater.newUpdater(ze2.class, "c"));
        } catch (Throwable th) {
            f15421d.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th);
            ye2Var = new ye2();
        }
        f15422e = ye2Var;
    }

    public ze2(Executor executor) {
        wx0.m8388l(executor, "'executor' must not be null.");
        this.f15423a = executor;
    }

    /* JADX INFO: renamed from: a */
    public final void m9138a(Runnable runnable) {
        by0 by0Var = f15422e;
        if (by0Var.mo1260v(this)) {
            try {
                this.f15423a.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.f15424b.remove(runnable);
                }
                by0Var.mo1261w(this);
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        wx0.m8388l(runnable, "'r' must not be null.");
        this.f15424b.add(runnable);
        m9138a(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        by0 by0Var = f15422e;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f15424b;
        while (true) {
            try {
                Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (RuntimeException e) {
                    f15421d.log(Level.SEVERE, "Exception while executing runnable " + runnable, (Throwable) e);
                }
            } catch (Throwable th) {
                by0Var.mo1261w(this);
                throw th;
            }
        }
        by0Var.mo1261w(this);
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        m9138a(null);
    }
}
