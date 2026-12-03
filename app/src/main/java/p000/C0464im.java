package p000;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: im */
/* JADX INFO: loaded from: classes.dex */
public class C0464im extends ha0 implements InterfaceC0391gm, InterfaceC0512jy, b13 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5658f = AtomicIntegerFieldUpdater.newUpdater(C0464im.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5659m = AtomicReferenceFieldUpdater.newUpdater(C0464im.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5660n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ long f5661o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ long f5662p;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0659nx f5663d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1113zx f5664e;

    static {
        Unsafe unsafe = AbstractC0310ef.f3478a;
        f5662p = unsafe.objectFieldOffset(C0464im.class.getDeclaredField("_state$volatile"));
        f5660n = AtomicReferenceFieldUpdater.newUpdater(C0464im.class, Object.class, "_parentHandle$volatile");
        f5661o = unsafe.objectFieldOffset(C0464im.class.getDeclaredField("_parentHandle$volatile"));
    }

    public C0464im(int i, InterfaceC0659nx interfaceC0659nx) {
        super(i);
        this.f5663d = interfaceC0659nx;
        this.f5664e = interfaceC0659nx.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0898u3.f12624a;
    }

    /* JADX INFO: renamed from: E */
    public static Object m4155E(zr1 zr1Var, Object obj, int i, lu0 lu0Var) {
        if (obj instanceof C0924ut) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (lu0Var != null || (zr1Var instanceof InterfaceC0317em)) {
            return new C0849st(obj, zr1Var instanceof InterfaceC0317em ? (InterfaceC0317em) zr1Var : null, lu0Var, (Throwable) null, 16);
        }
        return obj;
    }

    /* JADX INFO: renamed from: x */
    public static void m4156x(zr1 zr1Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + zr1Var + ", already has " + obj).toString());
    }

    /* JADX INFO: renamed from: A */
    public final boolean m4157A() {
        f5659m.getClass();
        Unsafe unsafe = AbstractC0310ef.f3478a;
        long j = f5662p;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if ((objectVolatile instanceof C0849st) && ((C0849st) objectVolatile).f12108d != null) {
            m4166n();
            return false;
        }
        f5658f.set(this, 536870911);
        unsafe.putObjectVolatile(this, j, C0898u3.f12624a);
        return true;
    }

    /* JADX INFO: renamed from: B */
    public final void m4158B(Object obj, lu0 lu0Var) throws ea0 {
        m4159C(obj, this.f4887c, lu0Var);
    }

    /* JADX INFO: renamed from: C */
    public final void m4159C(Object obj, int i, lu0 lu0Var) throws ea0 {
        C0464im c0464im;
        while (true) {
            f5659m.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f5662p;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof zr1)) {
                C0464im c0464im2 = this;
                if (objectVolatile instanceof C0574lm) {
                    C0574lm c0574lm = (C0574lm) objectVolatile;
                    if (C0574lm.f7340c.compareAndSet(c0574lm, 0, 1)) {
                        if (lu0Var != null) {
                            c0464im2.m4163k(lu0Var, c0574lm.f12982a, obj);
                            return;
                        }
                        return;
                    }
                }
                p41.m6405d(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object objM4155E = m4155E((zr1) objectVolatile, obj, i, lu0Var);
            while (true) {
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                c0464im = this;
                if (unsafe2.compareAndSwapObject(c0464im, f5662p, objectVolatile, objM4155E)) {
                    if (!c0464im.m4174w()) {
                        c0464im.m4166n();
                    }
                    c0464im.m4167o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(c0464im, j) != objectVolatile) {
                    break;
                } else {
                    this = c0464im;
                }
            }
            this = c0464im;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m4160D(AbstractC0256cy abstractC0256cy) {
        InterfaceC0659nx interfaceC0659nx = this.f5663d;
        fa0 fa0Var = interfaceC0659nx instanceof fa0 ? (fa0) interfaceC0659nx : null;
        m4159C(fu2.f4218a, (fa0Var != null ? fa0Var.f3852d : null) == abstractC0256cy ? 4 : this.f4887c, null);
    }

    /* JADX INFO: renamed from: F */
    public final ji3 m4161F(Object obj, lu0 lu0Var) {
        C0464im c0464im;
        ji3 ji3Var = yx0.f15143a;
        while (true) {
            f5659m.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f5662p;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof zr1)) {
                return null;
            }
            Object objM4155E = m4155E((zr1) objectVolatile, obj, this.f4887c, lu0Var);
            while (true) {
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                c0464im = this;
                if (unsafe2.compareAndSwapObject(c0464im, f5662p, objectVolatile, objM4155E)) {
                    if (!c0464im.m4174w()) {
                        c0464im.m4166n();
                    }
                    return ji3Var;
                }
                if (unsafe2.getObjectVolatile(c0464im, j) != objectVolatile) {
                    break;
                }
                this = c0464im;
            }
            this = c0464im;
        }
    }

    @Override // p000.b13
    /* JADX INFO: renamed from: a */
    public final void mo845a(ee2 ee2Var, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f5658f;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                C0933v1.m7860g("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        m4173v(ee2Var);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: b */
    public final void mo3665b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        C0464im c0464im;
        while (true) {
            f5659m.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f5662p;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof zr1) {
                C0933v1.m7860g("Not completed");
                return;
            }
            if (objectVolatile instanceof C0924ut) {
                return;
            }
            if (objectVolatile instanceof C0849st) {
                C0849st c0849st = (C0849st) objectVolatile;
                if (c0849st.f12109e != null) {
                    C0933v1.m7860g("Must be called at most once");
                    return;
                }
                C0849st c0849stM7353a = C0849st.m7353a(c0849st, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = AbstractC0310ef.f3478a;
                    C0464im c0464im2 = this;
                    if (unsafe2.compareAndSwapObject(c0464im2, f5662p, objectVolatile, c0849stM7353a)) {
                        InterfaceC0317em interfaceC0317em = c0849st.f12106b;
                        if (interfaceC0317em != null) {
                            c0464im2.m4162j(interfaceC0317em, cancellationException);
                        }
                        lu0 lu0Var = c0849st.f12107c;
                        if (lu0Var != null) {
                            c0464im2.m4163k(lu0Var, cancellationException, c0849st.f12105a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(c0464im2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        c0464im = c0464im2;
                        break;
                    }
                    this = c0464im2;
                }
            } else {
                C0464im c0464im3 = this;
                CancellationException cancellationException3 = cancellationException;
                C0849st c0849st2 = new C0849st(objectVolatile, (InterfaceC0317em) null, (lu0) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    C0849st c0849st3 = c0849st2;
                    Unsafe unsafe3 = AbstractC0310ef.f3478a;
                    c0464im = c0464im3;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(c0464im, f5662p, objectVolatile, c0849st3);
                    c0849st2 = c0849st3;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(c0464im, j) != objectVolatile) {
                        break;
                    } else {
                        c0464im3 = c0464im;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = c0464im;
        }
    }

    @Override // p000.InterfaceC0391gm
    /* JADX INFO: renamed from: c */
    public final ji3 mo3423c(Object obj, lu0 lu0Var) {
        return m4161F(obj, lu0Var);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: d */
    public final InterfaceC0659nx mo3012d() {
        return this.f5663d;
    }

    @Override // p000.InterfaceC0391gm
    /* JADX INFO: renamed from: e */
    public final void mo3424e(Object obj) throws ea0 {
        m4167o(this.f4887c);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: f */
    public final Throwable mo3666f(Object obj) {
        Throwable thMo3666f = super.mo3666f(obj);
        if (thMo3666f != null) {
            return thMo3666f;
        }
        return null;
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: g */
    public final Object mo3667g(Object obj) {
        return obj instanceof C0849st ? ((C0849st) obj).f12105a : obj;
    }

    @Override // p000.InterfaceC0512jy
    public final InterfaceC0512jy getCallerFrame() {
        InterfaceC0659nx interfaceC0659nx = this.f5663d;
        if (interfaceC0659nx instanceof InterfaceC0512jy) {
            return (InterfaceC0512jy) interfaceC0659nx;
        }
        return null;
    }

    @Override // p000.InterfaceC0659nx
    public final InterfaceC1113zx getContext() {
        return this.f5664e;
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: i */
    public final Object mo3013i() {
        return m4170s();
    }

    /* JADX INFO: renamed from: j */
    public final void m4162j(InterfaceC0317em interfaceC0317em, Throwable th) {
        try {
            interfaceC0317em.mo2281a(th);
        } catch (Throwable th2) {
            dy0.m2463n(this.f5664e, new C0961vt(0, "Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4163k(lu0 lu0Var, Throwable th, Object obj) {
        InterfaceC1113zx interfaceC1113zx = this.f5664e;
        try {
            lu0Var.mo2179a(th, obj, interfaceC1113zx);
        } catch (Throwable th2) {
            dy0.m2463n(interfaceC1113zx, new C0961vt(0, "Exception in resume onCancellation handler for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4164l(ee2 ee2Var, Throwable th) {
        InterfaceC1113zx interfaceC1113zx = this.f5664e;
        int i = f5658f.get(this) & 536870911;
        if (i == 536870911) {
            C0933v1.m7860g("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            ee2Var.mo2691m(i, interfaceC1113zx);
        } catch (Throwable th2) {
            dy0.m2463n(interfaceC1113zx, new C0961vt(0, "Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m4165m(Throwable th) throws ea0 {
        Throwable cancellationException;
        C0464im c0464im;
        while (true) {
            f5659m.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f5662p;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof zr1)) {
                return false;
            }
            boolean z = (objectVolatile instanceof InterfaceC0317em) || (objectVolatile instanceof ee2);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            C0574lm c0574lm = new C0574lm(cancellationException, z);
            while (true) {
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                c0464im = this;
                if (unsafe2.compareAndSwapObject(c0464im, f5662p, objectVolatile, c0574lm)) {
                    zr1 zr1Var = (zr1) objectVolatile;
                    if (zr1Var instanceof InterfaceC0317em) {
                        c0464im.m4162j((InterfaceC0317em) objectVolatile, th);
                    } else if (zr1Var instanceof ee2) {
                        c0464im.m4164l((ee2) objectVolatile, th);
                    }
                    if (!c0464im.m4174w()) {
                        c0464im.m4166n();
                    }
                    c0464im.m4167o(c0464im.f4887c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(c0464im, j) != objectVolatile) {
                    break;
                }
                this = c0464im;
            }
            this = c0464im;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m4166n() {
        ta0 ta0VarM4168q = m4168q();
        if (ta0VarM4168q == null) {
            return;
        }
        ta0VarM4168q.mo1391c();
        f5660n.getClass();
        AbstractC0310ef.f3478a.putObjectVolatile(this, f5661o, wr1.f14028a);
    }

    /* JADX INFO: renamed from: o */
    public final void m4167o(int i) throws ea0 {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f5658f;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    C0933v1.m7860g("Already resumed");
                    return;
                }
                boolean z = i == 4;
                InterfaceC0659nx interfaceC0659nx = this.f5663d;
                if (!z && (interfaceC0659nx instanceof fa0)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.f4887c;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        fa0 fa0Var = (fa0) interfaceC0659nx;
                        AbstractC0256cy abstractC0256cy = fa0Var.f3852d;
                        InterfaceC1113zx context = fa0Var.f3853e.getContext();
                        if (gf2.m3368z(abstractC0256cy, context)) {
                            gf2.m3367y(abstractC0256cy, context, this);
                            return;
                        }
                        zg0 zg0VarM5135a = lq2.m5135a();
                        if (zg0VarM5135a.f15486c >= 4294967296L) {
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
                            do0.m2291B(this, interfaceC0659nx, true);
                            do {
                            } while (zg0VarM5135a.m9186C());
                        } catch (Throwable th) {
                            try {
                                m3668h(th);
                            } finally {
                                zg0VarM5135a.m9187z(true);
                            }
                        }
                        return;
                    }
                }
                do0.m2291B(this, interfaceC0659nx, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    /* JADX INFO: renamed from: p */
    public Throwable mo3646p(q91 q91Var) {
        return q91Var.getCancellationException();
    }

    /* JADX INFO: renamed from: q */
    public final ta0 m4168q() {
        f5660n.getClass();
        return (ta0) AbstractC0310ef.f3478a.getObjectVolatile(this, f5661o);
    }

    /* JADX INFO: renamed from: r */
    public final Object m4169r() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        c91 c91Var;
        boolean zM4174w = m4174w();
        do {
            atomicIntegerFieldUpdater = f5658f;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    C0933v1.m7860g("Already suspended");
                    return null;
                }
                if (zM4174w) {
                    m4175z();
                }
                Object objM4170s = m4170s();
                if (objM4170s instanceof C0924ut) {
                    throw ((C0924ut) objM4170s).f12982a;
                }
                int i3 = this.f4887c;
                if ((i3 != 1 && i3 != 2) || (c91Var = (c91) this.f5664e.get(w11.f13681e)) == null || c91Var.isActive()) {
                    return mo3667g(objM4170s);
                }
                CancellationException cancellationException = c91Var.getCancellationException();
                mo3665b(cancellationException);
                throw cancellationException;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (m4168q() == null) {
            m4172u();
        }
        if (zM4174w) {
            m4175z();
        }
        return EnumC0475iy.f5865a;
    }

    @Override // p000.InterfaceC0659nx
    public final void resumeWith(Object obj) throws ea0 {
        Throwable thM3010a = f92.m3010a(obj);
        if (thM3010a != null) {
            obj = new C0924ut(thM3010a, false);
        }
        m4159C(obj, this.f4887c, null);
    }

    /* JADX INFO: renamed from: s */
    public final Object m4170s() {
        f5659m.getClass();
        return AbstractC0310ef.f3478a.getObjectVolatile(this, f5662p);
    }

    /* JADX INFO: renamed from: t */
    public final void m4171t() {
        ta0 ta0VarM4172u = m4172u();
        if (ta0VarM4172u == null || (m4170s() instanceof zr1)) {
            return;
        }
        ta0VarM4172u.mo1391c();
        f5660n.getClass();
        AbstractC0310ef.f3478a.putObjectVolatile(this, f5661o, wr1.f14028a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(mo3647y());
        sb.append('(');
        sb.append(f40.m2956x(this.f5663d));
        sb.append("){");
        Object objM4170s = m4170s();
        if (objM4170s instanceof zr1) {
            str = "Active";
        } else {
            str = objM4170s instanceof C0574lm ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(f40.m2937l(this));
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final ta0 m4172u() {
        c91 c91Var = (c91) this.f5664e.get(w11.f13681e);
        if (c91Var == null) {
            return null;
        }
        ta0 ta0VarM757x = ay0.m757x(c91Var, true, new C0882to(this));
        while (true) {
            f5660n.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f5661o;
            C0464im c0464im = this;
            if (unsafe.compareAndSwapObject(c0464im, j, (Object) null, ta0VarM757x) || unsafe.getObjectVolatile(c0464im, j) != null) {
                break;
            }
            this = c0464im;
        }
        return ta0VarM757x;
    }

    /* JADX INFO: renamed from: v */
    public final void m4173v(zr1 zr1Var) {
        C0464im c0464im;
        Unsafe unsafe;
        C0464im c0464im2;
        while (true) {
            f5659m.getClass();
            Unsafe unsafe2 = AbstractC0310ef.f3478a;
            long j = f5662p;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof C0898u3) {
                while (true) {
                    Unsafe unsafe3 = AbstractC0310ef.f3478a;
                    c0464im = this;
                    if (unsafe3.compareAndSwapObject(c0464im, f5662p, objectVolatile, zr1Var)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(c0464im, j) != objectVolatile) {
                        break;
                    } else {
                        this = c0464im;
                    }
                }
            } else {
                c0464im = this;
                if ((objectVolatile instanceof InterfaceC0317em) || (objectVolatile instanceof ee2)) {
                    m4156x(zr1Var, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof C0924ut) {
                    C0924ut c0924ut = (C0924ut) objectVolatile;
                    if (!C0924ut.f12981b.compareAndSet(c0924ut, 0, 1)) {
                        m4156x(zr1Var, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof C0574lm) {
                        Throwable th = c0924ut.f12982a;
                        if (zr1Var instanceof InterfaceC0317em) {
                            c0464im.m4162j((InterfaceC0317em) zr1Var, th);
                            return;
                        } else {
                            c0464im.m4164l((ee2) zr1Var, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof C0849st) {
                    C0849st c0849st = (C0849st) objectVolatile;
                    if (c0849st.f12106b != null) {
                        m4156x(zr1Var, objectVolatile);
                        throw null;
                    }
                    if (zr1Var instanceof ee2) {
                        return;
                    }
                    InterfaceC0317em interfaceC0317em = (InterfaceC0317em) zr1Var;
                    Throwable th2 = c0849st.f12109e;
                    if (th2 != null) {
                        c0464im.m4162j(interfaceC0317em, th2);
                        return;
                    }
                    C0849st c0849stM7353a = C0849st.m7353a(c0849st, interfaceC0317em, null, 29);
                    do {
                        unsafe = AbstractC0310ef.f3478a;
                        c0464im2 = c0464im;
                        if (unsafe.compareAndSwapObject(c0464im, f5662p, objectVolatile, c0849stM7353a)) {
                            return;
                        } else {
                            c0464im = c0464im2;
                        }
                    } while (unsafe.getObjectVolatile(c0464im2, j) == objectVolatile);
                } else {
                    C0464im c0464im3 = c0464im;
                    if (zr1Var instanceof ee2) {
                        return;
                    }
                    C0849st c0849st2 = new C0849st(objectVolatile, (InterfaceC0317em) zr1Var, (lu0) null, (Throwable) null, 28);
                    while (true) {
                        C0849st c0849st3 = c0849st2;
                        Unsafe unsafe4 = AbstractC0310ef.f3478a;
                        c0464im = c0464im3;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(c0464im, f5662p, objectVolatile, c0849st3);
                        c0849st2 = c0849st3;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(c0464im, j) != objectVolatile) {
                            break;
                        } else {
                            c0464im3 = c0464im;
                        }
                    }
                }
            }
            this = c0464im;
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m4174w() {
        return this.f4887c == 2 && ((fa0) this.f5663d).m3017m();
    }

    /* JADX INFO: renamed from: y */
    public String mo3647y() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: z */
    public final void m4175z() throws ea0 {
        Throwable thM3019o;
        InterfaceC0659nx interfaceC0659nx = this.f5663d;
        fa0 fa0Var = interfaceC0659nx instanceof fa0 ? (fa0) interfaceC0659nx : null;
        if (fa0Var == null || (thM3019o = fa0Var.m3019o(this)) == null) {
            return;
        }
        m4166n();
        m4165m(thM3019o);
    }
}
