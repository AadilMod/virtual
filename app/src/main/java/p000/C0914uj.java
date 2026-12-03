package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: uj */
/* JADX INFO: loaded from: classes.dex */
public class C0914uj implements InterfaceC0501jn {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicLongFieldUpdater f12821b = AtomicLongFieldUpdater.newUpdater(C0914uj.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicLongFieldUpdater f12822c = AtomicLongFieldUpdater.newUpdater(C0914uj.class, "receivers$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f12823d = AtomicLongFieldUpdater.newUpdater(C0914uj.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f12824e = AtomicLongFieldUpdater.newUpdater(C0914uj.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f12825f = AtomicReferenceFieldUpdater.newUpdater(C0914uj.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f12826m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f12827n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f12828o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f12829p;

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ long f12830q;

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ long f12831r;

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ long f12832s;

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ long f12833t;

    /* JADX INFO: renamed from: u */
    public static final /* synthetic */ long f12834u;
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a */
    public final int f12835a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = AbstractC0310ef.f3478a;
        f12834u = unsafe.objectFieldOffset(C0914uj.class.getDeclaredField("sendSegment$volatile"));
        f12826m = AtomicReferenceFieldUpdater.newUpdater(C0914uj.class, Object.class, "receiveSegment$volatile");
        f12833t = unsafe.objectFieldOffset(C0914uj.class.getDeclaredField("receiveSegment$volatile"));
        f12827n = AtomicReferenceFieldUpdater.newUpdater(C0914uj.class, Object.class, "bufferEndSegment$volatile");
        f12831r = unsafe.objectFieldOffset(C0914uj.class.getDeclaredField("bufferEndSegment$volatile"));
        f12828o = AtomicReferenceFieldUpdater.newUpdater(C0914uj.class, Object.class, "_closeCause$volatile");
        f12830q = unsafe.objectFieldOffset(C0914uj.class.getDeclaredField("_closeCause$volatile"));
        f12829p = AtomicReferenceFieldUpdater.newUpdater(C0914uj.class, Object.class, "closeHandler$volatile");
        f12832s = unsafe.objectFieldOffset(C0914uj.class.getDeclaredField("closeHandler$volatile"));
    }

    public C0914uj(int i) {
        this.f12835a = i;
        if (i < 0) {
            C0933v1.m7864k(li2.m5066g("Invalid channel capacity: ", i, ", should be >=0"));
            throw null;
        }
        C0843sn c0843sn = AbstractC0988wj.f13927a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f12823d.get(this);
        C0843sn c0843sn2 = new C0843sn(0L, null, this, 3);
        this.sendSegment$volatile = c0843sn2;
        this.receiveSegment$volatile = c0843sn2;
        if (m7760x()) {
            c0843sn2 = AbstractC0988wj.f13927a;
            c0843sn2.getClass();
        }
        this.bufferEndSegment$volatile = c0843sn2;
        this._closeCause$volatile = AbstractC0988wj.f13945s;
    }

    /* JADX INFO: renamed from: A */
    public static Object m7730A(C0914uj c0914uj, k20 k20Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12826m;
        atomicReferenceFieldUpdater.getClass();
        if (c0914uj == null) {
            qm0.m6792b();
            return null;
        }
        C0843sn c0843sn = (C0843sn) AbstractC0310ef.f3478a.getObjectVolatile(c0914uj, f12833t);
        while (true) {
            c0914uj.getClass();
            AtomicLongFieldUpdater atomicLongFieldUpdater = f12821b;
            if (c0914uj.m7759v(atomicLongFieldUpdater.get(c0914uj), true)) {
                Throwable thM7754p = c0914uj.m7754p();
                int i = bj2.f1314a;
                throw thM7754p;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f12822c;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(c0914uj);
            long j = AbstractC0988wj.f13928b;
            long j2 = andIncrement / j;
            int i2 = (int) (andIncrement % j);
            if (c0843sn.f3473e != j2) {
                C0843sn c0843snM7751m = c0914uj.m7751m(j2, c0843sn);
                if (c0843snM7751m == null) {
                    continue;
                } else {
                    c0843sn = c0843snM7751m;
                }
            }
            Object objM7740H = c0914uj.m7740H(c0843sn, i2, andIncrement, null);
            Object obj = AbstractC0988wj.f13939m;
            if (objM7740H == obj) {
                C0933v1.m7860g("unexpected");
                return null;
            }
            Object obj2 = AbstractC0988wj.f13941o;
            if (objM7740H != obj2) {
                if (objM7740H != AbstractC0988wj.f13940n) {
                    c0843sn.m6343b();
                    return objM7740H;
                }
                C0464im c0464imM2461l = dy0.m2461l(xx0.m8681j(k20Var));
                try {
                    Object objM7740H2 = c0914uj.m7740H(c0843sn, i2, andIncrement, c0464imM2461l);
                    if (objM7740H2 == obj) {
                        c0464imM2461l.mo845a(c0843sn, i2);
                    } else if (objM7740H2 == obj2) {
                        if (andIncrement < c0914uj.m7756r()) {
                            c0843sn.m6343b();
                        }
                        C0843sn c0843sn2 = (C0843sn) atomicReferenceFieldUpdater.get(c0914uj);
                        for (boolean z = true; !c0914uj.m7759v(atomicLongFieldUpdater.get(c0914uj), z); z = true) {
                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(c0914uj);
                            long j3 = AbstractC0988wj.f13928b;
                            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                            long j4 = andIncrement2 / j3;
                            int i3 = (int) (andIncrement2 % j3);
                            if (c0843sn2.f3473e != j4) {
                                C0843sn c0843snM7751m2 = c0914uj.m7751m(j4, c0843sn2);
                                if (c0843snM7751m2 == null) {
                                    continue;
                                } else {
                                    c0843sn2 = c0843snM7751m2;
                                }
                                atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                            }
                            Object objM7740H3 = c0914uj.m7740H(c0843sn2, i3, andIncrement2, c0464imM2461l);
                            if (objM7740H3 == AbstractC0988wj.f13939m) {
                                c0464imM2461l.mo845a(c0843sn2, i3);
                            } else if (objM7740H3 == AbstractC0988wj.f13941o) {
                                if (andIncrement2 < c0914uj.m7756r()) {
                                    c0843sn2.m6343b();
                                }
                                atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                            } else {
                                if (objM7740H3 == AbstractC0988wj.f13940n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                c0843sn2.m6343b();
                                c0464imM2461l.m4158B(objM7740H3, null);
                            }
                        }
                        c0464imM2461l.resumeWith(new e92(c0914uj.m7754p()));
                    } else {
                        c0843sn.m6343b();
                        c0464imM2461l.m4158B(objM7740H2, null);
                    }
                    return c0464imM2461l.m4169r();
                } catch (Throwable th) {
                    c0464imM2461l.m4175z();
                    throw th;
                }
            }
            if (andIncrement < c0914uj.m7756r()) {
                c0843sn.m6343b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0155  */
    /* JADX WARN: Code duplicated, block: B:89:0x0158 A[RETURN] */
    /* JADX INFO: renamed from: C */
    public static Object m7731C(C0914uj c0914uj, Object obj, InterfaceC0659nx interfaceC0659nx) throws ea0 {
        fu2 fu2Var;
        Object objM4169r;
        EnumC0475iy enumC0475iy;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12825f;
        atomicReferenceFieldUpdater.getClass();
        C0843sn c0843sn = (C0843sn) AbstractC0310ef.f3478a.getObjectVolatile(c0914uj, f12834u);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f12821b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(c0914uj);
            long j = andIncrement & 1152921504606846975L;
            boolean zM7759v = c0914uj.m7759v(andIncrement, false);
            int i = AbstractC0988wj.f13928b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            long j4 = c0843sn.f3473e;
            EnumC0475iy enumC0475iy2 = EnumC0475iy.f5865a;
            fu2Var = fu2.f4218a;
            if (j4 != j3) {
                C0843sn c0843snM7752n = c0914uj.m7752n(j3, c0843sn);
                if (c0843snM7752n != null) {
                    c0843sn = c0843snM7752n;
                } else if (zM7759v) {
                    Object objM7762z = c0914uj.m7762z(interfaceC0659nx, obj);
                    if (objM7762z == enumC0475iy2) {
                        return objM7762z;
                    }
                }
            }
            int iM7734c = m7734c(c0914uj, c0843sn, i2, obj, j, null, zM7759v);
            if (iM7734c == 0) {
                c0843sn.m6343b();
                return fu2Var;
            }
            if (iM7734c != 1) {
                if (iM7734c == 2) {
                    if (!zM7759v) {
                        break;
                    }
                    c0843sn.m2692n();
                    Object objM7762z2 = c0914uj.m7762z(interfaceC0659nx, obj);
                    if (objM7762z2 == enumC0475iy2) {
                        return objM7762z2;
                    }
                } else {
                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = f12822c;
                    if (iM7734c == 3) {
                        C0464im c0464imM2461l = dy0.m2461l(xx0.m8681j(interfaceC0659nx));
                        try {
                            int iM7734c2 = m7734c(c0914uj, c0843sn, i2, obj, j, c0464imM2461l, false);
                            if (iM7734c2 != 0) {
                                if (iM7734c2 == 1) {
                                    enumC0475iy2 = enumC0475iy2;
                                    c0464imM2461l.resumeWith(fu2Var);
                                } else if (iM7734c2 != 2) {
                                    if (iM7734c2 == 4) {
                                        enumC0475iy2 = enumC0475iy2;
                                        if (j < atomicLongFieldUpdater2.get(c0914uj)) {
                                            c0843sn.m6343b();
                                        }
                                    } else {
                                        if (iM7734c2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c0843sn.m6343b();
                                        C0843sn c0843sn2 = (C0843sn) atomicReferenceFieldUpdater.get(c0914uj);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(c0914uj);
                                            long j5 = andIncrement2 & 1152921504606846975L;
                                            boolean zM7759v2 = c0914uj.m7759v(andIncrement2, false);
                                            int i3 = AbstractC0988wj.f13928b;
                                            long j6 = i3;
                                            atomicLongFieldUpdater = atomicLongFieldUpdater;
                                            long j7 = j5 / j6;
                                            int i4 = (int) (j5 % j6);
                                            enumC0475iy2 = enumC0475iy2;
                                            if (c0843sn2.f3473e != j7) {
                                                C0843sn c0843snM7752n2 = c0914uj.m7752n(j7, c0843sn2);
                                                if (c0843snM7752n2 != null) {
                                                    c0843sn2 = c0843snM7752n2;
                                                } else if (zM7759v2) {
                                                }
                                            }
                                            int iM7734c3 = m7734c(c0914uj, c0843sn2, i4, obj, j5, c0464imM2461l, zM7759v2);
                                            if (iM7734c3 == 0) {
                                                c0843sn2.m6343b();
                                            } else if (iM7734c3 != 1) {
                                                if (iM7734c3 == 2) {
                                                    if (!zM7759v2) {
                                                        c0464imM2461l.mo845a(c0843sn2, i4 + i3);
                                                        break;
                                                    }
                                                    c0843sn2.m2692n();
                                                } else {
                                                    if (iM7734c3 == 3) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    if (iM7734c3 != 4) {
                                                        if (iM7734c3 == 5) {
                                                            c0843sn2.m6343b();
                                                        }
                                                    } else if (j5 < atomicLongFieldUpdater2.get(c0914uj)) {
                                                        c0843sn2.m6343b();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    m7733b(c0914uj, obj, c0464imM2461l);
                                    break;
                                } else {
                                    enumC0475iy2 = enumC0475iy2;
                                    c0464imM2461l.mo845a(c0843sn, i2 + i);
                                }
                                objM4169r = c0464imM2461l.m4169r();
                                enumC0475iy = enumC0475iy2;
                                if (objM4169r != enumC0475iy) {
                                    objM4169r = fu2Var;
                                }
                                if (objM4169r == enumC0475iy) {
                                    return objM4169r;
                                }
                            } else {
                                enumC0475iy2 = enumC0475iy2;
                                c0843sn.m6343b();
                            }
                            c0464imM2461l.resumeWith(fu2Var);
                            objM4169r = c0464imM2461l.m4169r();
                            enumC0475iy = enumC0475iy2;
                            if (objM4169r != enumC0475iy) {
                                objM4169r = fu2Var;
                            }
                            if (objM4169r == enumC0475iy) {
                                return objM4169r;
                            }
                        } catch (Throwable th) {
                            c0464imM2461l.m4175z();
                            throw th;
                        }
                    } else if (iM7734c == 4) {
                        if (j < atomicLongFieldUpdater2.get(c0914uj)) {
                            c0843sn.m6343b();
                        }
                        Object objM7762z3 = c0914uj.m7762z(interfaceC0659nx, obj);
                        if (objM7762z3 == enumC0475iy2) {
                            return objM7762z3;
                        }
                    } else if (iM7734c == 5) {
                        c0843sn.m6343b();
                    }
                }
            } else {
                break;
            }
        }
        return fu2Var;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m7732F(Object obj) {
        if (!(obj instanceof InterfaceC0391gm)) {
            p41.m6405d(obj, "Unexpected waiter: ");
            return false;
        }
        InterfaceC0391gm interfaceC0391gm = (InterfaceC0391gm) obj;
        C0843sn c0843sn = AbstractC0988wj.f13927a;
        ji3 ji3VarMo3423c = interfaceC0391gm.mo3423c(fu2.f4218a, null);
        if (ji3VarMo3423c == null) {
            return false;
        }
        interfaceC0391gm.mo3424e(ji3VarMo3423c);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m7733b(C0914uj c0914uj, Object obj, C0464im c0464im) throws ea0 {
        c0464im.resumeWith(new e92(c0914uj.m7755q()));
    }

    /* JADX INFO: renamed from: c */
    public static final int m7734c(C0914uj c0914uj, C0843sn c0843sn, int i, Object obj, long j, Object obj2, boolean z) {
        c0843sn.m7324s(i, obj);
        if (z) {
            return c0914uj.m7741I(c0843sn, i, obj, j, obj2, z);
        }
        Object objM7322q = c0843sn.m7322q(i);
        if (objM7322q == null) {
            if (c0914uj.m7743e(j)) {
                if (c0843sn.m7321p(i, null, AbstractC0988wj.f13930d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c0843sn.m7321p(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (objM7322q instanceof b13) {
            c0843sn.m7324s(i, null);
            if (c0914uj.m7738E(objM7322q, obj)) {
                c0843sn.m7325t(i, AbstractC0988wj.f13935i);
                return 0;
            }
            ji3 ji3Var = AbstractC0988wj.f13937k;
            if (c0843sn.f12060h.getAndSet((i * 2) + 1, ji3Var) == ji3Var) {
                return 5;
            }
            c0843sn.m7323r(i, true);
            return 5;
        }
        return c0914uj.m7741I(c0843sn, i, obj, j, obj2, z);
    }

    /* JADX INFO: renamed from: t */
    public static void m7735t(C0914uj c0914uj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12824e;
        if ((atomicLongFieldUpdater.addAndGet(c0914uj, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(c0914uj) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m7736B(b13 b13Var, boolean z) throws ea0 {
        if (b13Var instanceof InterfaceC0391gm) {
            ((InterfaceC0659nx) b13Var).resumeWith(new e92(z ? m7754p() : m7755q()));
            return;
        }
        if (!(b13Var instanceof C0877tj)) {
            p41.m6405d(b13Var, "Unexpected waiter: ");
            return;
        }
        C0877tj c0877tj = (C0877tj) b13Var;
        C0464im c0464im = c0877tj.f12409b;
        c0464im.getClass();
        c0877tj.f12409b = null;
        c0877tj.f12408a = AbstractC0988wj.f13938l;
        Throwable thM7753o = c0877tj.f12410c.m7753o();
        if (thM7753o == null) {
            c0464im.resumeWith(Boolean.FALSE);
        } else {
            c0464im.resumeWith(new e92(thM7753o));
        }
    }

    /* JADX INFO: renamed from: D */
    public final Object m7737D() {
        C0843sn c0843sn;
        C0806rn c0806rn = zx0.f15758a;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12822c;
        long j = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f12821b;
        long j2 = atomicLongFieldUpdater2.get(this);
        if (m7759v(j2, true)) {
            return new C0769qn(m7753o());
        }
        if (j >= (j2 & 1152921504606846975L)) {
            return c0806rn;
        }
        Object obj = AbstractC0988wj.f13937k;
        f12826m.getClass();
        C0843sn c0843sn2 = (C0843sn) AbstractC0310ef.f3478a.getObjectVolatile(this, f12833t);
        while (!this.m7759v(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = AbstractC0988wj.f13928b;
            long j4 = andIncrement / j3;
            int i = (int) (andIncrement % j3);
            if (c0843sn2.f3473e != j4) {
                C0843sn c0843snM7751m = this.m7751m(j4, c0843sn2);
                if (c0843snM7751m == null) {
                    continue;
                } else {
                    c0843sn = c0843snM7751m;
                }
            } else {
                c0843sn = c0843sn2;
            }
            C0914uj c0914uj = this;
            Object objM7740H = c0914uj.m7740H(c0843sn, i, andIncrement, obj);
            c0843sn2 = c0843sn;
            if (objM7740H == AbstractC0988wj.f13939m) {
                b13 b13Var = obj instanceof b13 ? (b13) obj : null;
                if (b13Var != null) {
                    b13Var.mo845a(c0843sn2, i);
                }
                c0914uj.m7742J(andIncrement);
                c0843sn2.m2692n();
                return c0806rn;
            }
            if (objM7740H != AbstractC0988wj.f13941o) {
                if (objM7740H != AbstractC0988wj.f13940n) {
                    c0843sn2.m6343b();
                    return objM7740H;
                }
                C0933v1.m7860g("unexpected");
                return null;
            }
            if (andIncrement < c0914uj.m7756r()) {
                c0843sn2.m6343b();
            }
            this = c0914uj;
        }
        return new C0769qn(this.m7753o());
    }

    /* JADX INFO: renamed from: E */
    public final boolean m7738E(Object obj, Object obj2) throws ea0 {
        if (!(obj instanceof C0877tj)) {
            if (!(obj instanceof InterfaceC0391gm)) {
                p41.m6405d(obj, "Unexpected receiver type: ");
                return false;
            }
            InterfaceC0391gm interfaceC0391gm = (InterfaceC0391gm) obj;
            C0843sn c0843sn = AbstractC0988wj.f13927a;
            ji3 ji3VarMo3423c = interfaceC0391gm.mo3423c(obj2, null);
            if (ji3VarMo3423c == null) {
                return false;
            }
            interfaceC0391gm.mo3424e(ji3VarMo3423c);
            return true;
        }
        C0877tj c0877tj = (C0877tj) obj;
        C0464im c0464im = c0877tj.f12409b;
        c0464im.getClass();
        c0877tj.f12409b = null;
        c0877tj.f12408a = obj2;
        Boolean bool = Boolean.TRUE;
        C0843sn c0843sn2 = AbstractC0988wj.f13927a;
        ji3 ji3VarMo3423c2 = c0464im.mo3423c(bool, null);
        if (ji3VarMo3423c2 == null) {
            return false;
        }
        c0464im.mo3424e(ji3VarMo3423c2);
        return true;
    }

    /* JADX INFO: renamed from: G */
    public final Object m7739G(Object obj) throws ea0 {
        C0843sn c0843snM7752n;
        Object obj2 = AbstractC0988wj.f13930d;
        f12825f.getClass();
        C0843sn c0843sn = (C0843sn) AbstractC0310ef.f3478a.getObjectVolatile(this, f12834u);
        while (true) {
            long andIncrement = f12821b.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zM7759v = this.m7759v(andIncrement, false);
            int i = AbstractC0988wj.f13928b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (c0843sn.f3473e != j3) {
                c0843snM7752n = this.m7752n(j3, c0843sn);
                if (c0843snM7752n == null) {
                    if (zM7759v) {
                        return new C0769qn(this.m7755q());
                    }
                }
            } else {
                c0843snM7752n = c0843sn;
            }
            Object obj3 = obj;
            int iM7734c = m7734c(this, c0843snM7752n, i2, obj3, j, obj2, zM7759v);
            C0914uj c0914uj = this;
            c0843sn = c0843snM7752n;
            fu2 fu2Var = fu2.f4218a;
            if (iM7734c == 0) {
                c0843sn.m6343b();
                return fu2Var;
            }
            if (iM7734c != 1) {
                if (iM7734c != 2) {
                    if (iM7734c == 3) {
                        C0933v1.m7860g("unexpected");
                        return null;
                    }
                    if (iM7734c == 4) {
                        if (j < f12822c.get(c0914uj)) {
                            c0843sn.m6343b();
                        }
                        return new C0769qn(c0914uj.m7755q());
                    }
                    if (iM7734c == 5) {
                        c0843sn.m6343b();
                    }
                    this = c0914uj;
                    obj = obj3;
                } else {
                    if (zM7759v) {
                        c0843sn.m2692n();
                        return new C0769qn(c0914uj.m7755q());
                    }
                    b13 b13Var = obj2 instanceof b13 ? (b13) obj2 : null;
                    if (b13Var != null) {
                        b13Var.mo845a(c0843sn, i2 + i);
                    }
                    c0914uj.m7748j((c0843sn.f3473e * j2) + ((long) i2));
                }
            }
            return fu2Var;
        }
    }

    /* JADX INFO: renamed from: H */
    public final Object m7740H(C0843sn c0843sn, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = c0843sn.f12060h;
        Object objM7322q = c0843sn.m7322q(i);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12821b;
        if (objM7322q == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC0988wj.f13940n;
                }
                if (c0843sn.m7321p(i, objM7322q, obj)) {
                    m7749k();
                    return AbstractC0988wj.f13939m;
                }
            }
        } else if (objM7322q == AbstractC0988wj.f13930d && c0843sn.m7321p(i, objM7322q, AbstractC0988wj.f13935i)) {
            m7749k();
            Object obj2 = atomicReferenceArray.get(i * 2);
            c0843sn.m7324s(i, null);
            return obj2;
        }
        while (true) {
            Object objM7322q2 = c0843sn.m7322q(i);
            if (objM7322q2 == null || objM7322q2 == AbstractC0988wj.f13931e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (c0843sn.m7321p(i, objM7322q2, AbstractC0988wj.f13934h)) {
                        m7749k();
                        return AbstractC0988wj.f13941o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC0988wj.f13940n;
                    }
                    if (c0843sn.m7321p(i, objM7322q2, obj)) {
                        m7749k();
                        return AbstractC0988wj.f13939m;
                    }
                }
            } else if (objM7322q2 != AbstractC0988wj.f13930d) {
                ji3 ji3Var = AbstractC0988wj.f13936j;
                if (objM7322q2 == ji3Var) {
                    return AbstractC0988wj.f13941o;
                }
                if (objM7322q2 == AbstractC0988wj.f13934h) {
                    return AbstractC0988wj.f13941o;
                }
                if (objM7322q2 == AbstractC0988wj.f13938l) {
                    m7749k();
                    return AbstractC0988wj.f13941o;
                }
                if (objM7322q2 != AbstractC0988wj.f13933g && c0843sn.m7321p(i, objM7322q2, AbstractC0988wj.f13932f)) {
                    boolean z = objM7322q2 instanceof c13;
                    if (z) {
                        objM7322q2 = ((c13) objM7322q2).f1535a;
                    }
                    if (m7732F(objM7322q2)) {
                        c0843sn.m7325t(i, AbstractC0988wj.f13935i);
                        m7749k();
                        Object obj3 = atomicReferenceArray.get(i * 2);
                        c0843sn.m7324s(i, null);
                        return obj3;
                    }
                    c0843sn.m7325t(i, ji3Var);
                    c0843sn.m2692n();
                    if (z) {
                        m7749k();
                    }
                    return AbstractC0988wj.f13941o;
                }
            } else if (c0843sn.m7321p(i, objM7322q2, AbstractC0988wj.f13935i)) {
                m7749k();
                Object obj4 = atomicReferenceArray.get(i * 2);
                c0843sn.m7324s(i, null);
                return obj4;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final int m7741I(C0843sn c0843sn, int i, Object obj, long j, Object obj2, boolean z) throws ea0 {
        while (true) {
            Object objM7322q = c0843sn.m7322q(i);
            if (objM7322q == null) {
                if (!m7743e(j) || z) {
                    if (z) {
                        if (c0843sn.m7321p(i, null, AbstractC0988wj.f13936j)) {
                            c0843sn.m2692n();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c0843sn.m7321p(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (c0843sn.m7321p(i, null, AbstractC0988wj.f13930d)) {
                    break;
                }
            } else {
                if (objM7322q != AbstractC0988wj.f13931e) {
                    ji3 ji3Var = AbstractC0988wj.f13937k;
                    if (objM7322q == ji3Var) {
                        c0843sn.m7324s(i, null);
                        return 5;
                    }
                    if (objM7322q == AbstractC0988wj.f13934h) {
                        c0843sn.m7324s(i, null);
                        return 5;
                    }
                    if (objM7322q == AbstractC0988wj.f13938l) {
                        c0843sn.m7324s(i, null);
                        m7747i();
                        return 4;
                    }
                    c0843sn.m7324s(i, null);
                    if (objM7322q instanceof c13) {
                        objM7322q = ((c13) objM7322q).f1535a;
                    }
                    if (m7738E(objM7322q, obj)) {
                        c0843sn.m7325t(i, AbstractC0988wj.f13935i);
                        return 0;
                    }
                    if (c0843sn.f12060h.getAndSet((i * 2) + 1, ji3Var) != ji3Var) {
                        c0843sn.m7323r(i, true);
                    }
                    return 5;
                }
                if (c0843sn.m7321p(i, objM7322q, AbstractC0988wj.f13930d)) {
                    break;
                }
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: J */
    public final void m7742J(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        C0914uj c0914uj = this;
        if (c0914uj.m7760x()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f12823d;
            if (atomicLongFieldUpdater.get(c0914uj) > j) {
                break;
            } else {
                c0914uj = this;
            }
        }
        int i = AbstractC0988wj.f13929c;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f12824e;
            if (i2 < i) {
                long j2 = atomicLongFieldUpdater.get(c0914uj);
                if (j2 == (4611686018427387903L & atomicLongFieldUpdater2.get(c0914uj)) && j2 == atomicLongFieldUpdater.get(c0914uj)) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    long j3 = atomicLongFieldUpdater2.get(c0914uj);
                    if (atomicLongFieldUpdater2.compareAndSet(c0914uj, j3, (j3 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        c0914uj = this;
                    }
                }
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(c0914uj);
                    long j5 = atomicLongFieldUpdater2.get(c0914uj);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(c0914uj)) {
                        break;
                    }
                    if (z) {
                        c0914uj = this;
                    } else {
                        c0914uj = this;
                        atomicLongFieldUpdater2.compareAndSet(c0914uj, j5, 4611686018427387904L + j6);
                    }
                }
                while (true) {
                    long j7 = atomicLongFieldUpdater2.get(c0914uj);
                    if (atomicLongFieldUpdater2.compareAndSet(c0914uj, j7, j7 & 4611686018427387903L)) {
                        return;
                    } else {
                        c0914uj = this;
                    }
                }
            }
        }
    }

    @Override // p000.oe2
    /* JADX INFO: renamed from: a */
    public Object mo5856a(InterfaceC0659nx interfaceC0659nx, Object obj) {
        return m7731C(this, obj, interfaceC0659nx);
    }

    @Override // p000.InterfaceC0501jn
    public final void cancel(CancellationException cancellationException) throws ea0 {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m7745g(cancellationException, true);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:27:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x0072, please report this as an issue */
    @Override // p000.oe2
    /* JADX INFO: renamed from: d */
    public Object mo5857d(Object obj) throws ea0 {
        int iM7734c;
        fu2 fu2Var;
        b13 b13Var;
        C0806rn c0806rn = zx0.f15758a;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12821b;
        long j = atomicLongFieldUpdater.get(this);
        boolean z = false;
        long j2 = 1152921504606846975L;
        if (m7759v(j, false) ? false : !m7743e(j & 1152921504606846975L)) {
            return c0806rn;
        }
        Object obj2 = AbstractC0988wj.f13936j;
        f12825f.getClass();
        C0843sn c0843sn = (C0843sn) AbstractC0310ef.f3478a.getObjectVolatile(this, f12834u);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & j2;
            boolean zM7759v = m7759v(andIncrement, z);
            int i = AbstractC0988wj.f13928b;
            long j4 = i;
            long j5 = j3 / j4;
            int i2 = (int) (j3 % j4);
            if (c0843sn.f3473e == j5) {
                iM7734c = m7734c(this, c0843sn, i2, obj, j3, obj2, zM7759v);
                fu2Var = fu2.f4218a;
                if (iM7734c != 0) {
                    c0843sn.m6343b();
                    return fu2Var;
                }
                if (iM7734c != 1) {
                    return fu2Var;
                }
                if (iM7734c != 2) {
                    if (zM7759v) {
                        c0843sn.m2692n();
                        return new C0769qn(m7755q());
                    }
                    b13Var = obj2 instanceof b13 ? (b13) obj2 : null;
                    if (b13Var != null) {
                        b13Var.mo845a(c0843sn, i2 + i);
                    }
                    c0843sn.m2692n();
                    return c0806rn;
                }
                if (iM7734c != 3) {
                    C0933v1.m7860g("unexpected");
                    return null;
                }
                if (iM7734c != 4) {
                    if (j3 < f12822c.get(this)) {
                        c0843sn.m6343b();
                    }
                    return new C0769qn(m7755q());
                }
                if (iM7734c == 5) {
                    c0843sn.m6343b();
                }
                z = false;
            } else {
                C0843sn c0843snM7752n = m7752n(j5, c0843sn);
                if (c0843snM7752n != null) {
                    c0843sn = c0843snM7752n;
                    iM7734c = m7734c(this, c0843sn, i2, obj, j3, obj2, zM7759v);
                    fu2Var = fu2.f4218a;
                    if (iM7734c != 0) {
                        c0843sn.m6343b();
                        return fu2Var;
                    }
                    if (iM7734c != 1) {
                        return fu2Var;
                    }
                    if (iM7734c != 2) {
                        if (zM7759v) {
                            c0843sn.m2692n();
                            return new C0769qn(m7755q());
                        }
                        if (obj2 instanceof b13) {
                        }
                        if (b13Var != null) {
                            b13Var.mo845a(c0843sn, i2 + i);
                        }
                        c0843sn.m2692n();
                        return c0806rn;
                    }
                    if (iM7734c != 3) {
                        C0933v1.m7860g("unexpected");
                        return null;
                    }
                    if (iM7734c != 4) {
                        if (j3 < f12822c.get(this)) {
                            c0843sn.m6343b();
                        }
                        return new C0769qn(m7755q());
                    }
                    if (iM7734c == 5) {
                        c0843sn.m6343b();
                    }
                    z = false;
                } else {
                    if (zM7759v) {
                        return new C0769qn(m7755q());
                    }
                    z = false;
                }
            }
            j2 = 1152921504606846975L;
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7743e(long j) {
        return j < f12823d.get(this) || j < f12822c.get(this) + ((long) this.f12835a);
    }

    /* JADX INFO: renamed from: f */
    public final C0843sn m7744f() {
        f12827n.getClass();
        Unsafe unsafe = AbstractC0310ef.f3478a;
        Object objectVolatile = unsafe.getObjectVolatile(this, f12831r);
        f12825f.getClass();
        C0843sn c0843sn = (C0843sn) unsafe.getObjectVolatile(this, f12834u);
        if (c0843sn.f3473e > ((C0843sn) objectVolatile).f3473e) {
            objectVolatile = c0843sn;
        }
        f12826m.getClass();
        C0843sn c0843sn2 = (C0843sn) unsafe.getObjectVolatile(this, f12833t);
        if (c0843sn2.f3473e > ((C0843sn) objectVolatile).f3473e) {
            objectVolatile = c0843sn2;
        }
        AbstractC0702ov abstractC0702ov = (AbstractC0702ov) objectVolatile;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC0702ov.f9964a;
            Object objM6346e = abstractC0702ov.m6346e();
            if (objM6346e == dy0.f3232a) {
                break;
            }
            AbstractC0702ov abstractC0702ov2 = (AbstractC0702ov) objM6346e;
            if (abstractC0702ov2 != null) {
                abstractC0702ov = abstractC0702ov2;
            } else if (abstractC0702ov.m6348h()) {
                break;
            }
        }
        return (C0843sn) abstractC0702ov;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7745g(Throwable th, boolean z) throws ea0 {
        C0914uj c0914uj;
        boolean z2;
        long j;
        long j2;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12821b;
        if (!z) {
            c0914uj = this;
            break;
        }
        while (true) {
            long j4 = atomicLongFieldUpdater.get(this);
            if (((int) (j4 >> 60)) != 0) {
                c0914uj = this;
                break;
            }
            C0843sn c0843sn = AbstractC0988wj.f13927a;
            c0914uj = this;
            if (atomicLongFieldUpdater.compareAndSet(c0914uj, j4, (j4 & 1152921504606846975L) + 1152921504606846976L)) {
                break;
            }
            this = c0914uj;
        }
        ji3 ji3Var = AbstractC0988wj.f13945s;
        while (true) {
            f12828o.getClass();
            C0914uj c0914uj2 = c0914uj;
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j5 = f12830q;
            Throwable th2 = th;
            boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(c0914uj2, j5, ji3Var, th2);
            c0914uj = c0914uj2;
            if (zCompareAndSwapObject) {
                z2 = true;
                break;
            }
            if (unsafe.getObjectVolatile(c0914uj, j5) != ji3Var) {
                z2 = false;
                break;
            }
            th = th2;
        }
        if (z) {
            do {
                j3 = atomicLongFieldUpdater.get(c0914uj);
            } while (!atomicLongFieldUpdater.compareAndSet(c0914uj, j3, 3458764513820540928L + (j3 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(c0914uj);
                int i = (int) (j >> 60);
                if (i == 0) {
                    j2 = (j & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (j & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(c0914uj, j, j2));
        }
        c0914uj.m7747i();
        if (z2) {
            c0914uj.m7758u();
        }
        return z2;
    }

    /* JADX INFO: renamed from: h */
    public final C0843sn m7746h(long j) throws ea0 {
        long j2;
        C0843sn c0843snM7744f = m7744f();
        if (mo7094w()) {
            C0843sn c0843sn = c0843snM7744f;
            loop0: while (true) {
                int i = AbstractC0988wj.f13928b - 1;
                while (true) {
                    if (-1 < i) {
                        j2 = (c0843sn.f3473e * ((long) AbstractC0988wj.f13928b)) + ((long) i);
                        if (j2 >= f12822c.get(this)) {
                            while (true) {
                                Object objM7322q = c0843sn.m7322q(i);
                                if (objM7322q != null && objM7322q != AbstractC0988wj.f13931e) {
                                    if (objM7322q != AbstractC0988wj.f13930d) {
                                        break;
                                    }
                                    break loop0;
                                }
                                if (c0843sn.m7321p(i, objM7322q, AbstractC0988wj.f13938l)) {
                                    c0843sn.m2692n();
                                    break;
                                }
                            }
                            i--;
                        }
                    } else {
                        c0843sn = (C0843sn) c0843sn.m6347f();
                        if (c0843sn == null) {
                        }
                    }
                    j2 = -1;
                    break loop0;
                }
            }
            if (j2 != -1) {
                m7748j(j2);
            }
        }
        Object objM2947s = null;
        loop3: for (C0843sn c0843sn2 = c0843snM7744f; c0843sn2 != null; c0843sn2 = (C0843sn) c0843sn2.m6347f()) {
            for (int i2 = AbstractC0988wj.f13928b - 1; -1 < i2; i2--) {
                if ((c0843sn2.f3473e * ((long) AbstractC0988wj.f13928b)) + ((long) i2) < j) {
                    break loop3;
                }
                while (true) {
                    Object objM7322q2 = c0843sn2.m7322q(i2);
                    if (objM7322q2 != null && objM7322q2 != AbstractC0988wj.f13931e) {
                        if (!(objM7322q2 instanceof c13)) {
                            if (!(objM7322q2 instanceof b13)) {
                                break;
                            }
                            if (c0843sn2.m7321p(i2, objM7322q2, AbstractC0988wj.f13938l)) {
                                objM2947s = f40.m2947s(objM2947s, objM7322q2);
                                c0843sn2.m7323r(i2, true);
                                break;
                            }
                        } else {
                            if (c0843sn2.m7321p(i2, objM7322q2, AbstractC0988wj.f13938l)) {
                                objM2947s = f40.m2947s(objM2947s, ((c13) objM7322q2).f1535a);
                                c0843sn2.m7323r(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (c0843sn2.m7321p(i2, objM7322q2, AbstractC0988wj.f13938l)) {
                            c0843sn2.m2692n();
                            break;
                        }
                    }
                }
            }
        }
        if (objM2947s != null) {
            if (!(objM2947s instanceof ArrayList)) {
                m7736B((b13) objM2947s, true);
                return c0843snM7744f;
            }
            ArrayList arrayList = (ArrayList) objM2947s;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m7736B((b13) arrayList.get(size), true);
            }
        }
        return c0843snM7744f;
    }

    /* JADX INFO: renamed from: i */
    public final void m7747i() throws ea0 {
        m7759v(f12821b.get(this), false);
    }

    /* JADX INFO: renamed from: j */
    public final void m7748j(long j) {
        f12826m.getClass();
        C0843sn c0843sn = (C0843sn) AbstractC0310ef.f3478a.getObjectVolatile(this, f12833t);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f12822c;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(((long) this.f12835a) + j2, f12823d.get(this))) {
                return;
            }
            this = this;
            if (atomicLongFieldUpdater.compareAndSet(this, j2, 1 + j2)) {
                long j3 = AbstractC0988wj.f13928b;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (c0843sn.f3473e != j4) {
                    C0843sn c0843snM7751m = this.m7751m(j4, c0843sn);
                    if (c0843snM7751m != null) {
                        c0843sn = c0843snM7751m;
                    }
                }
                C0843sn c0843sn2 = c0843sn;
                if (this.m7740H(c0843sn2, i, j2, null) != AbstractC0988wj.f13941o || j2 < this.m7756r()) {
                    c0843sn2.m6343b();
                }
                c0843sn = c0843sn2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b3 A[EDGE_INSN: B:43:0x00b3->B:46:0x00c0 BREAK  A[LOOP:1: B:31:0x0080->B:92:0x0080]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00c0 A[EDGE_INSN: B:89:0x00c0->B:46:0x00c0 BREAK  A[LOOP:1: B:31:0x0080->B:92:0x0080], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    public final void m7749k() throws ea0 {
        int i;
        boolean z;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        Object objM7322q;
        if (m7760x()) {
            return;
        }
        f12827n.getClass();
        C0843sn c0843sn = (C0843sn) AbstractC0310ef.f3478a.getObjectVolatile(this, f12831r);
        while (true) {
            long andIncrement = f12823d.getAndIncrement(this);
            long j = AbstractC0988wj.f13928b;
            long j2 = andIncrement / j;
            if (this.m7756r() <= andIncrement) {
                if (c0843sn.f3473e < j2 && c0843sn.m6345d() != null) {
                    this.m7761y(j2, c0843sn);
                }
                m7735t(this);
                return;
            }
            C0914uj c0914uj = this;
            if (c0843sn.f3473e == j2) {
                i = (int) (andIncrement % j);
                Object objM7322q2 = c0843sn.m7322q(i);
                z = objM7322q2 instanceof b13;
                atomicLongFieldUpdater = f12822c;
                if (z || andIncrement < atomicLongFieldUpdater.get(c0914uj) || !c0843sn.m7321p(i, objM7322q2, AbstractC0988wj.f13933g)) {
                    while (true) {
                        objM7322q = c0843sn.m7322q(i);
                        if (objM7322q instanceof b13) {
                            if (andIncrement < atomicLongFieldUpdater.get(c0914uj)) {
                                if (c0843sn.m7321p(i, objM7322q, new c13((b13) objM7322q))) {
                                    m7735t(c0914uj);
                                    return;
                                }
                            } else if (c0843sn.m7321p(i, objM7322q, AbstractC0988wj.f13933g)) {
                                if (!m7732F(objM7322q)) {
                                    c0843sn.m7325t(i, AbstractC0988wj.f13936j);
                                    c0843sn.m2692n();
                                    break;
                                } else {
                                    c0843sn.m7325t(i, AbstractC0988wj.f13930d);
                                    m7735t(c0914uj);
                                    return;
                                }
                            }
                        } else {
                            if (objM7322q == AbstractC0988wj.f13936j) {
                                break;
                            }
                            if (objM7322q == null) {
                                if (c0843sn.m7321p(i, objM7322q, AbstractC0988wj.f13931e)) {
                                    m7735t(c0914uj);
                                    return;
                                }
                            } else if (objM7322q != AbstractC0988wj.f13930d || objM7322q == AbstractC0988wj.f13934h || objM7322q == AbstractC0988wj.f13935i || objM7322q == AbstractC0988wj.f13937k || objM7322q == AbstractC0988wj.f13938l) {
                                m7735t(c0914uj);
                                return;
                            } else if (objM7322q != AbstractC0988wj.f13932f) {
                                p41.m6405d(objM7322q, "Unexpected cell state: ");
                                return;
                            }
                        }
                    }
                    m7735t(c0914uj);
                } else if (m7732F(objM7322q2)) {
                    c0843sn.m7325t(i, AbstractC0988wj.f13930d);
                    m7735t(c0914uj);
                    return;
                } else {
                    c0843sn.m7325t(i, AbstractC0988wj.f13936j);
                    c0843sn.m2692n();
                    m7735t(c0914uj);
                }
            } else {
                C0843sn c0843snM7750l = c0914uj.m7750l(j2, c0843sn, andIncrement);
                if (c0843snM7750l == null) {
                    continue;
                } else {
                    c0843sn = c0843snM7750l;
                    i = (int) (andIncrement % j);
                    Object objM7322q3 = c0843sn.m7322q(i);
                    z = objM7322q3 instanceof b13;
                    atomicLongFieldUpdater = f12822c;
                    if (z) {
                        while (true) {
                            objM7322q = c0843sn.m7322q(i);
                            if (objM7322q instanceof b13) {
                                if (andIncrement < atomicLongFieldUpdater.get(c0914uj)) {
                                    if (c0843sn.m7321p(i, objM7322q, new c13((b13) objM7322q))) {
                                        m7735t(c0914uj);
                                        return;
                                    }
                                } else if (c0843sn.m7321p(i, objM7322q, AbstractC0988wj.f13933g)) {
                                    if (!m7732F(objM7322q)) {
                                        c0843sn.m7325t(i, AbstractC0988wj.f13936j);
                                        c0843sn.m2692n();
                                        break;
                                    } else {
                                        c0843sn.m7325t(i, AbstractC0988wj.f13930d);
                                        m7735t(c0914uj);
                                        return;
                                    }
                                }
                            } else {
                                if (objM7322q == AbstractC0988wj.f13936j) {
                                    break;
                                    break;
                                }
                                if (objM7322q == null) {
                                    if (objM7322q != AbstractC0988wj.f13930d) {
                                        if (objM7322q != AbstractC0988wj.f13932f) {
                                            p41.m6405d(objM7322q, "Unexpected cell state: ");
                                            return;
                                        }
                                    }
                                    m7735t(c0914uj);
                                    return;
                                }
                                if (c0843sn.m7321p(i, objM7322q, AbstractC0988wj.f13931e)) {
                                    m7735t(c0914uj);
                                    return;
                                }
                            }
                        }
                        m7735t(c0914uj);
                    } else {
                        while (true) {
                            objM7322q = c0843sn.m7322q(i);
                            if (objM7322q instanceof b13) {
                                if (andIncrement < atomicLongFieldUpdater.get(c0914uj)) {
                                    if (c0843sn.m7321p(i, objM7322q, new c13((b13) objM7322q))) {
                                        m7735t(c0914uj);
                                        return;
                                    }
                                } else if (c0843sn.m7321p(i, objM7322q, AbstractC0988wj.f13933g)) {
                                    if (!m7732F(objM7322q)) {
                                        c0843sn.m7325t(i, AbstractC0988wj.f13936j);
                                        c0843sn.m2692n();
                                        break;
                                    } else {
                                        c0843sn.m7325t(i, AbstractC0988wj.f13930d);
                                        m7735t(c0914uj);
                                        return;
                                    }
                                }
                            } else {
                                if (objM7322q == AbstractC0988wj.f13936j) {
                                    break;
                                    break;
                                }
                                if (objM7322q == null) {
                                    if (objM7322q != AbstractC0988wj.f13930d) {
                                        if (objM7322q != AbstractC0988wj.f13932f) {
                                            p41.m6405d(objM7322q, "Unexpected cell state: ");
                                            return;
                                        }
                                    }
                                    m7735t(c0914uj);
                                    return;
                                }
                                if (c0843sn.m7321p(i, objM7322q, AbstractC0988wj.f13931e)) {
                                    m7735t(c0914uj);
                                    return;
                                }
                            }
                        }
                        m7735t(c0914uj);
                    }
                }
            }
            this = c0914uj;
        }
    }

    /* JADX INFO: renamed from: l */
    public final C0843sn m7750l(long j, C0843sn c0843sn, long j2) throws ea0 {
        Object objM2456g;
        Unsafe unsafe;
        C0843sn c0843sn2 = AbstractC0988wj.f13927a;
        C0951vj c0951vj = C0951vj.f13397a;
        loop0: while (true) {
            objM2456g = dy0.m2456g(c0843sn, j, c0951vj);
            if (!zx0.m9297n(objM2456g)) {
                ee2 ee2VarM9295l = zx0.m9295l(objM2456g);
                while (true) {
                    f12827n.getClass();
                    Unsafe unsafe2 = AbstractC0310ef.f3478a;
                    long j3 = f12831r;
                    ee2 ee2Var = (ee2) unsafe2.getObjectVolatile(this, j3);
                    if (ee2Var.f3473e >= ee2VarM9295l.f3473e) {
                        break loop0;
                    }
                    if (!ee2VarM9295l.m2693o()) {
                        break;
                    }
                    do {
                        unsafe = AbstractC0310ef.f3478a;
                        if (unsafe.compareAndSwapObject(this, f12831r, ee2Var, ee2VarM9295l)) {
                            if (!ee2Var.m2689k()) {
                                break loop0;
                            }
                            ee2Var.m6349i();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j3) == ee2Var);
                    if (ee2VarM9295l.m2689k()) {
                        ee2VarM9295l.m6349i();
                    }
                }
            } else {
                break;
            }
        }
        if (zx0.m9297n(objM2456g)) {
            m7747i();
            m7761y(j, c0843sn);
            m7735t(this);
            return null;
        }
        C0843sn c0843sn3 = (C0843sn) zx0.m9295l(objM2456g);
        long j4 = c0843sn3.f3473e;
        if (j4 <= j) {
            return c0843sn3;
        }
        long j5 = j4 * ((long) AbstractC0988wj.f13928b);
        if (!f12823d.compareAndSet(this, j2 + 1, j5)) {
            m7735t(this);
            return null;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12824e;
        if ((atomicLongFieldUpdater.addAndGet(this, j5 - j2) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final C0843sn m7751m(long j, C0843sn c0843sn) {
        Object objM2456g;
        C0843sn c0843sn2;
        long j2;
        Unsafe unsafe;
        C0843sn c0843sn3 = AbstractC0988wj.f13927a;
        C0951vj c0951vj = C0951vj.f13397a;
        loop0: while (true) {
            objM2456g = dy0.m2456g(c0843sn, j, c0951vj);
            if (!zx0.m9297n(objM2456g)) {
                ee2 ee2VarM9295l = zx0.m9295l(objM2456g);
                while (true) {
                    f12826m.getClass();
                    Unsafe unsafe2 = AbstractC0310ef.f3478a;
                    long j3 = f12833t;
                    ee2 ee2Var = (ee2) unsafe2.getObjectVolatile(this, j3);
                    if (ee2Var.f3473e >= ee2VarM9295l.f3473e) {
                        break loop0;
                    }
                    if (!ee2VarM9295l.m2693o()) {
                        break;
                    }
                    do {
                        unsafe = AbstractC0310ef.f3478a;
                        if (unsafe.compareAndSwapObject(this, f12833t, ee2Var, ee2VarM9295l)) {
                            if (!ee2Var.m2689k()) {
                                break loop0;
                            }
                            ee2Var.m6349i();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j3) == ee2Var);
                    if (ee2VarM9295l.m2689k()) {
                        ee2VarM9295l.m6349i();
                    }
                }
            } else {
                break;
            }
        }
        if (zx0.m9297n(objM2456g)) {
            m7747i();
            if (c0843sn.f3473e * ((long) AbstractC0988wj.f13928b) < m7756r()) {
                c0843sn.m6343b();
                return null;
            }
        } else {
            C0843sn c0843sn4 = (C0843sn) zx0.m9295l(objM2456g);
            long j4 = c0843sn4.f3473e;
            if (m7760x() || j > f12823d.get(this) / ((long) AbstractC0988wj.f13928b)) {
                c0843sn2 = c0843sn4;
                break;
            }
            loop3: while (true) {
                f12827n.getClass();
                Unsafe unsafe3 = AbstractC0310ef.f3478a;
                long j5 = f12831r;
                ee2 ee2Var2 = (ee2) unsafe3.getObjectVolatile(this, j5);
                if (ee2Var2.f3473e >= j4 || !c0843sn4.m2693o()) {
                    c0843sn2 = c0843sn4;
                    break;
                }
                while (true) {
                    Unsafe unsafe4 = AbstractC0310ef.f3478a;
                    c0843sn2 = c0843sn4;
                    if (unsafe4.compareAndSwapObject(this, f12831r, ee2Var2, c0843sn4)) {
                        if (!ee2Var2.m2689k()) {
                            break loop3;
                        }
                        ee2Var2.m6349i();
                        break loop3;
                    }
                    if (unsafe4.getObjectVolatile(this, j5) != ee2Var2) {
                        break;
                    }
                    c0843sn4 = c0843sn2;
                }
                if (c0843sn2.m2689k()) {
                    c0843sn2.m6349i();
                }
                c0843sn4 = c0843sn2;
            }
            if (j4 <= j) {
                return c0843sn2;
            }
            long j6 = j4 * ((long) AbstractC0988wj.f13928b);
            do {
                j2 = f12822c.get(this);
                if (j2 >= j6) {
                    break;
                }
            } while (!f12822c.compareAndSet(this, j2, j6));
            if (j4 * ((long) AbstractC0988wj.f13928b) < m7756r()) {
                c0843sn2.m6343b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final C0843sn m7752n(long j, C0843sn c0843sn) throws ea0 {
        Object objM2456g;
        long j2;
        long j3;
        Unsafe unsafe;
        C0843sn c0843sn2 = AbstractC0988wj.f13927a;
        C0951vj c0951vj = C0951vj.f13397a;
        loop0: while (true) {
            objM2456g = dy0.m2456g(c0843sn, j, c0951vj);
            if (!zx0.m9297n(objM2456g)) {
                ee2 ee2VarM9295l = zx0.m9295l(objM2456g);
                while (true) {
                    f12825f.getClass();
                    Unsafe unsafe2 = AbstractC0310ef.f3478a;
                    long j4 = f12834u;
                    ee2 ee2Var = (ee2) unsafe2.getObjectVolatile(this, j4);
                    if (ee2Var.f3473e >= ee2VarM9295l.f3473e) {
                        break loop0;
                    }
                    if (!ee2VarM9295l.m2693o()) {
                        break;
                    }
                    do {
                        unsafe = AbstractC0310ef.f3478a;
                        if (unsafe.compareAndSwapObject(this, f12834u, ee2Var, ee2VarM9295l)) {
                            if (!ee2Var.m2689k()) {
                                break loop0;
                            }
                            ee2Var.m6349i();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j4) == ee2Var);
                    if (ee2VarM9295l.m2689k()) {
                        ee2VarM9295l.m6349i();
                    }
                }
            } else {
                break;
            }
        }
        boolean zM9297n = zx0.m9297n(objM2456g);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12822c;
        if (zM9297n) {
            m7747i();
            if (c0843sn.f3473e * ((long) AbstractC0988wj.f13928b) < atomicLongFieldUpdater.get(this)) {
                c0843sn.m6343b();
                return null;
            }
        } else {
            C0843sn c0843sn3 = (C0843sn) zx0.m9295l(objM2456g);
            long j5 = c0843sn3.f3473e;
            if (j5 <= j) {
                return c0843sn3;
            }
            long j6 = j5 * ((long) AbstractC0988wj.f13928b);
            do {
                j2 = f12821b.get(this);
                j3 = 1152921504606846975L & j2;
                if (j3 >= j6) {
                    break;
                }
            } while (!f12821b.compareAndSet(this, j2, j3 + (((long) ((int) (j2 >> 60))) << 60)));
            if (j5 * ((long) AbstractC0988wj.f13928b) < atomicLongFieldUpdater.get(this)) {
                c0843sn3.m6343b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final Throwable m7753o() {
        f12828o.getClass();
        return (Throwable) AbstractC0310ef.f3478a.getObjectVolatile(this, f12830q);
    }

    /* JADX INFO: renamed from: p */
    public final Throwable m7754p() {
        Throwable thM7753o = m7753o();
        return thM7753o == null ? new C0847sr("Channel was closed") : thM7753o;
    }

    /* JADX INFO: renamed from: q */
    public final Throwable m7755q() {
        Throwable thM7753o = m7753o();
        return thM7753o == null ? new C0885tr("Channel was closed") : thM7753o;
    }

    /* JADX INFO: renamed from: r */
    public final long m7756r() {
        return f12821b.get(this) & 1152921504606846975L;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m7757s() throws ea0 {
        while (true) {
            f12826m.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f12833t;
            C0843sn c0843snM7751m = (C0843sn) unsafe.getObjectVolatile(this, j);
            AtomicLongFieldUpdater atomicLongFieldUpdater = f12822c;
            long j2 = atomicLongFieldUpdater.get(this);
            if (m7756r() <= j2) {
                return false;
            }
            long j3 = AbstractC0988wj.f13928b;
            long j4 = j2 / j3;
            if (c0843snM7751m.f3473e == j4 || (c0843snM7751m = m7751m(j4, c0843snM7751m)) != null) {
                c0843snM7751m.m6343b();
                int i = (int) (j2 % j3);
                while (true) {
                    Object objM7322q = c0843snM7751m.m7322q(i);
                    if (objM7322q != null && objM7322q != AbstractC0988wj.f13931e) {
                        if (objM7322q != AbstractC0988wj.f13930d) {
                            if (objM7322q != AbstractC0988wj.f13936j && objM7322q != AbstractC0988wj.f13938l && objM7322q != AbstractC0988wj.f13935i && objM7322q != AbstractC0988wj.f13934h) {
                                if (objM7322q != AbstractC0988wj.f13933g) {
                                    if (objM7322q == AbstractC0988wj.f13932f || j2 != atomicLongFieldUpdater.get(this)) {
                                        break;
                                        break;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            break;
                            break;
                            break;
                            break;
                        }
                        return true;
                    }
                    if (c0843snM7751m.m7321p(i, objM7322q, AbstractC0988wj.f13934h)) {
                        m7749k();
                        break;
                    }
                }
                f12822c.compareAndSet(this, j2, j2 + 1);
            } else if (((C0843sn) unsafe.getObjectVolatile(this, j)).f3473e < j4) {
                return false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        int i;
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (f12821b.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f12835a + ',');
        sb.append("data=[");
        f12826m.getClass();
        Unsafe unsafe = AbstractC0310ef.f3478a;
        int i3 = 0;
        f12825f.getClass();
        Object objectVolatile = unsafe.getObjectVolatile(this, f12834u);
        int i4 = 1;
        f12827n.getClass();
        List listM5682E = AbstractC0654ns.m5682E(unsafe.getObjectVolatile(this, f12833t), objectVolatile, unsafe.getObjectVolatile(this, f12831r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM5682E) {
            if (((C0843sn) obj) != AbstractC0988wj.f13927a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            p41.m6411k();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((C0843sn) next).f3473e;
            do {
                Object next2 = it.next();
                long j2 = ((C0843sn) next2).f3473e;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        C0843sn c0843sn = (C0843sn) next;
        long j3 = f12822c.get(this);
        long jM7756r = m7756r();
        loop2: while (true) {
            int i5 = AbstractC0988wj.f13928b;
            int i6 = i3;
            while (i6 < i5) {
                i = i4;
                long j4 = (c0843sn.f3473e * ((long) AbstractC0988wj.f13928b)) + ((long) i6);
                if (j4 >= jM7756r && j4 >= j3) {
                    break loop2;
                }
                Object objM7322q = c0843sn.m7322q(i6);
                Object obj2 = c0843sn.f12060h.get(i6 * 2);
                if (objM7322q instanceof InterfaceC0391gm) {
                    string = (j4 >= j3 || j4 < jM7756r) ? (j4 >= jM7756r || j4 < j3) ? "cont" : "send" : "receive";
                } else if (objM7322q instanceof c13) {
                    string = "EB(" + objM7322q + ')';
                } else if (mb1.m5298b(objM7322q, AbstractC0988wj.f13932f) || mb1.m5298b(objM7322q, AbstractC0988wj.f13933g)) {
                    string = "resuming_sender";
                } else {
                    if (objM7322q != null && !objM7322q.equals(AbstractC0988wj.f13931e) && !objM7322q.equals(AbstractC0988wj.f13935i) && !objM7322q.equals(AbstractC0988wj.f13934h) && !objM7322q.equals(AbstractC0988wj.f13937k) && !objM7322q.equals(AbstractC0988wj.f13936j) && !objM7322q.equals(AbstractC0988wj.f13938l)) {
                        string = objM7322q.toString();
                    }
                    i6++;
                    i4 = i;
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
                i6++;
                i4 = i;
            }
            i = i4;
            c0843sn = (C0843sn) c0843sn.m6345d();
            if (c0843sn == null) {
                break;
            }
            i4 = i;
            i3 = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(sb.length() - i) == ',') {
            sb.deleteCharAt(sb.length() - i).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m7758u() {
        Object objectVolatile;
        C0914uj c0914uj;
        loop0: while (true) {
            f12829p.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f12832s;
            objectVolatile = unsafe.getObjectVolatile(this, j);
            ji3 ji3Var = objectVolatile == null ? AbstractC0988wj.f13943q : AbstractC0988wj.f13944r;
            while (true) {
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                c0914uj = this;
                if (unsafe2.compareAndSwapObject(c0914uj, f12832s, objectVolatile, ji3Var)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(c0914uj, j) != objectVolatile) {
                    break;
                } else {
                    this = c0914uj;
                }
            }
            this = c0914uj;
        }
        if (objectVolatile == null) {
            return;
        }
        lt2.m5162g(1, objectVolatile);
        ((vt0) objectVolatile).invoke(c0914uj.m7753o());
    }

    /* JADX INFO: renamed from: v */
    public final boolean m7759v(long j, boolean z) throws ea0 {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                m7746h(j & 1152921504606846975L);
                if (!z || !m7757s()) {
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException(hl0.m3740e(i, "unexpected close status: ").toString());
                }
                C0843sn c0843snM7746h = m7746h(j & 1152921504606846975L);
                Object objM2947s = null;
                loop0: do {
                    for (int i2 = AbstractC0988wj.f13928b - 1; -1 < i2; i2--) {
                        long j2 = (c0843snM7746h.f3473e * ((long) AbstractC0988wj.f13928b)) + ((long) i2);
                        while (true) {
                            Object objM7322q = c0843snM7746h.m7322q(i2);
                            if (objM7322q == AbstractC0988wj.f13935i) {
                                break loop0;
                            }
                            ji3 ji3Var = AbstractC0988wj.f13930d;
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f12822c;
                            if (objM7322q != ji3Var) {
                                if (objM7322q != AbstractC0988wj.f13931e && objM7322q != null) {
                                    if (!(objM7322q instanceof b13) && !(objM7322q instanceof c13)) {
                                        ji3 ji3Var2 = AbstractC0988wj.f13933g;
                                        if (objM7322q == ji3Var2 || objM7322q == AbstractC0988wj.f13932f) {
                                            break loop0;
                                        }
                                        if (objM7322q != ji3Var2) {
                                            break;
                                        }
                                    } else {
                                        if (j2 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        b13 b13Var = objM7322q instanceof c13 ? ((c13) objM7322q).f1535a : (b13) objM7322q;
                                        if (c0843snM7746h.m7321p(i2, objM7322q, AbstractC0988wj.f13938l)) {
                                            objM2947s = f40.m2947s(objM2947s, b13Var);
                                            c0843snM7746h.m7324s(i2, null);
                                            c0843snM7746h.m2692n();
                                            break;
                                        }
                                    }
                                } else {
                                    if (c0843snM7746h.m7321p(i2, objM7322q, AbstractC0988wj.f13938l)) {
                                        c0843snM7746h.m2692n();
                                        break;
                                    }
                                }
                            } else {
                                if (j2 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (c0843snM7746h.m7321p(i2, objM7322q, AbstractC0988wj.f13938l)) {
                                    c0843snM7746h.m7324s(i2, null);
                                    c0843snM7746h.m2692n();
                                    break;
                                }
                            }
                        }
                    }
                    c0843snM7746h = (C0843sn) c0843snM7746h.m6347f();
                } while (c0843snM7746h != null);
                if (objM2947s != null) {
                    if (objM2947s instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objM2947s;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            m7736B((b13) arrayList.get(size), false);
                        }
                    } else {
                        m7736B((b13) objM2947s, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public boolean mo7094w() {
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m7760x() {
        long j = f12823d.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: y */
    public final void m7761y(long j, C0843sn c0843sn) {
        C0914uj c0914uj;
        C0843sn c0843sn2;
        C0843sn c0843sn3;
        while (c0843sn.f3473e < j && (c0843sn3 = (C0843sn) c0843sn.m6345d()) != null) {
            c0843sn = c0843sn3;
        }
        while (true) {
            C0843sn c0843sn4 = c0843sn;
            while (c0843sn4.mo2688g() && (c0843sn2 = (C0843sn) c0843sn4.m6345d()) != null) {
                c0843sn4 = c0843sn2;
            }
            while (true) {
                f12827n.getClass();
                Unsafe unsafe = AbstractC0310ef.f3478a;
                long j2 = f12831r;
                ee2 ee2Var = (ee2) unsafe.getObjectVolatile(this, j2);
                if (ee2Var.f3473e >= c0843sn4.f3473e) {
                    return;
                }
                if (!c0843sn4.m2693o()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = AbstractC0310ef.f3478a;
                    c0914uj = this;
                    if (unsafe2.compareAndSwapObject(c0914uj, f12831r, ee2Var, c0843sn4)) {
                        if (ee2Var.m2689k()) {
                            ee2Var.m6349i();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(c0914uj, j2) != ee2Var) {
                        break;
                    } else {
                        this = c0914uj;
                    }
                }
                if (c0843sn4.m2689k()) {
                    c0843sn4.m6349i();
                }
                this = c0914uj;
            }
            c0843sn = c0843sn4;
        }
    }

    /* JADX INFO: renamed from: z */
    public final Object m7762z(InterfaceC0659nx interfaceC0659nx, Object obj) throws ea0 {
        C0464im c0464im = new C0464im(1, xx0.m8681j(interfaceC0659nx));
        c0464im.m4171t();
        c0464im.resumeWith(new e92(m7755q()));
        Object objM4169r = c0464im.m4169r();
        return objM4169r == EnumC0475iy.f5865a ? objM4169r : fu2.f4218a;
    }
}
