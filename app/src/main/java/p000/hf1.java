package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public class hf1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4950a = AtomicReferenceFieldUpdater.newUpdater(hf1.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4951b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4952c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ long f4953d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ long f4954e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ long f4955f;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = AbstractC0310ef.f3478a;
        f4953d = unsafe.objectFieldOffset(hf1.class.getDeclaredField("_next$volatile"));
        f4951b = AtomicReferenceFieldUpdater.newUpdater(hf1.class, Object.class, "_prev$volatile");
        f4954e = unsafe.objectFieldOffset(hf1.class.getDeclaredField("_prev$volatile"));
        f4952c = AtomicReferenceFieldUpdater.newUpdater(hf1.class, Object.class, "_removedRef$volatile");
        f4955f = unsafe.objectFieldOffset(hf1.class.getDeclaredField("_removedRef$volatile"));
    }

    /* JADX INFO: renamed from: h */
    public static hf1 m3690h(hf1 hf1Var) {
        while (hf1Var.mo3699m()) {
            f4951b.getClass();
            hf1Var = (hf1) AbstractC0310ef.f3478a.getObjectVolatile(hf1Var, f4954e);
        }
        return hf1Var;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3691d(hf1 hf1Var, int i) {
        hf1 hf1VarM3698l;
        do {
            hf1VarM3698l = m3698l();
            if (hf1VarM3698l instanceof md1) {
                return (((md1) hf1VarM3698l).f7729m & i) == 0 && hf1VarM3698l.m3691d(hf1Var, i);
            }
        } while (!hf1VarM3698l.m3692e(hf1Var, this));
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3692e(hf1 hf1Var, hf1 hf1Var2) {
        f4951b.getClass();
        Unsafe unsafe = AbstractC0310ef.f3478a;
        unsafe.putObjectVolatile(hf1Var, f4954e, this);
        f4950a.getClass();
        long j = f4953d;
        unsafe.putObjectVolatile(hf1Var, j, hf1Var2);
        while (true) {
            Unsafe unsafe2 = AbstractC0310ef.f3478a;
            hf1 hf1Var3 = this;
            hf1 hf1Var4 = hf1Var;
            hf1 hf1Var5 = hf1Var2;
            if (unsafe2.compareAndSwapObject(hf1Var3, f4953d, hf1Var5, hf1Var4)) {
                hf1Var4.m3695i(hf1Var5);
                return true;
            }
            if (unsafe2.getObjectVolatile(hf1Var3, j) != hf1Var5) {
                return false;
            }
            this = hf1Var3;
            hf1Var2 = hf1Var5;
            hf1Var = hf1Var4;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3693f(ur1 ur1Var) {
        hf1 hf1Var;
        ur1 ur1Var2;
        f4951b.getClass();
        Unsafe unsafe = AbstractC0310ef.f3478a;
        unsafe.putObjectVolatile(ur1Var, f4954e, this);
        f4950a.getClass();
        long j = f4953d;
        unsafe.putObjectVolatile(ur1Var, j, this);
        while (this.m3696j() == this) {
            while (true) {
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                hf1Var = this;
                ur1Var2 = ur1Var;
                if (unsafe2.compareAndSwapObject(hf1Var, f4953d, this, ur1Var2)) {
                    ur1Var2.m3695i(hf1Var);
                    return;
                } else {
                    if (unsafe2.getObjectVolatile(hf1Var, j) != hf1Var) {
                        break;
                    }
                    this = hf1Var;
                    ur1Var = ur1Var2;
                }
            }
            this = hf1Var;
            ur1Var = ur1Var2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final hf1 m3694g() {
        while (true) {
            f4951b.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f4954e;
            hf1 hf1Var = (hf1) unsafe.getObjectVolatile(this, j);
            hf1 hf1Var2 = null;
            hf1 hf1Var3 = hf1Var;
            while (true) {
                f4950a.getClass();
                if (hf1Var3 == null) {
                    qm0.m6792b();
                    return null;
                }
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                long j2 = f4953d;
                Object objectVolatile = unsafe2.getObjectVolatile(hf1Var3, j2);
                if (objectVolatile == this) {
                    if (hf1Var != hf1Var3) {
                        while (true) {
                            Unsafe unsafe3 = AbstractC0310ef.f3478a;
                            hf1 hf1Var4 = this;
                            boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(hf1Var4, f4954e, hf1Var, hf1Var3);
                            hf1 hf1Var5 = hf1Var;
                            this = hf1Var4;
                            if (!zCompareAndSwapObject) {
                                if (unsafe3.getObjectVolatile(this, j) != hf1Var5) {
                                    break;
                                }
                                this = this;
                                hf1Var = hf1Var5;
                            }
                        }
                    }
                    return hf1Var3;
                }
                hf1Var = hf1Var;
                this = this;
                if (this.mo3699m()) {
                    return null;
                }
                if (!(objectVolatile instanceof e72)) {
                    objectVolatile.getClass();
                    hf1Var2 = hf1Var3;
                    hf1Var3 = (hf1) objectVolatile;
                } else if (hf1Var2 != null) {
                    hf1 hf1Var6 = ((e72) objectVolatile).f3372a;
                    while (true) {
                        hf1 hf1Var7 = hf1Var3;
                        Unsafe unsafe4 = AbstractC0310ef.f3478a;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(hf1Var2, f4953d, hf1Var7, hf1Var6);
                        hf1Var3 = hf1Var7;
                        if (zCompareAndSwapObject2) {
                            hf1Var3 = hf1Var2;
                            hf1Var2 = null;
                            break;
                        }
                        if (unsafe4.getObjectVolatile(hf1Var2, j2) != hf1Var3) {
                            break;
                        }
                    }
                } else {
                    if (hf1Var3 == null) {
                        qm0.m6792b();
                        return null;
                    }
                    hf1Var3 = (hf1) unsafe2.getObjectVolatile(hf1Var3, j);
                }
            }
            this = this;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3695i(hf1 hf1Var) {
        hf1 hf1Var2;
        while (true) {
            f4951b.getClass();
            if (hf1Var == null) {
                qm0.m6792b();
                return;
            }
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f4954e;
            hf1 hf1Var3 = (hf1) unsafe.getObjectVolatile(hf1Var, j);
            if (this.m3696j() != hf1Var) {
                return;
            }
            while (true) {
                if (hf1Var == null) {
                    qm0.m6792b();
                    return;
                }
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                hf1Var2 = this;
                hf1 hf1Var4 = hf1Var;
                if (unsafe2.compareAndSwapObject(hf1Var4, f4954e, hf1Var3, hf1Var2)) {
                    if (hf1Var2.mo3699m()) {
                        hf1Var4.m3694g();
                        return;
                    }
                    return;
                } else {
                    if (hf1Var4 == null) {
                        qm0.m6792b();
                        return;
                    }
                    hf1Var = hf1Var4;
                    if (unsafe2.getObjectVolatile(hf1Var4, j) != hf1Var3) {
                        break;
                    } else {
                        this = hf1Var2;
                    }
                }
            }
            this = hf1Var2;
        }
    }

    /* JADX INFO: renamed from: j */
    public final Object m3696j() {
        f4950a.getClass();
        return AbstractC0310ef.f3478a.getObjectVolatile(this, f4953d);
    }

    /* JADX INFO: renamed from: k */
    public final hf1 m3697k() {
        Object objM3696j = m3696j();
        e72 e72Var = objM3696j instanceof e72 ? (e72) objM3696j : null;
        if (e72Var != null) {
            return e72Var.f3372a;
        }
        objM3696j.getClass();
        return (hf1) objM3696j;
    }

    /* JADX INFO: renamed from: l */
    public final hf1 m3698l() {
        hf1 hf1VarM3694g = m3694g();
        if (hf1VarM3694g != null) {
            return hf1VarM3694g;
        }
        f4951b.getClass();
        return m3690h((hf1) AbstractC0310ef.f3478a.getObjectVolatile(this, f4954e));
    }

    /* JADX INFO: renamed from: m */
    public boolean mo3699m() {
        return m3696j() instanceof e72;
    }

    /* JADX INFO: renamed from: n */
    public final hf1 m3700n() {
        hf1 hf1Var;
        while (true) {
            Object objM3696j = this.m3696j();
            if (objM3696j instanceof e72) {
                return ((e72) objM3696j).f3372a;
            }
            if (objM3696j == this) {
                return (hf1) objM3696j;
            }
            objM3696j.getClass();
            hf1 hf1Var2 = (hf1) objM3696j;
            e72 e72VarM3701o = hf1Var2.m3701o();
            while (true) {
                f4950a.getClass();
                Unsafe unsafe = AbstractC0310ef.f3478a;
                long j = f4953d;
                hf1Var = this;
                if (unsafe.compareAndSwapObject(hf1Var, j, objM3696j, e72VarM3701o)) {
                    hf1Var2.m3694g();
                    return null;
                }
                if (unsafe.getObjectVolatile(hf1Var, j) != objM3696j) {
                    break;
                }
                this = hf1Var;
            }
            this = hf1Var;
        }
    }

    /* JADX INFO: renamed from: o */
    public final e72 m3701o() {
        f4952c.getClass();
        Unsafe unsafe = AbstractC0310ef.f3478a;
        long j = f4955f;
        e72 e72Var = (e72) unsafe.getObjectVolatile(this, j);
        if (e72Var != null) {
            return e72Var;
        }
        e72 e72Var2 = new e72(this);
        unsafe.putObjectVolatile(this, j, e72Var2);
        return e72Var2;
    }

    public String toString() {
        return new gf1(this, f40.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + f40.m2937l(this);
    }
}
