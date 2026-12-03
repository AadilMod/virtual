package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public class le2 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7207b = AtomicReferenceFieldUpdater.newUpdater(le2.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicLongFieldUpdater f7208c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7209d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f7210e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7211f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ long f7212g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ long f7213h;
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a */
    public final C0428hm f7214a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = AbstractC0310ef.f3478a;
        f7212g = unsafe.objectFieldOffset(le2.class.getDeclaredField("head$volatile"));
        f7208c = AtomicLongFieldUpdater.newUpdater(le2.class, "deqIdx$volatile");
        f7209d = AtomicReferenceFieldUpdater.newUpdater(le2.class, Object.class, "tail$volatile");
        f7213h = unsafe.objectFieldOffset(le2.class.getDeclaredField("tail$volatile"));
        f7210e = AtomicLongFieldUpdater.newUpdater(le2.class, "enqIdx$volatile");
        f7211f = AtomicIntegerFieldUpdater.newUpdater(le2.class, "_availablePermits$volatile");
    }

    public le2() {
        ne2 ne2Var = new ne2(0L, null, 2);
        this.head$volatile = ne2Var;
        this.tail$volatile = ne2Var;
        this._availablePermits$volatile = 1;
        this.f7214a = new C0428hm(this, 2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5032a(rp1 rp1Var) throws ea0 {
        Object objM2456g;
        Unsafe unsafe;
        le2 le2Var = this;
        f7209d.getClass();
        Unsafe unsafe2 = AbstractC0310ef.f3478a;
        long j = f7213h;
        ne2 ne2Var = (ne2) unsafe2.getObjectVolatile(le2Var, j);
        long andIncrement = f7210e.getAndIncrement(le2Var);
        je2 je2Var = je2.f6165a;
        long j2 = andIncrement / ((long) me2.f7747f);
        loop0: while (true) {
            objM2456g = dy0.m2456g(ne2Var, j2, je2Var);
            if (zx0.m9297n(objM2456g)) {
                break;
            }
            ee2 ee2VarM9295l = zx0.m9295l(objM2456g);
            while (true) {
                ee2 ee2Var = (ee2) AbstractC0310ef.f3478a.getObjectVolatile(le2Var, j);
                if (ee2Var.f3473e >= ee2VarM9295l.f3473e) {
                    break loop0;
                }
                if (!ee2VarM9295l.m2693o()) {
                    break;
                }
                do {
                    unsafe = AbstractC0310ef.f3478a;
                    le2Var = this;
                    if (unsafe.compareAndSwapObject(le2Var, f7213h, ee2Var, ee2VarM9295l)) {
                        if (!ee2Var.m2689k()) {
                            break loop0;
                        }
                        ee2Var.m6349i();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(le2Var, j) == ee2Var);
                if (ee2VarM9295l.m2689k()) {
                    ee2VarM9295l.m6349i();
                }
            }
            le2Var = this;
        }
        ne2 ne2Var2 = (ne2) zx0.m9295l(objM2456g);
        AtomicReferenceArray atomicReferenceArray = ne2Var2.f8412g;
        int i = (int) (andIncrement % ((long) me2.f7747f));
        while (!atomicReferenceArray.compareAndSet(i, null, rp1Var)) {
            if (atomicReferenceArray.get(i) != null) {
                ji3 ji3Var = me2.f7743b;
                ji3 ji3Var2 = me2.f7744c;
                do {
                    int i2 = 0;
                    if (atomicReferenceArray.compareAndSet(i, ji3Var, ji3Var2)) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = sp1.f12087i;
                        sp1 sp1Var = rp1Var.f11631b;
                        atomicReferenceFieldUpdater.set(sp1Var, null);
                        C0464im c0464im = rp1Var.f11630a;
                        C0782r c0782r = new C0782r(12, sp1Var, rp1Var);
                        c0464im.m4159C(fu2.f4218a, c0464im.f4887c, new C0428hm(c0782r, i2));
                        return true;
                    }
                } while (atomicReferenceArray.get(i) == ji3Var);
                return false;
            }
        }
        rp1Var.mo845a(ne2Var2, i);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m5033b() {
        int i;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7211f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            if (andIncrement >= 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m5034c());
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5034c() {
        Object objM2456g;
        Unsafe unsafe;
        f7207b.getClass();
        Unsafe unsafe2 = AbstractC0310ef.f3478a;
        long j = f7212g;
        ne2 ne2Var = (ne2) unsafe2.getObjectVolatile(this, j);
        long andIncrement = f7208c.getAndIncrement(this);
        long j2 = andIncrement / ((long) me2.f7747f);
        ke2 ke2Var = ke2.f6752a;
        loop0: while (true) {
            objM2456g = dy0.m2456g(ne2Var, j2, ke2Var);
            if (zx0.m9297n(objM2456g)) {
                break;
            }
            ee2 ee2VarM9295l = zx0.m9295l(objM2456g);
            while (true) {
                ee2 ee2Var = (ee2) AbstractC0310ef.f3478a.getObjectVolatile(this, j);
                if (ee2Var.f3473e >= ee2VarM9295l.f3473e) {
                    break loop0;
                }
                if (!ee2VarM9295l.m2693o()) {
                    break;
                }
                do {
                    unsafe = AbstractC0310ef.f3478a;
                    if (unsafe.compareAndSwapObject(this, f7212g, ee2Var, ee2VarM9295l)) {
                        if (!ee2Var.m2689k()) {
                            break loop0;
                        }
                        ee2Var.m6349i();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(this, j) == ee2Var);
                if (ee2VarM9295l.m2689k()) {
                    ee2VarM9295l.m6349i();
                }
            }
        }
        ne2 ne2Var2 = (ne2) zx0.m9295l(objM2456g);
        AtomicReferenceArray atomicReferenceArray = ne2Var2.f8412g;
        ne2Var2.m6343b();
        boolean z = false;
        if (ne2Var2.f3473e <= j2) {
            int i = (int) (andIncrement % ((long) me2.f7747f));
            Object andSet = atomicReferenceArray.getAndSet(i, me2.f7743b);
            if (andSet == null) {
                int i2 = me2.f7742a;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (atomicReferenceArray.get(i) == me2.f7744c) {
                        return true;
                    }
                }
                ji3 ji3Var = me2.f7743b;
                ji3 ji3Var2 = me2.f7745d;
                while (!atomicReferenceArray.compareAndSet(i, ji3Var, ji3Var2)) {
                    if (atomicReferenceArray.get(i) != ji3Var) {
                        return !z;
                    }
                }
                z = true;
                return !z;
            }
            if (andSet != me2.f7746e) {
                if (!(andSet instanceof InterfaceC0391gm)) {
                    p41.m6405d(andSet, "unexpected: ");
                    return false;
                }
                InterfaceC0391gm interfaceC0391gm = (InterfaceC0391gm) andSet;
                ji3 ji3VarMo3423c = interfaceC0391gm.mo3423c(fu2.f4218a, this.f7214a);
                if (ji3VarMo3423c != null) {
                    interfaceC0391gm.mo3424e(ji3VarMo3423c);
                    return true;
                }
            }
        }
        return false;
    }
}
