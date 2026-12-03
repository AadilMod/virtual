package p000;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: gy */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0403gy implements Executor, Closeable {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicLongFieldUpdater f4726n = AtomicLongFieldUpdater.newUpdater(ExecutorC0403gy.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ AtomicLongFieldUpdater f4727o = AtomicLongFieldUpdater.newUpdater(ExecutorC0403gy.class, "controlState$volatile");

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4728p = AtomicIntegerFieldUpdater.newUpdater(ExecutorC0403gy.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: q */
    public static final ji3 f4729q = new ji3("NOT_IN_STACK", 5);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a */
    public final int f4730a;

    /* JADX INFO: renamed from: b */
    public final int f4731b;

    /* JADX INFO: renamed from: c */
    public final long f4732c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d */
    public final String f4733d;

    /* JADX INFO: renamed from: e */
    public final oy0 f4734e;

    /* JADX INFO: renamed from: f */
    public final oy0 f4735f;

    /* JADX INFO: renamed from: m */
    public final g82 f4736m;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public ExecutorC0403gy(int i, int i2, long j, String str) {
        this.f4730a = i;
        this.f4731b = i2;
        this.f4732c = j;
        this.f4733d = str;
        if (i < 1) {
            C0933v1.m7864k(li2.m5066g("Core pool size ", i, " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            C0933v1.m7864k(li2.m5065f("Max pool size ", i2, i, " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            C0933v1.m7864k(li2.m5066g("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.f4734e = new oy0();
        this.f4735f = new oy0();
        this.f4736m = new g82((i + 1) * 2);
        this.controlState$volatile = ((long) i) << 42;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        np2 np2VarM2857a;
        if (f4728p.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            C0329ey c0329ey = null;
            C0329ey c0329ey2 = threadCurrentThread instanceof C0329ey ? (C0329ey) threadCurrentThread : null;
            if (c0329ey2 != null && c0329ey2.f3702n == this) {
                c0329ey = c0329ey2;
            }
            synchronized (this.f4736m) {
                i = (int) (f4727o.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objM3288b = this.f4736m.m3288b(i2);
                    objM3288b.getClass();
                    C0329ey c0329ey3 = (C0329ey) objM3288b;
                    if (c0329ey3 != c0329ey) {
                        while (c0329ey3.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(c0329ey3);
                            c0329ey3.join(10000L);
                        }
                        c0329ey3.f3695a.m7625c(this.f4735f);
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.f4735f.m4019b();
            this.f4734e.m4019b();
            while (true) {
                if (c0329ey != null) {
                    np2VarM2857a = c0329ey.m2857a(true);
                    if (np2VarM2857a == null) {
                        np2VarM2857a = (np2) this.f4734e.m4021d();
                        if (np2VarM2857a == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    np2VarM2857a = (np2) this.f4734e.m4021d();
                    if (np2VarM2857a == null && (np2VarM2857a = (np2) this.f4735f.m4021d()) == null) {
                        break;
                    }
                }
                try {
                    np2VarM2857a.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (c0329ey != null) {
                c0329ey.m2864h(EnumC0366fy.f4288e);
            }
            f4726n.set(this, 0L);
            f4727o.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m3568g(runnable, false);
    }

    /* JADX INFO: renamed from: f */
    public final int m3567f() {
        synchronized (this.f4736m) {
            try {
                if (f4728p.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f4727o;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.f4730a) {
                    return 0;
                }
                if (i >= this.f4731b) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.f4736m.m3288b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C0329ey c0329ey = new C0329ey(this, i3);
                this.f4736m.m3289c(i3, c0329ey);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                c0329ey.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3568g(Runnable runnable, boolean z) {
        np2 pp2Var;
        EnumC0366fy enumC0366fy;
        qp2.f11098f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof np2) {
            pp2Var = (np2) runnable;
            pp2Var.f8639a = jNanoTime;
            pp2Var.f8640b = z;
        } else {
            pp2Var = new pp2(runnable, jNanoTime, z);
        }
        boolean z2 = pp2Var.f8640b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4727o;
        long jAddAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        C0329ey c0329ey = null;
        C0329ey c0329ey2 = threadCurrentThread instanceof C0329ey ? (C0329ey) threadCurrentThread : null;
        if (c0329ey2 != null && c0329ey2.f3702n == this) {
            c0329ey = c0329ey2;
        }
        if (c0329ey != null && (enumC0366fy = c0329ey.f3697c) != EnumC0366fy.f4288e && (pp2Var.f8640b || enumC0366fy != EnumC0366fy.f4285b)) {
            c0329ey.f3701m = true;
            pp2Var = c0329ey.f3695a.m7623a(pp2Var);
        }
        if (pp2Var != null) {
            if (!(pp2Var.f8640b ? this.f4735f.m4018a(pp2Var) : this.f4734e.m4018a(pp2Var))) {
                throw new RejectedExecutionException(li2.m5071l(new StringBuilder(), this.f4733d, " was terminated"));
            }
        }
        if (z2) {
            if (m3571y() || m3570x(jAddAndGet)) {
                return;
            }
            m3571y();
            return;
        }
        if (m3571y() || m3570x(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m3571y();
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        g82 g82Var = this.f4736m;
        int iM3287a = g82Var.m3287a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iM3287a; i6++) {
            C0329ey c0329ey = (C0329ey) g82Var.m3288b(i6);
            if (c0329ey != null) {
                int iM7624b = c0329ey.f3695a.m7624b();
                int iOrdinal = c0329ey.f3697c.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iM7624b);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM7624b);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (iM7624b > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iM7624b);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        p41.m6402a();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = f4727o.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f4733d);
        sb4.append('@');
        sb4.append(f40.m2937l(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.f4730a;
        sb4.append(i7);
        sb4.append(", max = ");
        sb4.append(this.f4731b);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f4734e.m4020c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f4735f.m4020c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    /* JADX INFO: renamed from: w */
    public final void m3569w(C0329ey c0329ey, int i, int i2) {
        while (true) {
            long j = f4726n.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objM2859c = c0329ey.m2859c();
                    while (true) {
                        if (objM2859c == f4729q) {
                            i3 = -1;
                            break;
                        }
                        if (objM2859c == null) {
                            i3 = 0;
                            break;
                        }
                        C0329ey c0329ey2 = (C0329ey) objM2859c;
                        int iM2858b = c0329ey2.m2858b();
                        if (iM2858b != 0) {
                            i3 = iM2858b;
                            break;
                        }
                        objM2859c = c0329ey2.m2859c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                ExecutorC0403gy executorC0403gy = this;
                if (f4726n.compareAndSet(executorC0403gy, j, ((long) i3) | j2)) {
                    return;
                } else {
                    this = executorC0403gy;
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m3570x(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.f4730a;
        if (i < i2) {
            int iM3567f = m3567f();
            if (iM3567f == 1 && i2 > 1) {
                m3567f();
            }
            if (iM3567f > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m3571y() {
        ExecutorC0403gy executorC0403gy;
        ji3 ji3Var;
        int iM2858b;
        while (true) {
            long j = f4726n.get(this);
            C0329ey c0329ey = (C0329ey) this.f4736m.m3288b((int) (2097151 & j));
            if (c0329ey == null) {
                c0329ey = null;
                executorC0403gy = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object objM2859c = c0329ey.m2859c();
                while (true) {
                    ji3Var = f4729q;
                    if (objM2859c == ji3Var) {
                        iM2858b = -1;
                        break;
                    }
                    if (objM2859c == null) {
                        iM2858b = 0;
                        break;
                    }
                    C0329ey c0329ey2 = (C0329ey) objM2859c;
                    iM2858b = c0329ey2.m2858b();
                    if (iM2858b != 0) {
                        break;
                    }
                    objM2859c = c0329ey2.m2859c();
                    j = j;
                }
                if (iM2858b >= 0) {
                    ExecutorC0403gy executorC0403gy2 = this;
                    boolean zCompareAndSet = f4726n.compareAndSet(executorC0403gy2, j, ((long) iM2858b) | j2);
                    executorC0403gy = executorC0403gy2;
                    if (zCompareAndSet) {
                        c0329ey.m2863g(ji3Var);
                    }
                    this = executorC0403gy;
                } else {
                    continue;
                }
            }
            if (c0329ey == null) {
                return false;
            }
            if (C0329ey.f3694o.compareAndSet(c0329ey, -1, 0)) {
                LockSupport.unpark(c0329ey);
                return true;
            }
            this = executorC0403gy;
        }
    }
}
