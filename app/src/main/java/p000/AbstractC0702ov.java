package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: ov */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0702ov {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9964a = AtomicReferenceFieldUpdater.newUpdater(AbstractC0702ov.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9965b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ long f9966c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ long f9967d;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = AbstractC0310ef.f3478a;
        f9966c = unsafe.objectFieldOffset(AbstractC0702ov.class.getDeclaredField("_next$volatile"));
        f9965b = AtomicReferenceFieldUpdater.newUpdater(AbstractC0702ov.class, Object.class, "_prev$volatile");
        f9967d = unsafe.objectFieldOffset(AbstractC0702ov.class.getDeclaredField("_prev$volatile"));
    }

    public AbstractC0702ov(ee2 ee2Var) {
        this._prev$volatile = ee2Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m6343b() {
        f9965b.getClass();
        AbstractC0310ef.f3478a.putObjectVolatile(this, f9967d, (Object) null);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC0702ov m6344c() {
        AbstractC0702ov abstractC0702ovM6347f = m6347f();
        while (abstractC0702ovM6347f != null && abstractC0702ovM6347f.mo2688g()) {
            f9965b.getClass();
            abstractC0702ovM6347f = (AbstractC0702ov) AbstractC0310ef.f3478a.getObjectVolatile(abstractC0702ovM6347f, f9967d);
        }
        return abstractC0702ovM6347f;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC0702ov m6345d() {
        Object objM6346e = m6346e();
        if (objM6346e == dy0.f3232a) {
            return null;
        }
        return (AbstractC0702ov) objM6346e;
    }

    /* JADX INFO: renamed from: e */
    public final Object m6346e() {
        f9964a.getClass();
        return AbstractC0310ef.f3478a.getObjectVolatile(this, f9966c);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC0702ov m6347f() {
        f9965b.getClass();
        return (AbstractC0702ov) AbstractC0310ef.f3478a.getObjectVolatile(this, f9967d);
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo2688g();

    /* JADX INFO: renamed from: h */
    public final boolean m6348h() {
        ji3 ji3Var = dy0.f3232a;
        while (true) {
            f9964a.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f9966c;
            AbstractC0702ov abstractC0702ov = this;
            if (unsafe.compareAndSwapObject(abstractC0702ov, j, (Object) null, ji3Var)) {
                return true;
            }
            if (unsafe.getObjectVolatile(abstractC0702ov, j) != null) {
                return false;
            }
            this = abstractC0702ov;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6349i() {
        AbstractC0702ov abstractC0702ov;
        Unsafe unsafe;
        if (m6345d() == null) {
            return;
        }
        while (true) {
            AbstractC0702ov abstractC0702ovM6344c = m6344c();
            AbstractC0702ov abstractC0702ovM6345d = m6345d();
            abstractC0702ovM6345d.getClass();
            do {
                abstractC0702ov = abstractC0702ovM6345d;
                if (!abstractC0702ov.mo2688g()) {
                    break;
                } else {
                    abstractC0702ovM6345d = abstractC0702ov.m6345d();
                }
            } while (abstractC0702ovM6345d != null);
            while (true) {
                f9965b.getClass();
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                long j = f9967d;
                Object objectVolatile = unsafe2.getObjectVolatile(abstractC0702ov, j);
                AbstractC0702ov abstractC0702ov2 = ((AbstractC0702ov) objectVolatile) == null ? null : abstractC0702ovM6344c;
                while (true) {
                    unsafe = AbstractC0310ef.f3478a;
                    if (unsafe.compareAndSwapObject(abstractC0702ov, f9967d, objectVolatile, abstractC0702ov2)) {
                        break;
                    } else if (unsafe.getObjectVolatile(abstractC0702ov, j) != objectVolatile) {
                    }
                }
            }
            if (abstractC0702ovM6344c != null) {
                f9964a.getClass();
                unsafe.putObjectVolatile(abstractC0702ovM6344c, f9966c, abstractC0702ov);
            }
            if (!abstractC0702ov.mo2688g() || abstractC0702ov.m6345d() == null) {
                if (abstractC0702ovM6344c == null || !abstractC0702ovM6344c.mo2688g()) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m6350j(ee2 ee2Var) {
        while (true) {
            f9964a.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f9966c;
            AbstractC0702ov abstractC0702ov = this;
            ee2 ee2Var2 = ee2Var;
            if (unsafe.compareAndSwapObject(abstractC0702ov, j, (Object) null, ee2Var2)) {
                return true;
            }
            if (unsafe.getObjectVolatile(abstractC0702ov, j) != null) {
                return false;
            }
            this = abstractC0702ov;
            ee2Var = ee2Var2;
        }
    }
}
