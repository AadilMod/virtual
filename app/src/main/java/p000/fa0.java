package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class fa0 extends ha0 implements InterfaceC0512jy, InterfaceC0659nx {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3850n = AtomicReferenceFieldUpdater.newUpdater(fa0.class, Object.class, "_reusableCancellableContinuation$volatile");

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ long f3851o = AbstractC0310ef.f3478a.objectFieldOffset(fa0.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d */
    public final AbstractC0256cy f3852d;

    /* JADX INFO: renamed from: e */
    public final AbstractC0704ox f3853e;

    /* JADX INFO: renamed from: f */
    public Object f3854f;

    /* JADX INFO: renamed from: m */
    public final Object f3855m;

    public fa0(AbstractC0256cy abstractC0256cy, AbstractC0704ox abstractC0704ox) {
        super(-1);
        this.f3852d = abstractC0256cy;
        this.f3853e = abstractC0704ox;
        this.f3854f = gf2.f4463a;
        this.f3855m = v41.m7898w(abstractC0704ox.getContext());
    }

    @Override // p000.InterfaceC0512jy
    public final InterfaceC0512jy getCallerFrame() {
        return this.f3853e;
    }

    @Override // p000.InterfaceC0659nx
    public final InterfaceC1113zx getContext() {
        return this.f3853e.getContext();
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: i */
    public final Object mo3013i() {
        Object obj = this.f3854f;
        this.f3854f = gf2.f4463a;
        return obj;
    }

    /* JADX INFO: renamed from: j */
    public final void m3014j() {
        do {
            f3850n.getClass();
        } while (AbstractC0310ef.f3478a.getObjectVolatile(this, f3851o) == gf2.f4464b);
    }

    /* JADX INFO: renamed from: k */
    public final C0464im m3015k() {
        fa0 fa0Var;
        ji3 ji3Var = gf2.f4464b;
        while (true) {
            f3850n.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f3851o;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(this, j, ji3Var);
                return null;
            }
            if (objectVolatile instanceof C0464im) {
                while (true) {
                    Unsafe unsafe2 = AbstractC0310ef.f3478a;
                    fa0 fa0Var2 = this;
                    boolean zCompareAndSwapObject = unsafe2.compareAndSwapObject(fa0Var2, f3851o, objectVolatile, ji3Var);
                    fa0Var = fa0Var2;
                    if (zCompareAndSwapObject) {
                        return (C0464im) objectVolatile;
                    }
                    if (unsafe2.getObjectVolatile(fa0Var, j) != objectVolatile) {
                        break;
                    }
                    this = fa0Var;
                }
            } else {
                fa0Var = this;
                if (objectVolatile != ji3Var && !(objectVolatile instanceof Throwable)) {
                    p41.m6405d(objectVolatile, "Inconsistent state ");
                    return null;
                }
            }
            this = fa0Var;
        }
    }

    /* JADX INFO: renamed from: l */
    public final C0464im m3016l() {
        f3850n.getClass();
        Object objectVolatile = AbstractC0310ef.f3478a.getObjectVolatile(this, f3851o);
        if (objectVolatile instanceof C0464im) {
            return (C0464im) objectVolatile;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m3017m() {
        f3850n.getClass();
        return AbstractC0310ef.f3478a.getObjectVolatile(this, f3851o) != null;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m3018n(Throwable th) {
        fa0 fa0Var;
        Throwable th2;
        Unsafe unsafe;
        while (true) {
            f3850n.getClass();
            Unsafe unsafe2 = AbstractC0310ef.f3478a;
            long j = f3851o;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            ji3 ji3Var = gf2.f4464b;
            if (mb1.m5298b(objectVolatile, ji3Var)) {
                while (true) {
                    Unsafe unsafe3 = AbstractC0310ef.f3478a;
                    fa0 fa0Var2 = this;
                    th2 = th;
                    fa0Var = fa0Var2;
                    if (unsafe3.compareAndSwapObject(fa0Var2, f3851o, ji3Var, th2)) {
                        return true;
                    }
                    if (unsafe3.getObjectVolatile(fa0Var, j) != ji3Var) {
                        break;
                    }
                    this = fa0Var;
                    th = th2;
                }
            } else {
                fa0Var = this;
                th2 = th;
                if (objectVolatile instanceof Throwable) {
                    return true;
                }
                do {
                    unsafe = AbstractC0310ef.f3478a;
                    if (unsafe.compareAndSwapObject(fa0Var, f3851o, objectVolatile, (Object) null)) {
                        return false;
                    }
                } while (unsafe.getObjectVolatile(fa0Var, j) == objectVolatile);
            }
            this = fa0Var;
            th = th2;
        }
    }

    /* JADX INFO: renamed from: o */
    public final Throwable m3019o(C0464im c0464im) {
        Unsafe unsafe;
        fa0 fa0Var;
        C0464im c0464im2;
        while (true) {
            f3850n.getClass();
            Unsafe unsafe2 = AbstractC0310ef.f3478a;
            long j = f3851o;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            ji3 ji3Var = gf2.f4464b;
            if (objectVolatile != ji3Var) {
                fa0 fa0Var2 = this;
                if (!(objectVolatile instanceof Throwable)) {
                    p41.m6405d(objectVolatile, "Inconsistent state ");
                    return null;
                }
                do {
                    unsafe = AbstractC0310ef.f3478a;
                    if (unsafe.compareAndSwapObject(fa0Var2, f3851o, objectVolatile, (Object) null)) {
                        return (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(fa0Var2, j) == objectVolatile);
                pt1.m6581o("Failed requirement.");
                return null;
            }
            while (true) {
                Unsafe unsafe3 = AbstractC0310ef.f3478a;
                fa0Var = this;
                c0464im2 = c0464im;
                if (unsafe3.compareAndSwapObject(fa0Var, f3851o, ji3Var, c0464im2)) {
                    return null;
                }
                if (unsafe3.getObjectVolatile(fa0Var, j) != ji3Var) {
                    break;
                }
                this = fa0Var;
                c0464im = c0464im2;
            }
            this = fa0Var;
            c0464im = c0464im2;
        }
    }

    @Override // p000.InterfaceC0659nx
    public final void resumeWith(Object obj) throws ea0 {
        Throwable thM3010a = f92.m3010a(obj);
        Object c0924ut = thM3010a == null ? obj : new C0924ut(thM3010a, false);
        AbstractC0704ox abstractC0704ox = this.f3853e;
        InterfaceC1113zx context = abstractC0704ox.getContext();
        AbstractC0256cy abstractC0256cy = this.f3852d;
        if (gf2.m3368z(abstractC0256cy, context)) {
            this.f3854f = c0924ut;
            this.f4887c = 0;
            gf2.m3367y(abstractC0256cy, abstractC0704ox.getContext(), this);
            return;
        }
        zg0 zg0VarM5135a = lq2.m5135a();
        if (zg0VarM5135a.f15486c >= 4294967296L) {
            this.f3854f = c0924ut;
            this.f4887c = 0;
            C0416ha c0416ha = zg0VarM5135a.f15488e;
            if (c0416ha == null) {
                c0416ha = new C0416ha();
                zg0VarM5135a.f15488e = c0416ha;
            }
            c0416ha.addLast(this);
            return;
        }
        zg0VarM5135a.m9185A(true);
        try {
            InterfaceC1113zx context2 = abstractC0704ox.getContext();
            Object objM7899x = v41.m7899x(context2, this.f3855m);
            try {
                abstractC0704ox.resumeWith(obj);
                v41.m7896s(context2, objM7899x);
                while (zg0VarM5135a.m9186C()) {
                }
            } catch (Throwable th) {
                v41.m7896s(context2, objM7899x);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m3668h(th2);
            } finally {
                zg0VarM5135a.m9187z(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f3852d + ", " + f40.m2956x(this.f3853e) + ']';
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: d */
    public final InterfaceC0659nx mo3012d() {
        return this;
    }
}
