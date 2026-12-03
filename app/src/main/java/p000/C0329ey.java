package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: ey */
/* JADX INFO: loaded from: classes.dex */
public final class C0329ey extends Thread {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3694o = AtomicIntegerFieldUpdater.newUpdater(C0329ey.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: a */
    public final u33 f3695a;

    /* JADX INFO: renamed from: b */
    public final w52 f3696b;

    /* JADX INFO: renamed from: c */
    public EnumC0366fy f3697c;

    /* JADX INFO: renamed from: d */
    public long f3698d;

    /* JADX INFO: renamed from: e */
    public long f3699e;

    /* JADX INFO: renamed from: f */
    public int f3700f;
    private volatile int indexInArray;

    /* JADX INFO: renamed from: m */
    public boolean f3701m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ExecutorC0403gy f3702n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public C0329ey(ExecutorC0403gy executorC0403gy, int i) {
        this.f3702n = executorC0403gy;
        setDaemon(true);
        setContextClassLoader(ExecutorC0403gy.class.getClassLoader());
        this.f3695a = new u33();
        this.f3696b = new w52();
        this.f3697c = EnumC0366fy.f4287d;
        this.nextParkedWorker = ExecutorC0403gy.f4729q;
        int iNanoTime = (int) System.nanoTime();
        this.f3700f = iNanoTime == 0 ? 42 : iNanoTime;
        m2862f(i);
    }

    /* JADX INFO: renamed from: a */
    public final np2 m2857a(boolean z) {
        np2 np2VarM2861e;
        np2 np2VarM2861e2;
        long j;
        EnumC0366fy enumC0366fy = this.f3697c;
        ExecutorC0403gy executorC0403gy = this.f3702n;
        u33 u33Var = this.f3695a;
        EnumC0366fy enumC0366fy2 = EnumC0366fy.f4284a;
        if (enumC0366fy != enumC0366fy2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0403gy.f4727o;
            do {
                j = atomicLongFieldUpdater.get(executorC0403gy);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    np2 np2VarM7628f = u33Var.m7628f();
                    return (np2VarM7628f == null && (np2VarM7628f = (np2) executorC0403gy.f4735f.m4021d()) == null) ? m2865i(1) : np2VarM7628f;
                }
            } while (!ExecutorC0403gy.f4727o.compareAndSet(executorC0403gy, j, j - 4398046511104L));
            this.f3697c = enumC0366fy2;
        }
        if (z) {
            boolean z2 = m2860d(executorC0403gy.f4730a * 2) == 0;
            if (z2 && (np2VarM2861e2 = m2861e()) != null) {
                return np2VarM2861e2;
            }
            np2 np2VarM7626d = u33Var.m7626d();
            if (np2VarM7626d != null) {
                return np2VarM7626d;
            }
            if (!z2 && (np2VarM2861e = m2861e()) != null) {
                return np2VarM2861e;
            }
        } else {
            np2 np2VarM2861e3 = m2861e();
            if (np2VarM2861e3 != null) {
                return np2VarM2861e3;
            }
        }
        return m2865i(3);
    }

    /* JADX INFO: renamed from: b */
    public final int m2858b() {
        return this.indexInArray;
    }

    /* JADX INFO: renamed from: c */
    public final Object m2859c() {
        return this.nextParkedWorker;
    }

    /* JADX INFO: renamed from: d */
    public final int m2860d(int i) {
        int i2 = this.f3700f;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f3700f = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    /* JADX INFO: renamed from: e */
    public final np2 m2861e() {
        int iM2860d = m2860d(2);
        ExecutorC0403gy executorC0403gy = this.f3702n;
        oy0 oy0Var = executorC0403gy.f4735f;
        oy0 oy0Var2 = executorC0403gy.f4734e;
        if (iM2860d == 0) {
            np2 np2Var = (np2) oy0Var2.m4021d();
            return np2Var != null ? np2Var : (np2) oy0Var.m4021d();
        }
        np2 np2Var2 = (np2) oy0Var.m4021d();
        return np2Var2 != null ? np2Var2 : (np2) oy0Var2.m4021d();
    }

    /* JADX INFO: renamed from: f */
    public final void m2862f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3702n.f4733d);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    /* JADX INFO: renamed from: g */
    public final void m2863g(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m2864h(EnumC0366fy enumC0366fy) {
        EnumC0366fy enumC0366fy2 = this.f3697c;
        boolean z = enumC0366fy2 == EnumC0366fy.f4284a;
        if (z) {
            ExecutorC0403gy.f4727o.addAndGet(this.f3702n, 4398046511104L);
        }
        if (enumC0366fy2 != enumC0366fy) {
            this.f3697c = enumC0366fy;
        }
        return z;
    }

    /* JADX INFO: renamed from: i */
    public final np2 m2865i(int i) {
        np2 np2VarM7629g;
        long jM7630h;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0403gy.f4727o;
        ExecutorC0403gy executorC0403gy = this.f3702n;
        int i2 = (int) (atomicLongFieldUpdater.get(executorC0403gy) & 2097151);
        if (i2 < 2) {
            return null;
        }
        int iM2860d = m2860d(i2);
        long jMin = Long.MAX_VALUE;
        for (int i3 = 0; i3 < i2; i3++) {
            iM2860d++;
            if (iM2860d > i2) {
                iM2860d = 1;
            }
            C0329ey c0329ey = (C0329ey) executorC0403gy.f4736m.m3288b(iM2860d);
            if (c0329ey != null && c0329ey != this) {
                u33 u33Var = c0329ey.f3695a;
                if (i != 3) {
                    u33Var.getClass();
                    int i4 = u33.f12636d.get(u33Var);
                    int i5 = u33.f12635c.get(u33Var);
                    boolean z = i == 1;
                    while (true) {
                        if (i4 == i5 || (z && u33.f12637e.get(u33Var) == 0)) {
                            np2VarM7629g = null;
                            break;
                        }
                        int i6 = i4 + 1;
                        np2VarM7629g = u33Var.m7629g(i4, z);
                        if (np2VarM7629g != null) {
                            break;
                        }
                        i4 = i6;
                    }
                } else {
                    np2VarM7629g = u33Var.m7627e();
                }
                w52 w52Var = this.f3696b;
                if (np2VarM7629g != null) {
                    w52Var.f13714a = np2VarM7629g;
                    jM7630h = -1;
                } else {
                    jM7630h = u33Var.m7630h(i, w52Var);
                }
                if (jM7630h == -1) {
                    np2 np2Var = (np2) w52Var.f13714a;
                    w52Var.f13714a = null;
                    return np2Var;
                }
                if (jM7630h > 0) {
                    jMin = Math.min(jMin, jM7630h);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f3699e = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (ExecutorC0403gy.f4728p.get(this.f3702n) != 1) {
                    EnumC0366fy enumC0366fy = this.f3697c;
                    EnumC0366fy enumC0366fy2 = EnumC0366fy.f4288e;
                    if (enumC0366fy == enumC0366fy2) {
                        break loop0;
                    }
                    np2 np2VarM2857a = m2857a(this.f3701m);
                    if (np2VarM2857a != null) {
                        this.f3699e = 0L;
                        ExecutorC0403gy executorC0403gy = this.f3702n;
                        this.f3698d = 0L;
                        if (this.f3697c == EnumC0366fy.f4286c) {
                            this.f3697c = EnumC0366fy.f4285b;
                        }
                        if (!np2VarM2857a.f8640b) {
                            try {
                                np2VarM2857a.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (m2864h(EnumC0366fy.f4285b) && !executorC0403gy.m3571y() && !executorC0403gy.m3570x(ExecutorC0403gy.f4727o.get(executorC0403gy))) {
                            executorC0403gy.m3571y();
                        }
                        try {
                            np2VarM2857a.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        ExecutorC0403gy.f4727o.addAndGet(executorC0403gy, -2097152L);
                        if (this.f3697c == enumC0366fy2) {
                            break;
                        }
                        this.f3697c = EnumC0366fy.f4287d;
                        break;
                    }
                    this.f3701m = false;
                    if (this.f3699e == 0) {
                        Object obj = this.nextParkedWorker;
                        ji3 ji3Var = ExecutorC0403gy.f4729q;
                        if (obj != ji3Var) {
                            f3694o.set(this, -1);
                            while (this.nextParkedWorker != ExecutorC0403gy.f4729q) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3694o;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                ExecutorC0403gy executorC0403gy2 = this.f3702n;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = ExecutorC0403gy.f4728p;
                                if (atomicIntegerFieldUpdater2.get(executorC0403gy2) == 1) {
                                    break;
                                }
                                EnumC0366fy enumC0366fy3 = this.f3697c;
                                EnumC0366fy enumC0366fy4 = EnumC0366fy.f4288e;
                                if (enumC0366fy3 == enumC0366fy4) {
                                    break;
                                }
                                m2864h(EnumC0366fy.f4286c);
                                Thread.interrupted();
                                if (this.f3698d == 0) {
                                    j = 2097151;
                                    this.f3698d = System.nanoTime() + this.f3702n.f4732c;
                                } else {
                                    j = 2097151;
                                }
                                LockSupport.parkNanos(this.f3702n.f4732c);
                                if (System.nanoTime() - this.f3698d >= 0) {
                                    this.f3698d = 0L;
                                    ExecutorC0403gy executorC0403gy3 = this.f3702n;
                                    synchronized (executorC0403gy3.f4736m) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(executorC0403gy3) == 1)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0403gy.f4727o;
                                                if (((int) (atomicLongFieldUpdater.get(executorC0403gy3) & j)) > executorC0403gy3.f4730a) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i = this.indexInArray;
                                                        m2862f(0);
                                                        executorC0403gy3.m3569w(this, i, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(executorC0403gy3) & j);
                                                        if (andDecrement != i) {
                                                            Object objM3288b = executorC0403gy3.f4736m.m3288b(andDecrement);
                                                            objM3288b.getClass();
                                                            C0329ey c0329ey = (C0329ey) objM3288b;
                                                            executorC0403gy3.f4736m.m3289c(i, c0329ey);
                                                            c0329ey.m2862f(i);
                                                            executorC0403gy3.m3569w(c0329ey, andDecrement, i);
                                                        }
                                                        executorC0403gy3.f4736m.m3289c(andDecrement, null);
                                                        this.f3697c = enumC0366fy4;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                            }
                        } else {
                            ExecutorC0403gy executorC0403gy4 = this.f3702n;
                            if (this.nextParkedWorker == ji3Var) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = ExecutorC0403gy.f4726n;
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(executorC0403gy4);
                                    int i2 = this.indexInArray;
                                    this.nextParkedWorker = executorC0403gy4.f4736m.m3288b((int) (j2 & 2097151));
                                    ExecutorC0403gy executorC0403gy5 = executorC0403gy4;
                                    if (ExecutorC0403gy.f4726n.compareAndSet(executorC0403gy5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i2))) {
                                        break;
                                    } else {
                                        executorC0403gy4 = executorC0403gy5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z) {
                            m2864h(EnumC0366fy.f4286c);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f3699e);
                            this.f3699e = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        m2864h(EnumC0366fy.f4288e);
    }
}
