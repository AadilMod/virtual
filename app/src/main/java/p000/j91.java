package p000;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class j91 implements y41 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6077b = AtomicIntegerFieldUpdater.newUpdater(j91.class, "_isCompleting$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6078c = AtomicReferenceFieldUpdater.newUpdater(j91.class, Object.class, "_rootCause$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6079d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ long f6080e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ long f6081f;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    /* JADX INFO: renamed from: a */
    public final ur1 f6082a;

    static {
        Unsafe unsafe = AbstractC0310ef.f3478a;
        f6081f = unsafe.objectFieldOffset(j91.class.getDeclaredField("_rootCause$volatile"));
        f6079d = AtomicReferenceFieldUpdater.newUpdater(j91.class, Object.class, "_exceptionsHolder$volatile");
        f6080e = unsafe.objectFieldOffset(j91.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public j91(ur1 ur1Var, Throwable th) {
        this.f6082a = ur1Var;
        this._rootCause$volatile = th;
    }

    /* JADX INFO: renamed from: a */
    public final void m4411a(Throwable th) {
        Throwable thM4413d = m4413d();
        if (thM4413d == null) {
            m4417h(th);
            return;
        }
        if (th == thM4413d) {
            return;
        }
        Object objM4412c = m4412c();
        if (objM4412c == null) {
            m4416g(th);
            return;
        }
        if (!(objM4412c instanceof Throwable)) {
            if (objM4412c instanceof ArrayList) {
                ((ArrayList) objM4412c).add(th);
                return;
            } else {
                p41.m6405d(objM4412c, "State is ");
                return;
            }
        }
        if (th == objM4412c) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(objM4412c);
        arrayList.add(th);
        m4416g(arrayList);
    }

    @Override // p000.y41
    /* JADX INFO: renamed from: b */
    public final ur1 mo1031b() {
        return this.f6082a;
    }

    /* JADX INFO: renamed from: c */
    public final Object m4412c() {
        f6079d.getClass();
        return AbstractC0310ef.f3478a.getObjectVolatile(this, f6080e);
    }

    /* JADX INFO: renamed from: d */
    public final Throwable m4413d() {
        f6078c.getClass();
        return (Throwable) AbstractC0310ef.f3478a.getObjectVolatile(this, f6081f);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4414e() {
        return m4413d() != null;
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList m4415f(Throwable th) {
        ArrayList arrayList;
        Object objM4412c = m4412c();
        if (objM4412c == null) {
            arrayList = new ArrayList(4);
        } else if (objM4412c instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objM4412c);
            arrayList = arrayList2;
        } else {
            if (!(objM4412c instanceof ArrayList)) {
                p41.m6405d(objM4412c, "State is ");
                return null;
            }
            arrayList = (ArrayList) objM4412c;
        }
        Throwable thM4413d = m4413d();
        if (thM4413d != null) {
            arrayList.add(0, thM4413d);
        }
        if (th != null && !th.equals(thM4413d)) {
            arrayList.add(th);
        }
        m4416g(dy0.f3237f);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final void m4416g(Object obj) {
        f6079d.getClass();
        AbstractC0310ef.f3478a.putObjectVolatile(this, f6080e, obj);
    }

    /* JADX INFO: renamed from: h */
    public final void m4417h(Throwable th) {
        f6078c.getClass();
        AbstractC0310ef.f3478a.putObjectVolatile(this, f6081f, th);
    }

    @Override // p000.y41
    public final boolean isActive() {
        return m4413d() == null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finishing[cancelling=");
        sb.append(m4414e());
        sb.append(", completing=");
        sb.append(f6077b.get(this) == 1);
        sb.append(", rootCause=");
        sb.append(m4413d());
        sb.append(", exceptions=");
        sb.append(m4412c());
        sb.append(", list=");
        sb.append(this.f6082a);
        sb.append(']');
        return sb.toString();
    }
}
