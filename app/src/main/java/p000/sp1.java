package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class sp1 extends le2 implements qp1 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f12087i = AtomicReferenceFieldUpdater.newUpdater(sp1.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ long f12088j = AbstractC0310ef.f3478a.objectFieldOffset(sp1.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile = r43.f11361b;

    /* JADX INFO: renamed from: d */
    public final Object m7340d(AbstractC0704ox abstractC0704ox) {
        boolean zM7341e = m7341e();
        fu2 fu2Var = fu2.f4218a;
        if (!zM7341e) {
            C0464im c0464imM2461l = dy0.m2461l(xx0.m8681j(abstractC0704ox));
            try {
                rp1 rp1Var = new rp1(this, c0464imM2461l);
                while (true) {
                    int andDecrement = le2.f7211f.getAndDecrement(this);
                    if (andDecrement <= 1) {
                        if (andDecrement > 0) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12087i;
                            sp1 sp1Var = rp1Var.f11631b;
                            atomicReferenceFieldUpdater.set(sp1Var, null);
                            C0464im c0464im = rp1Var.f11630a;
                            c0464im.m4159C(fu2Var, c0464im.f4887c, new C0428hm(new C0782r(12, sp1Var, rp1Var), 0));
                            break;
                        }
                        if (m5032a(rp1Var)) {
                            break;
                        }
                    }
                }
                Object objM4169r = c0464imM2461l.m4169r();
                EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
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
        }
        return fu2Var;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7341e() {
        int iM7342f = m7342f();
        if (iM7342f == 0) {
            return true;
        }
        if (iM7342f == 1) {
            return false;
        }
        if (iM7342f == 2) {
            throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
        }
        C0933v1.m7860g("unexpected");
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m7342f() {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = le2.f7211f;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 > 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
            } else {
                if (i2 <= 0) {
                    return 1;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    f12087i.getClass();
                    AbstractC0310ef.f3478a.putObjectVolatile(this, f12088j, (Object) null);
                    return 0;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7343g(Object obj) {
        while (Math.max(le2.f7211f.get(this), 0) == 0) {
            f12087i.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f12088j;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            ji3 ji3Var = r43.f11361b;
            if (objectVolatile != ji3Var) {
                if (objectVolatile != obj && obj != null) {
                    p41.m6409i("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    Unsafe unsafe2 = AbstractC0310ef.f3478a;
                    sp1 sp1Var = this;
                    if (unsafe2.compareAndSwapObject(sp1Var, f12088j, objectVolatile, ji3Var)) {
                        sp1Var.m5033b();
                        return;
                    } else {
                        if (unsafe2.getObjectVolatile(sp1Var, j) != objectVolatile) {
                            this = sp1Var;
                            break;
                        }
                        this = sp1Var;
                    }
                }
            }
        }
        C0933v1.m7860g("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(f40.m2937l(this));
        sb.append("[isLocked=");
        sb.append(Math.max(le2.f7211f.get(this), 0) == 0);
        sb.append(",owner=");
        f12087i.getClass();
        sb.append(AbstractC0310ef.f3478a.getObjectVolatile(this, f12088j));
        sb.append(']');
        return sb.toString();
    }
}
