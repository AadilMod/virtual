package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public class q91 implements c91, InterfaceC0993wo {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f10813a = AtomicReferenceFieldUpdater.newUpdater(q91.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f10814b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ long f10815c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ long f10816d;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = AbstractC0310ef.f3478a;
        f10816d = unsafe.objectFieldOffset(q91.class.getDeclaredField("_state$volatile"));
        f10814b = AtomicReferenceFieldUpdater.newUpdater(q91.class, Object.class, "_parentHandle$volatile");
        f10815c = unsafe.objectFieldOffset(q91.class.getDeclaredField("_parentHandle$volatile"));
    }

    public q91(boolean z) {
        this._state$volatile = z ? dy0.f3239h : dy0.f3238g;
    }

    /* JADX INFO: renamed from: F */
    public static C0956vo m6684F(hf1 hf1Var) {
        while (hf1Var.mo3699m()) {
            hf1Var = hf1Var.m3698l();
        }
        while (true) {
            hf1Var = hf1Var.m3697k();
            if (!hf1Var.mo3699m()) {
                if (hf1Var instanceof C0956vo) {
                    return (C0956vo) hf1Var;
                }
                if (hf1Var instanceof ur1) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public static String m6685O(Object obj) {
        if (!(obj instanceof j91)) {
            if (obj instanceof y41) {
                return ((y41) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof C0924ut ? "Cancelled" : "Completed";
        }
        j91 j91Var = (j91) obj;
        if (j91Var.m4414e()) {
            return "Cancelling";
        }
        return j91.f6077b.get(j91Var) == 1 ? "Completing" : "Active";
    }

    /* JADX INFO: renamed from: P */
    public static CancellationException m6686P(q91 q91Var, Throwable th) {
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new d91(q91Var.mo6707l(), th, q91Var) : cancellationException;
    }

    /* JADX INFO: renamed from: A */
    public final ta0 m6687A(boolean z, g91 g91Var) {
        q91 q91Var;
        g91 g91Var2;
        boolean zM3691d;
        g91Var.f4407m = this;
        loop0: while (true) {
            Object objM6716w = this.m6716w();
            if (!(objM6716w instanceof bf0)) {
                q91Var = this;
                g91Var2 = g91Var;
                boolean z2 = objM6716w instanceof y41;
                wr1 wr1Var = wr1.f14028a;
                if (z2) {
                    y41 y41Var = (y41) objM6716w;
                    ur1 ur1VarMo1031b = y41Var.mo1031b();
                    if (ur1VarMo1031b == null) {
                        q91Var.m6695K((g91) objM6716w);
                    } else {
                        if (g91Var2.mo2239q()) {
                            j91 j91Var = y41Var instanceof j91 ? (j91) y41Var : null;
                            Throwable thM4413d = j91Var != null ? j91Var.m4413d() : null;
                            if (thM4413d == null) {
                                zM3691d = ur1VarMo1031b.m3691d(g91Var2, 5);
                            } else if (z) {
                                g91Var2.mo2240r(thM4413d);
                                return wr1Var;
                            }
                        } else {
                            zM3691d = ur1VarMo1031b.m3691d(g91Var2, 1);
                        }
                        if (zM3691d) {
                            break;
                        }
                    }
                    this = q91Var;
                    g91Var = g91Var2;
                } else if (z) {
                    Object objM6716w2 = q91Var.m6716w();
                    C0924ut c0924ut = objM6716w2 instanceof C0924ut ? (C0924ut) objM6716w2 : null;
                    g91Var2.mo2240r(c0924ut != null ? c0924ut.f12982a : null);
                }
                return wr1Var;
            }
            bf0 bf0Var = (bf0) objM6716w;
            if (bf0Var.f1261a) {
                while (true) {
                    f10813a.getClass();
                    Unsafe unsafe = AbstractC0310ef.f3478a;
                    long j = f10816d;
                    q91Var = this;
                    g91Var2 = g91Var;
                    if (unsafe.compareAndSwapObject(q91Var, j, objM6716w, g91Var2)) {
                        break loop0;
                    }
                    if (unsafe.getObjectVolatile(q91Var, j) != objM6716w) {
                        break;
                    }
                    this = q91Var;
                    g91Var = g91Var2;
                }
            } else {
                q91Var = this;
                g91Var2 = g91Var;
                q91Var.m6694J(bf0Var);
            }
            this = q91Var;
            g91Var = g91Var2;
        }
        return g91Var2;
    }

    /* JADX INFO: renamed from: B */
    public boolean mo6688B() {
        return this instanceof C0726pi;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m6689C(Object obj) {
        Object objM6701S;
        do {
            objM6701S = m6701S(m6716w(), obj);
            if (objM6701S == dy0.f3233b) {
                return false;
            }
            if (objM6701S == dy0.f3234c) {
                return true;
            }
        } while (objM6701S == dy0.f3235d);
        mo3302f(objM6701S);
        return true;
    }

    /* JADX INFO: renamed from: D */
    public final Object m6690D(Object obj) {
        Object objM6701S;
        do {
            objM6701S = m6701S(m6716w(), obj);
            if (objM6701S == dy0.f3233b) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0924ut c0924ut = obj instanceof C0924ut ? (C0924ut) obj : null;
                throw new IllegalStateException(str, c0924ut != null ? c0924ut.f12982a : null);
            }
        } while (objM6701S == dy0.f3235d);
        return objM6701S;
    }

    /* JADX INFO: renamed from: E */
    public String mo611E() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: G */
    public final void m6691G(ur1 ur1Var, Throwable th) {
        ur1Var.m3691d(new md1(4), 4);
        Object objM3696j = ur1Var.m3696j();
        objM3696j.getClass();
        C0961vt c0961vt = null;
        for (hf1 hf1VarM3697k = (hf1) objM3696j; !hf1VarM3697k.equals(ur1Var); hf1VarM3697k = hf1VarM3697k.m3697k()) {
            if ((hf1VarM3697k instanceof g91) && ((g91) hf1VarM3697k).mo2239q()) {
                try {
                    ((g91) hf1VarM3697k).mo2240r(th);
                } catch (Throwable th2) {
                    if (c0961vt != null) {
                        r43.m6894b(c0961vt, th2);
                    } else {
                        c0961vt = new C0961vt(0, "Exception in completion handler " + hf1VarM3697k + " for " + this, th2);
                    }
                }
            }
        }
        if (c0961vt != null) {
            mo6717y(c0961vt);
        }
        m6706k(th);
    }

    /* JADX INFO: renamed from: J */
    public final void m6694J(bf0 bf0Var) {
        ur1 ur1Var = new ur1();
        Object x41Var = bf0Var.f1261a ? ur1Var : new x41(ur1Var);
        while (true) {
            f10813a.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f10816d;
            q91 q91Var = this;
            bf0 bf0Var2 = bf0Var;
            if (unsafe.compareAndSwapObject(q91Var, j, bf0Var2, x41Var) || unsafe.getObjectVolatile(q91Var, j) != bf0Var2) {
                return;
            }
            this = q91Var;
            bf0Var = bf0Var2;
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m6695K(g91 g91Var) {
        g91Var.m3693f(new ur1());
        hf1 hf1VarM3697k = g91Var.m3697k();
        while (true) {
            f10813a.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f10816d;
            q91 q91Var = this;
            g91 g91Var2 = g91Var;
            if (unsafe.compareAndSwapObject(q91Var, j, g91Var2, hf1VarM3697k) || unsafe.getObjectVolatile(q91Var, j) != g91Var2) {
                return;
            }
            this = q91Var;
            g91Var = g91Var2;
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m6696L(g91 g91Var) {
        q91 q91Var;
        while (true) {
            Object objM6716w = this.m6716w();
            if (!(objM6716w instanceof g91)) {
                if (!(objM6716w instanceof y41) || ((y41) objM6716w).mo1031b() == null) {
                    return;
                }
                g91Var.m3700n();
                return;
            }
            if (objM6716w != g91Var) {
                return;
            }
            bf0 bf0Var = dy0.f3239h;
            while (true) {
                f10813a.getClass();
                Unsafe unsafe = AbstractC0310ef.f3478a;
                long j = f10816d;
                q91Var = this;
                if (unsafe.compareAndSwapObject(q91Var, j, objM6716w, bf0Var)) {
                    return;
                }
                if (unsafe.getObjectVolatile(q91Var, j) != objM6716w) {
                    break;
                } else {
                    this = q91Var;
                }
            }
            this = q91Var;
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m6697M(InterfaceC0919uo interfaceC0919uo) {
        f10814b.getClass();
        AbstractC0310ef.f3478a.putObjectVolatile(this, f10815c, interfaceC0919uo);
    }

    /* JADX INFO: renamed from: N */
    public final int m6698N(Object obj) {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z = obj instanceof bf0;
        long j = f10816d;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10813a;
        if (z) {
            if (((bf0) obj).f1261a) {
                return 0;
            }
            bf0 bf0Var = dy0.f3239h;
            do {
                atomicReferenceFieldUpdater.getClass();
                unsafe2 = AbstractC0310ef.f3478a;
                if (unsafe2.compareAndSwapObject(this, f10816d, obj, bf0Var)) {
                    return 1;
                }
            } while (unsafe2.getObjectVolatile(this, j) == obj);
            return -1;
        }
        if (!(obj instanceof x41)) {
            return 0;
        }
        ur1 ur1Var = ((x41) obj).f14234a;
        do {
            atomicReferenceFieldUpdater.getClass();
            unsafe = AbstractC0310ef.f3478a;
            if (unsafe.compareAndSwapObject(this, f10816d, obj, ur1Var)) {
                return 1;
            }
        } while (unsafe.getObjectVolatile(this, j) == obj);
        return -1;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m6699Q(y41 y41Var, Object obj) {
        Object z41Var = obj instanceof y41 ? new z41((y41) obj) : obj;
        while (true) {
            f10813a.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f10816d;
            q91 q91Var = this;
            y41 y41Var2 = y41Var;
            if (unsafe.compareAndSwapObject(q91Var, j, y41Var2, z41Var)) {
                q91Var.mo6692H(obj);
                q91Var.m6709n(y41Var2, obj);
                return true;
            }
            if (unsafe.getObjectVolatile(q91Var, j) != y41Var2) {
                return false;
            }
            this = q91Var;
            y41Var = y41Var2;
        }
    }

    /* JADX INFO: renamed from: R */
    public final boolean m6700R(y41 y41Var, Throwable th) {
        ur1 ur1VarM6714u = m6714u(y41Var);
        if (ur1VarM6714u == null) {
            return false;
        }
        j91 j91Var = new j91(ur1VarM6714u, th);
        while (true) {
            f10813a.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f10816d;
            q91 q91Var = this;
            y41 y41Var2 = y41Var;
            if (unsafe.compareAndSwapObject(q91Var, j, y41Var2, j91Var)) {
                q91Var.m6691G(ur1VarM6714u, th);
                return true;
            }
            if (unsafe.getObjectVolatile(q91Var, j) != y41Var2) {
                return false;
            }
            this = q91Var;
            y41Var = y41Var2;
        }
    }

    /* JADX INFO: renamed from: S */
    public final Object m6701S(Object obj, Object obj2) {
        if (!(obj instanceof y41)) {
            return dy0.f3233b;
        }
        if (((obj instanceof bf0) || (obj instanceof g91)) && !(obj instanceof C0956vo) && !(obj2 instanceof C0924ut)) {
            return m6699Q((y41) obj, obj2) ? obj2 : dy0.f3235d;
        }
        y41 y41Var = (y41) obj;
        ur1 ur1VarM6714u = m6714u(y41Var);
        if (ur1VarM6714u == null) {
            return dy0.f3235d;
        }
        j91 j91Var = y41Var instanceof j91 ? (j91) y41Var : null;
        if (j91Var == null) {
            j91Var = new j91(ur1VarM6714u, null);
        }
        synchronized (j91Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = j91.f6077b;
            if (atomicIntegerFieldUpdater.get(j91Var) == 1) {
                return dy0.f3233b;
            }
            atomicIntegerFieldUpdater.set(j91Var, 1);
            if (j91Var != y41Var) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10813a;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, y41Var, j91Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != y41Var) {
                        return dy0.f3235d;
                    }
                }
            }
            boolean zM4414e = j91Var.m4414e();
            C0924ut c0924ut = obj2 instanceof C0924ut ? (C0924ut) obj2 : null;
            if (c0924ut != null) {
                j91Var.m4411a(c0924ut.f12982a);
            }
            Throwable thM4413d = zM4414e ? null : j91Var.m4413d();
            if (thM4413d != null) {
                m6691G(ur1VarM6714u, thM4413d);
            }
            C0956vo c0956voM6684F = m6684F(ur1VarM6714u);
            if (c0956voM6684F != null && m6702T(j91Var, c0956voM6684F, obj2)) {
                return dy0.f3234c;
            }
            ur1VarM6714u.m3691d(new md1(2), 2);
            C0956vo c0956voM6684F2 = m6684F(ur1VarM6714u);
            return (c0956voM6684F2 == null || !m6702T(j91Var, c0956voM6684F2, obj2)) ? m6711p(j91Var, obj2) : dy0.f3234c;
        }
    }

    /* JADX INFO: renamed from: T */
    public final boolean m6702T(j91 j91Var, C0956vo c0956vo, Object obj) {
        while (ay0.m757x(c0956vo.f13479n, false, new i91(this, j91Var, c0956vo, obj)) == wr1.f14028a) {
            c0956vo = m6684F(c0956vo);
            if (c0956vo == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.c91
    public final InterfaceC0919uo attachChild(InterfaceC0993wo interfaceC0993wo) {
        q91 q91Var;
        C0956vo c0956vo = new C0956vo(interfaceC0993wo);
        c0956vo.f4407m = this;
        loop0: while (true) {
            Object objM6716w = this.m6716w();
            if (objM6716w instanceof bf0) {
                bf0 bf0Var = (bf0) objM6716w;
                if (bf0Var.f1261a) {
                    while (true) {
                        f10813a.getClass();
                        Unsafe unsafe = AbstractC0310ef.f3478a;
                        long j = f10816d;
                        q91Var = this;
                        if (unsafe.compareAndSwapObject(q91Var, j, objM6716w, c0956vo)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(q91Var, j) != objM6716w) {
                            break;
                        }
                        this = q91Var;
                    }
                } else {
                    q91Var = this;
                    q91Var.m6694J(bf0Var);
                }
                this = q91Var;
            } else {
                q91Var = this;
                boolean z = objM6716w instanceof y41;
                wr1 wr1Var = wr1.f14028a;
                Throwable thM4413d = null;
                if (!z) {
                    Object objM6716w2 = q91Var.m6716w();
                    C0924ut c0924ut = objM6716w2 instanceof C0924ut ? (C0924ut) objM6716w2 : null;
                    c0956vo.mo2240r(c0924ut != null ? c0924ut.f12982a : null);
                    return wr1Var;
                }
                ur1 ur1VarMo1031b = ((y41) objM6716w).mo1031b();
                if (ur1VarMo1031b != null) {
                    if (ur1VarMo1031b.m3691d(c0956vo, 7)) {
                        break;
                    }
                    boolean zM3691d = ur1VarMo1031b.m3691d(c0956vo, 3);
                    Object objM6716w3 = q91Var.m6716w();
                    if (objM6716w3 instanceof j91) {
                        thM4413d = ((j91) objM6716w3).m4413d();
                    } else {
                        C0924ut c0924ut2 = objM6716w3 instanceof C0924ut ? (C0924ut) objM6716w3 : null;
                        if (c0924ut2 != null) {
                            thM4413d = c0924ut2.f12982a;
                        }
                    }
                    c0956vo.mo2240r(thM4413d);
                    if (zM3691d) {
                        break;
                    }
                    return wr1Var;
                }
                q91Var.m6695K((g91) objM6716w);
                this = q91Var;
            }
        }
        return c0956vo;
    }

    public Object await(InterfaceC0659nx interfaceC0659nx) {
        return m6703h(interfaceC0659nx);
    }

    @Override // p000.c91
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new d91(mo6707l(), null, this);
        }
        mo6705j(cancellationException);
    }

    @Override // p000.InterfaceC1113zx
    public final Object fold(Object obj, ju0 ju0Var) {
        return ju0Var.invoke(obj, this);
    }

    /* JADX INFO: renamed from: g */
    public void mo739g(Object obj) {
        mo3302f(obj);
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1039xx get(InterfaceC1076yx interfaceC1076yx) {
        return ay0.m755m(this, interfaceC1076yx);
    }

    @Override // p000.c91
    public final CancellationException getCancellationException() {
        Object objM6716w = m6716w();
        if (!(objM6716w instanceof j91)) {
            if (!(objM6716w instanceof y41)) {
                return objM6716w instanceof C0924ut ? m6686P(this, ((C0924ut) objM6716w).f12982a) : new d91(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            p41.m6405d(this, "Job is still new or active: ");
            return null;
        }
        Throwable thM4413d = ((j91) objM6716w).m4413d();
        if (thM4413d == null) {
            p41.m6405d(this, "Job is still new or active: ");
            return null;
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = thM4413d instanceof CancellationException ? (CancellationException) thM4413d : null;
        return cancellationException == null ? new d91(strConcat, thM4413d, this) : cancellationException;
    }

    @Override // p000.c91
    public final qe2 getChildren() {
        return new C0417hb(new m91(null, this), 3);
    }

    public Object getCompleted() {
        return m6712q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object objM6716w = m6716w();
        if (objM6716w instanceof y41) {
            C0933v1.m7860g("This job has not completed yet");
            return null;
        }
        C0924ut c0924ut = objM6716w instanceof C0924ut ? (C0924ut) objM6716w : null;
        if (c0924ut != null) {
            return c0924ut.f12982a;
        }
        return null;
    }

    @Override // p000.InterfaceC1039xx
    public final InterfaceC1076yx getKey() {
        return w11.f13681e;
    }

    /* JADX INFO: renamed from: h */
    public final Object m6703h(InterfaceC0659nx interfaceC0659nx) throws Throwable {
        Object objM6716w;
        do {
            objM6716w = m6716w();
            if (!(objM6716w instanceof y41)) {
                if (objM6716w instanceof C0924ut) {
                    throw ((C0924ut) objM6716w).f12982a;
                }
                return dy0.m2472y(objM6716w);
            }
        } while (m6698N(objM6716w) < 0);
        h91 h91Var = new h91(xx0.m8681j(interfaceC0659nx), this);
        h91Var.m4171t();
        h91Var.m4173v(new C0281dm(ay0.m757x(this, true, new h92(h91Var)), 2));
        return h91Var.m4169r();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c A[PHI: r0
      0x003c: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v9 java.lang.Object) binds: [B:3:0x0008, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x004b, B:26:0x0056, B:31:0x005e, B:33:0x0067, B:34:0x006b), top: B:71:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:31:0x005e A[Catch: all -> 0x005c, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x004b, B:26:0x0056, B:31:0x005e, B:33:0x0067, B:34:0x006b), top: B:71:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 A[Catch: all -> 0x005c, TryCatch #0 {, blocks: (B:24:0x004b, B:26:0x0056, B:31:0x005e, B:33:0x0067, B:34:0x006b), top: B:71:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x004a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0040, please report this as an issue */
    /* JADX INFO: renamed from: i */
    public final boolean m6704i(Object obj) {
        Throwable thM6710o;
        Object objM6716w;
        Throwable thM4413d;
        ji3 ji3Var;
        y41 y41Var;
        Object objM6701S;
        Object objM6701S2 = dy0.f3233b;
        if (mo2618t()) {
            do {
                Object objM6716w2 = m6716w();
                if (objM6716w2 instanceof y41) {
                    if (objM6716w2 instanceof j91) {
                        if (j91.f6077b.get((j91) objM6716w2) == 1) {
                        }
                    }
                    objM6701S2 = m6701S(objM6716w2, new C0924ut(m6710o(obj), false));
                }
                objM6701S2 = dy0.f3233b;
                break;
            } while (objM6701S2 == dy0.f3235d);
            if (objM6701S2 != dy0.f3234c) {
                if (objM6701S2 == dy0.f3233b) {
                    thM6710o = null;
                    while (true) {
                        objM6716w = m6716w();
                        if (objM6716w instanceof j91) {
                            synchronized (objM6716w) {
                                if (((j91) objM6716w).m4412c() == dy0.f3237f) {
                                    ji3Var = dy0.f3236e;
                                } else {
                                    boolean zM4414e = ((j91) objM6716w).m4414e();
                                    if (thM6710o == null) {
                                        thM6710o = m6710o(obj);
                                    }
                                    ((j91) objM6716w).m4411a(thM6710o);
                                    thM4413d = zM4414e ? null : ((j91) objM6716w).m4413d();
                                    if (thM4413d != null) {
                                        m6691G(((j91) objM6716w).f6082a, thM4413d);
                                    }
                                    ji3Var = dy0.f3233b;
                                }
                            }
                        } else if (objM6716w instanceof y41) {
                            if (thM6710o == null) {
                                thM6710o = m6710o(obj);
                            }
                            y41Var = (y41) objM6716w;
                            if (y41Var.isActive()) {
                                objM6701S = m6701S(objM6716w, new C0924ut(thM6710o, false));
                                if (objM6701S != dy0.f3233b) {
                                    p41.m6405d(objM6716w, "Cannot happen in ");
                                    return false;
                                }
                                if (objM6701S != dy0.f3235d) {
                                    objM6701S2 = objM6701S;
                                    break;
                                }
                            } else if (m6700R(y41Var, thM6710o)) {
                                ji3Var = dy0.f3233b;
                            }
                        } else {
                            ji3Var = dy0.f3236e;
                        }
                        objM6701S2 = ji3Var;
                        break;
                    }
                }
                if (objM6701S2 != dy0.f3233b && objM6701S2 != dy0.f3234c) {
                    if (objM6701S2 == dy0.f3236e) {
                        return false;
                    }
                    mo3302f(objM6701S2);
                    return true;
                }
            }
        } else {
            if (objM6701S2 == dy0.f3233b) {
                thM6710o = null;
                while (true) {
                    objM6716w = m6716w();
                    if (objM6716w instanceof j91) {
                        synchronized (objM6716w) {
                            if (((j91) objM6716w).m4412c() == dy0.f3237f) {
                                ji3Var = dy0.f3236e;
                            } else {
                                boolean zM4414e2 = ((j91) objM6716w).m4414e();
                                if (thM6710o == null) {
                                    thM6710o = m6710o(obj);
                                }
                                ((j91) objM6716w).m4411a(thM6710o);
                                if (zM4414e2) {
                                }
                                if (thM4413d != null) {
                                    m6691G(((j91) objM6716w).f6082a, thM4413d);
                                }
                                ji3Var = dy0.f3233b;
                            }
                        }
                    } else if (objM6716w instanceof y41) {
                        if (thM6710o == null) {
                            thM6710o = m6710o(obj);
                        }
                        y41Var = (y41) objM6716w;
                        if (y41Var.isActive()) {
                            objM6701S = m6701S(objM6716w, new C0924ut(thM6710o, false));
                            if (objM6701S != dy0.f3233b) {
                                p41.m6405d(objM6716w, "Cannot happen in ");
                                return false;
                            }
                            if (objM6701S != dy0.f3235d) {
                                objM6701S2 = objM6701S;
                                break;
                            }
                        } else if (m6700R(y41Var, thM6710o)) {
                            ji3Var = dy0.f3233b;
                        }
                    } else {
                        ji3Var = dy0.f3236e;
                    }
                    objM6701S2 = ji3Var;
                    break;
                }
            }
            if (objM6701S2 != dy0.f3233b) {
                if (objM6701S2 == dy0.f3236e) {
                    return false;
                }
                mo3302f(objM6701S2);
                return true;
            }
        }
        return true;
    }

    @Override // p000.c91
    public final ta0 invokeOnCompletion(boolean z, boolean z2, vt0 vt0Var) {
        return m6687A(z2, z ? new i81(vt0Var) : new j81(vt0Var));
    }

    @Override // p000.c91
    public boolean isActive() {
        Object objM6716w = m6716w();
        return (objM6716w instanceof y41) && ((y41) objM6716w).isActive();
    }

    /* JADX INFO: renamed from: j */
    public void mo6705j(CancellationException cancellationException) {
        m6704i(cancellationException);
    }

    @Override // p000.c91
    public final Object join(InterfaceC0659nx interfaceC0659nx) {
        Object objM6716w;
        fu2 fu2Var;
        do {
            objM6716w = m6716w();
            boolean z = objM6716w instanceof y41;
            fu2Var = fu2.f4218a;
            if (!z) {
                ay0.m754l(interfaceC0659nx.getContext());
                return fu2Var;
            }
        } while (m6698N(objM6716w) < 0);
        C0464im c0464im = new C0464im(1, xx0.m8681j(interfaceC0659nx));
        c0464im.m4171t();
        c0464im.m4173v(new C0281dm(ay0.m757x(this, true, new i92(c0464im)), 2));
        Object objM4169r = c0464im.m4169r();
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        if (objM4169r != enumC0475iy) {
            objM4169r = fu2Var;
        }
        return objM4169r == enumC0475iy ? objM4169r : fu2Var;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m6706k(Throwable th) {
        if (mo6688B()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        InterfaceC0919uo interfaceC0919uoM6715v = m6715v();
        if (interfaceC0919uoM6715v == null || interfaceC0919uoM6715v == wr1.f14028a) {
            return z;
        }
        return interfaceC0919uoM6715v.mo7780a(th) || z;
    }

    /* JADX INFO: renamed from: l */
    public String mo6707l() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: m */
    public boolean mo6708m(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m6704i(th) && mo2617s();
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1113zx minusKey(InterfaceC1076yx interfaceC1076yx) {
        return ay0.m758y(this, interfaceC1076yx);
    }

    /* JADX INFO: renamed from: n */
    public final void m6709n(y41 y41Var, Object obj) {
        InterfaceC0919uo interfaceC0919uoM6715v = m6715v();
        if (interfaceC0919uoM6715v != null) {
            interfaceC0919uoM6715v.mo1391c();
            m6697M(wr1.f14028a);
        }
        C0961vt c0961vt = null;
        C0924ut c0924ut = obj instanceof C0924ut ? (C0924ut) obj : null;
        Throwable th = c0924ut != null ? c0924ut.f12982a : null;
        if (y41Var instanceof g91) {
            try {
                ((g91) y41Var).mo2240r(th);
                return;
            } catch (Throwable th2) {
                mo6717y(new C0961vt(0, "Exception in completion handler " + y41Var + " for " + this, th2));
                return;
            }
        }
        ur1 ur1VarMo1031b = y41Var.mo1031b();
        if (ur1VarMo1031b != null) {
            ur1VarMo1031b.m3691d(new md1(1), 1);
            Object objM3696j = ur1VarMo1031b.m3696j();
            objM3696j.getClass();
            for (hf1 hf1VarM3697k = (hf1) objM3696j; !hf1VarM3697k.equals(ur1VarMo1031b); hf1VarM3697k = hf1VarM3697k.m3697k()) {
                if (hf1VarM3697k instanceof g91) {
                    try {
                        ((g91) hf1VarM3697k).mo2240r(th);
                    } catch (Throwable th3) {
                        if (c0961vt != null) {
                            r43.m6894b(c0961vt, th3);
                        } else {
                            c0961vt = new C0961vt(0, "Exception in completion handler " + hf1VarM3697k + " for " + this, th3);
                        }
                    }
                }
            }
            if (c0961vt != null) {
                mo6717y(c0961vt);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final Throwable m6710o(Object obj) {
        Throwable thM4413d;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        q91 q91Var = (q91) obj;
        Object objM6716w = q91Var.m6716w();
        if (objM6716w instanceof j91) {
            thM4413d = ((j91) objM6716w).m4413d();
        } else if (objM6716w instanceof C0924ut) {
            thM4413d = ((C0924ut) objM6716w).f12982a;
        } else {
            if (objM6716w instanceof y41) {
                p41.m6405d(objM6716w, "Cannot be cancelling child in this state: ");
                return null;
            }
            thM4413d = null;
        }
        CancellationException cancellationException = thM4413d instanceof CancellationException ? (CancellationException) thM4413d : null;
        return cancellationException == null ? new d91("Parent job is ".concat(m6685O(objM6716w)), thM4413d, q91Var) : cancellationException;
    }

    /* JADX INFO: renamed from: p */
    public final Object m6711p(j91 j91Var, Object obj) throws Throwable {
        Throwable th;
        q91 q91Var;
        j91 j91Var2;
        C0924ut c0924ut = obj instanceof C0924ut ? (C0924ut) obj : null;
        Throwable th2 = c0924ut != null ? c0924ut.f12982a : null;
        synchronized (j91Var) {
            try {
                j91Var.m4414e();
                ArrayList arrayListM4415f = j91Var.m4415f(th2);
                Throwable thM6713r = m6713r(j91Var, arrayListM4415f);
                if (thM6713r != null) {
                    try {
                        if (arrayListM4415f.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListM4415f.size()));
                            int size = arrayListM4415f.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayListM4415f.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != thM6713r && th3 != thM6713r && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                                    r43.m6894b(thM6713r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                if (thM6713r != null && thM6713r != th2) {
                    obj = new C0924ut(thM6713r, false);
                }
                if (thM6713r != null && (m6706k(thM6713r) || mo4489x(thM6713r))) {
                    obj.getClass();
                    C0924ut.f12981b.compareAndSet((C0924ut) obj, 0, 1);
                }
                mo6692H(obj);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10813a;
                Object z41Var = obj instanceof y41 ? new z41((y41) obj) : obj;
                while (true) {
                    atomicReferenceFieldUpdater.getClass();
                    Unsafe unsafe = AbstractC0310ef.f3478a;
                    long j = f10816d;
                    q91Var = this;
                    j91Var2 = j91Var;
                    if (unsafe.compareAndSwapObject(q91Var, j, j91Var2, z41Var) || unsafe.getObjectVolatile(q91Var, j) != j91Var2) {
                        break;
                    }
                    this = q91Var;
                    j91Var = j91Var2;
                }
                q91Var.m6709n(j91Var2, obj);
                return obj;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1113zx plus(InterfaceC1113zx interfaceC1113zx) {
        return ay0.m745L(this, interfaceC1113zx);
    }

    /* JADX INFO: renamed from: q */
    public final Object m6712q() throws Throwable {
        Object objM6716w = m6716w();
        if (objM6716w instanceof y41) {
            C0933v1.m7860g("This job has not completed yet");
            return null;
        }
        if (objM6716w instanceof C0924ut) {
            throw ((C0924ut) objM6716w).f12982a;
        }
        return dy0.m2472y(objM6716w);
    }

    /* JADX INFO: renamed from: r */
    public final Throwable m6713r(j91 j91Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (j91Var.m4414e()) {
                return new d91(mo6707l(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof zq2) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof zq2)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    /* JADX INFO: renamed from: s */
    public boolean mo2617s() {
        return true;
    }

    @Override // p000.c91
    public final boolean start() {
        int iM6698N;
        do {
            iM6698N = m6698N(m6716w());
            if (iM6698N == 0) {
                return false;
            }
        } while (iM6698N != 1);
        return true;
    }

    /* JADX INFO: renamed from: t */
    public boolean mo2618t() {
        return this instanceof C0581lt;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo611E() + '{' + m6685O(m6716w()) + '}');
        sb.append('@');
        sb.append(f40.m2937l(this));
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final ur1 m6714u(y41 y41Var) {
        ur1 ur1VarMo1031b = y41Var.mo1031b();
        if (ur1VarMo1031b != null) {
            return ur1VarMo1031b;
        }
        if (y41Var instanceof bf0) {
            return new ur1();
        }
        if (y41Var instanceof g91) {
            m6695K((g91) y41Var);
            return null;
        }
        p41.m6405d(y41Var, "State should have list: ");
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC0919uo m6715v() {
        f10814b.getClass();
        return (InterfaceC0919uo) AbstractC0310ef.f3478a.getObjectVolatile(this, f10815c);
    }

    /* JADX INFO: renamed from: w */
    public final Object m6716w() {
        f10813a.getClass();
        return AbstractC0310ef.f3478a.getObjectVolatile(this, f10816d);
    }

    /* JADX INFO: renamed from: x */
    public boolean mo4489x(Throwable th) {
        return false;
    }

    /* JADX INFO: renamed from: z */
    public final void m6718z(c91 c91Var) {
        wr1 wr1Var = wr1.f14028a;
        if (c91Var == null) {
            m6697M(wr1Var);
            return;
        }
        c91Var.start();
        InterfaceC0919uo interfaceC0919uoAttachChild = c91Var.attachChild(this);
        m6697M(interfaceC0919uoAttachChild);
        if (m6716w() instanceof y41) {
            return;
        }
        interfaceC0919uoAttachChild.mo1391c();
        m6697M(wr1Var);
    }

    @Override // p000.c91
    public final ta0 invokeOnCompletion(vt0 vt0Var) {
        return m6687A(true, new j81(vt0Var));
    }

    /* JADX INFO: renamed from: I */
    public void m6693I() {
    }

    /* JADX INFO: renamed from: H */
    public void mo6692H(Object obj) {
    }

    /* JADX INFO: renamed from: f */
    public void mo3302f(Object obj) {
    }

    /* JADX INFO: renamed from: y */
    public void mo6717y(C0961vt c0961vt) {
        throw c0961vt;
    }
}
