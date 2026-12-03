package p000;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class s40 extends eh0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: r */
    public static final s40 f11809r;

    /* JADX INFO: renamed from: s */
    public static final long f11810s;

    static {
        Long l;
        s40 s40Var = new s40();
        f11809r = s40Var;
        s40Var.m9185A(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f11810s = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // p000.eh0
    /* JADX INFO: renamed from: F */
    public final void mo2706F(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo2706F(runnable);
    }

    @Override // p000.eh0
    /* JADX INFO: renamed from: J */
    public final Thread mo2710J() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f11809r.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // p000.eh0
    /* JADX INFO: renamed from: L */
    public final void mo2712L(long j, ch0 ch0Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    /* JADX INFO: renamed from: R */
    public final synchronized void m7216R() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            m2714N();
            notifyAll();
        }
    }

    @Override // p000.eh0, p000.i60
    /* JADX INFO: renamed from: f */
    public final ta0 mo2718f(long j, ar2 ar2Var, InterfaceC1113zx interfaceC1113zx) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return wr1.f14028a;
        }
        long jNanoTime = System.nanoTime();
        bh0 bh0Var = new bh0(j2 + jNanoTime, ar2Var);
        m2715O(jNanoTime, bh0Var);
        return bh0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lq2.f7421a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    m7216R();
                    if (m2711K()) {
                        return;
                    }
                    mo2710J();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jMo2703B = mo2703B();
                    if (jMo2703B == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = f11810s + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            m7216R();
                            if (m2711K()) {
                                return;
                            }
                            mo2710J();
                            return;
                        }
                        if (jMo2703B > j2) {
                            jMo2703B = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jMo2703B > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            m7216R();
                            if (m2711K()) {
                                return;
                            }
                            mo2710J();
                            return;
                        }
                        LockSupport.parkNanos(this, jMo2703B);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            m7216R();
            if (!m2711K()) {
                mo2710J();
            }
            throw th;
        }
    }

    @Override // p000.eh0, p000.zg0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p000.AbstractC0256cy
    public final String toString() {
        return "DefaultExecutor";
    }
}
