package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class eh0 extends zg0 implements i60 {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3494m = AtomicReferenceFieldUpdater.newUpdater(eh0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3495n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3496o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ long f3497p;

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ long f3498q;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = AbstractC0310ef.f3478a;
        f3498q = unsafe.objectFieldOffset(eh0.class.getDeclaredField("_queue$volatile"));
        f3495n = AtomicReferenceFieldUpdater.newUpdater(eh0.class, Object.class, "_delayed$volatile");
        f3497p = unsafe.objectFieldOffset(eh0.class.getDeclaredField("_delayed$volatile"));
        f3496o = AtomicIntegerFieldUpdater.newUpdater(eh0.class, "_isCompleted$volatile");
    }

    @Override // p000.zg0
    /* JADX INFO: renamed from: B */
    public final long mo2703B() {
        if (m9186C()) {
            return 0L;
        }
        m2707G();
        Runnable runnableM2705E = m2705E();
        if (runnableM2705E == null) {
            return m2709I();
        }
        runnableM2705E.run();
        return 0L;
    }

    /* JADX INFO: renamed from: D */
    public final void m2704D() {
        eh0 eh0Var;
        Unsafe unsafe;
        ji3 ji3Var = ho3.f5103b;
        while (true) {
            f3494m.getClass();
            Unsafe unsafe2 = AbstractC0310ef.f3478a;
            long j = f3498q;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe3 = AbstractC0310ef.f3478a;
                    eh0Var = this;
                    if (unsafe3.compareAndSwapObject(eh0Var, f3498q, (Object) null, ji3Var)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(eh0Var, j) != null) {
                        break;
                    } else {
                        this = eh0Var;
                    }
                }
            } else {
                eh0Var = this;
                if (objectVolatile instanceof kf1) {
                    ((kf1) objectVolatile).m4775c();
                    return;
                }
                if (objectVolatile == ji3Var) {
                    return;
                }
                kf1 kf1Var = new kf1(8, true);
                kf1Var.m4773a((Runnable) objectVolatile);
                do {
                    unsafe = AbstractC0310ef.f3478a;
                    if (unsafe.compareAndSwapObject(eh0Var, f3498q, objectVolatile, kf1Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(eh0Var, j) == objectVolatile);
            }
            this = eh0Var;
        }
    }

    /* JADX INFO: renamed from: E */
    public final Runnable m2705E() {
        eh0 eh0Var;
        Unsafe unsafe;
        while (true) {
            f3494m.getClass();
            Unsafe unsafe2 = AbstractC0310ef.f3478a;
            long j = f3498q;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                return null;
            }
            if (objectVolatile instanceof kf1) {
                kf1 kf1Var = (kf1) objectVolatile;
                Object objM4777e = kf1Var.m4777e();
                if (objM4777e == kf1.f6762g) {
                    kf1 kf1VarM4776d = kf1Var.m4776d();
                    while (true) {
                        Unsafe unsafe3 = AbstractC0310ef.f3478a;
                        eh0Var = this;
                        if (unsafe3.compareAndSwapObject(eh0Var, f3498q, objectVolatile, kf1VarM4776d) || unsafe3.getObjectVolatile(eh0Var, j) != objectVolatile) {
                            break;
                        }
                        this = eh0Var;
                    }
                } else {
                    return (Runnable) objM4777e;
                }
            } else {
                eh0Var = this;
                if (objectVolatile == ho3.f5103b) {
                    return null;
                }
                do {
                    unsafe = AbstractC0310ef.f3478a;
                    if (unsafe.compareAndSwapObject(eh0Var, f3498q, objectVolatile, (Object) null)) {
                        return (Runnable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(eh0Var, j) == objectVolatile);
            }
            this = eh0Var;
        }
    }

    /* JADX INFO: renamed from: F */
    public void mo2706F(Runnable runnable) {
        m2707G();
        if (!m2708H(runnable)) {
            s40.f11809r.mo2706F(runnable);
            return;
        }
        Thread threadMo2710J = mo2710J();
        if (Thread.currentThread() != threadMo2710J) {
            LockSupport.unpark(threadMo2710J);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m2707G() {
        ch0 ch0VarM5417b;
        f3495n.getClass();
        dh0 dh0Var = (dh0) AbstractC0310ef.f3478a.getObjectVolatile(this, f3497p);
        if (dh0Var == null || mq2.f7988b.get(dh0Var) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dh0Var) {
                try {
                    ch0[] ch0VarArr = dh0Var.f7989a;
                    ch0VarM5417b = null;
                    ch0 ch0Var = ch0VarArr != null ? ch0VarArr[0] : null;
                    if (ch0Var != null) {
                        ch0VarM5417b = ((jNanoTime - ch0Var.f1701a) > 0L ? 1 : ((jNanoTime - ch0Var.f1701a) == 0L ? 0 : -1)) >= 0 ? m2708H(ch0Var) : false ? dh0Var.m5417b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (ch0VarM5417b != null);
    }

    /* JADX INFO: renamed from: H */
    public final boolean m2708H(Runnable runnable) {
        Unsafe unsafe;
        Unsafe unsafe2;
        Unsafe unsafe3;
        while (true) {
            f3494m.getClass();
            Unsafe unsafe4 = AbstractC0310ef.f3478a;
            long j = f3498q;
            Object objectVolatile = unsafe4.getObjectVolatile(this, j);
            if (f3496o.get(this) == 1) {
                return false;
            }
            if (objectVolatile == null) {
                do {
                    unsafe = AbstractC0310ef.f3478a;
                    if (unsafe.compareAndSwapObject(this, f3498q, (Object) null, runnable)) {
                        return true;
                    }
                } while (unsafe.getObjectVolatile(this, j) == null);
            } else if (objectVolatile instanceof kf1) {
                kf1 kf1Var = (kf1) objectVolatile;
                int iM4773a = kf1Var.m4773a(runnable);
                if (iM4773a == 0) {
                    return true;
                }
                if (iM4773a == 1) {
                    kf1 kf1VarM4776d = kf1Var.m4776d();
                    do {
                        unsafe2 = AbstractC0310ef.f3478a;
                        if (unsafe2.compareAndSwapObject(this, f3498q, objectVolatile, kf1VarM4776d)) {
                            break;
                        }
                    } while (unsafe2.getObjectVolatile(this, j) == objectVolatile);
                } else if (iM4773a == 2) {
                    return false;
                }
            } else {
                if (objectVolatile == ho3.f5103b) {
                    return false;
                }
                kf1 kf1Var2 = new kf1(8, true);
                kf1Var2.m4773a((Runnable) objectVolatile);
                kf1Var2.m4773a(runnable);
                do {
                    unsafe3 = AbstractC0310ef.f3478a;
                    if (unsafe3.compareAndSwapObject(this, f3498q, objectVolatile, kf1Var2)) {
                        return true;
                    }
                } while (unsafe3.getObjectVolatile(this, j) == objectVolatile);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final long m2709I() {
        ch0 ch0Var;
        C0416ha c0416ha = this.f15488e;
        if (((c0416ha == null || c0416ha.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
            f3494m.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            Object objectVolatile = unsafe.getObjectVolatile(this, f3498q);
            if (objectVolatile != null) {
                if (objectVolatile instanceof kf1) {
                    long j = kf1.f6761f.get((kf1) objectVolatile);
                    if (((int) (1073741823 & j)) != ((int) ((j & 1152921503533105152L) >> 30))) {
                        return 0L;
                    }
                } else if (objectVolatile == ho3.f5103b) {
                    return Long.MAX_VALUE;
                }
            }
            f3495n.getClass();
            dh0 dh0Var = (dh0) unsafe.getObjectVolatile(this, f3497p);
            if (dh0Var != null) {
                synchronized (dh0Var) {
                    ch0[] ch0VarArr = dh0Var.f7989a;
                    ch0Var = ch0VarArr != null ? ch0VarArr[0] : null;
                }
                if (ch0Var != null) {
                    long jNanoTime = ch0Var.f1701a - System.nanoTime();
                    if (jNanoTime >= 0) {
                        return jNanoTime;
                    }
                }
            }
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: J */
    public abstract Thread mo2710J();

    /* JADX INFO: renamed from: K */
    public final boolean m2711K() {
        C0416ha c0416ha = this.f15488e;
        if (c0416ha != null ? c0416ha.isEmpty() : true) {
            f3495n.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            dh0 dh0Var = (dh0) unsafe.getObjectVolatile(this, f3497p);
            if (dh0Var != null && mq2.f7988b.get(dh0Var) != 0) {
                return false;
            }
            f3494m.getClass();
            Object objectVolatile = unsafe.getObjectVolatile(this, f3498q);
            if (objectVolatile != null) {
                if (objectVolatile instanceof kf1) {
                    long j = kf1.f6761f.get((kf1) objectVolatile);
                    return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == ho3.f5103b) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    public void mo2712L(long j, ch0 ch0Var) {
        s40.f11809r.m2715O(j, ch0Var);
    }

    /* JADX INFO: renamed from: M */
    public final void m2713M() {
        ch0 ch0VarM5417b;
        long jNanoTime = System.nanoTime();
        while (true) {
            f3495n.getClass();
            dh0 dh0Var = (dh0) AbstractC0310ef.f3478a.getObjectVolatile(this, f3497p);
            if (dh0Var == null) {
                return;
            }
            synchronized (dh0Var) {
                ch0VarM5417b = mq2.f7988b.get(dh0Var) > 0 ? dh0Var.m5417b(0) : null;
            }
            if (ch0VarM5417b == null) {
                return;
            } else {
                mo2712L(jNanoTime, ch0VarM5417b);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m2714N() {
        f3494m.getClass();
        Unsafe unsafe = AbstractC0310ef.f3478a;
        unsafe.putObjectVolatile(this, f3498q, (Object) null);
        f3495n.getClass();
        unsafe.putObjectVolatile(this, f3497p, (Object) null);
    }

    /* JADX INFO: renamed from: O */
    public final void m2715O(long j, ch0 ch0Var) {
        Thread threadMo2710J;
        int iM2716P = m2716P(j, ch0Var);
        if (iM2716P == 0) {
            if (!m2717Q(ch0Var) || Thread.currentThread() == (threadMo2710J = mo2710J())) {
                return;
            }
            LockSupport.unpark(threadMo2710J);
            return;
        }
        if (iM2716P == 1) {
            mo2712L(j, ch0Var);
        } else {
            if (iM2716P == 2) {
                return;
            }
            C0933v1.m7860g("unexpected result");
        }
    }

    /* JADX INFO: renamed from: P */
    public final int m2716P(long j, ch0 ch0Var) {
        eh0 eh0Var;
        Unsafe unsafe;
        if (f3496o.get(this) == 1) {
            return 1;
        }
        f3495n.getClass();
        Unsafe unsafe2 = AbstractC0310ef.f3478a;
        long j2 = f3497p;
        dh0 dh0Var = (dh0) unsafe2.getObjectVolatile(this, j2);
        if (dh0Var == null) {
            dh0 dh0Var2 = new dh0();
            dh0Var2.f2998c = j;
            while (true) {
                unsafe = AbstractC0310ef.f3478a;
                eh0Var = this;
                if (unsafe.compareAndSwapObject(eh0Var, f3497p, (Object) null, dh0Var2) || unsafe.getObjectVolatile(eh0Var, j2) != null) {
                    break;
                }
                this = eh0Var;
            }
            Object objectVolatile = unsafe.getObjectVolatile(eh0Var, j2);
            objectVolatile.getClass();
            dh0Var = (dh0) objectVolatile;
        } else {
            eh0Var = this;
        }
        return ch0Var.m1392d(j, dh0Var, eh0Var);
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m2717Q(ch0 ch0Var) {
        f3495n.getClass();
        dh0 dh0Var = (dh0) AbstractC0310ef.f3478a.getObjectVolatile(this, f3497p);
        ch0 ch0Var2 = null;
        if (dh0Var != null) {
            synchronized (dh0Var) {
                ch0[] ch0VarArr = dh0Var.f7989a;
                ch0Var2 = ch0VarArr != null ? ch0VarArr[0] : null;
            }
        }
        return ch0Var2 == ch0Var;
    }

    @Override // p000.i60
    /* JADX INFO: renamed from: f */
    public ta0 mo2718f(long j, ar2 ar2Var, InterfaceC1113zx interfaceC1113zx) {
        return t40.f12233a.mo2718f(j, ar2Var, interfaceC1113zx);
    }

    @Override // p000.i60
    /* JADX INFO: renamed from: g */
    public final void mo2719g(long j, C0464im c0464im) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            ah0 ah0Var = new ah0(this, j2 + jNanoTime, c0464im);
            m2715O(jNanoTime, ah0Var);
            c0464im.m4173v(new C0281dm(ah0Var, 2));
        }
    }

    @Override // p000.zg0
    public void shutdown() {
        lq2.f7421a.set(null);
        f3496o.set(this, 1);
        m2704D();
        while (mo2703B() <= 0) {
        }
        m2713M();
    }

    @Override // p000.AbstractC0256cy
    /* JADX INFO: renamed from: w */
    public final void mo1306w(InterfaceC1113zx interfaceC1113zx, Runnable runnable) {
        mo2706F(runnable);
    }
}
