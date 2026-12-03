package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class wu2 {

    /* JADX INFO: renamed from: a */
    public final Unsafe f14099a;

    public wu2(Unsafe unsafe) {
        this.f14099a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public final int m8348a(Class cls) {
        return this.f14099a.arrayBaseOffset(cls);
    }

    /* JADX INFO: renamed from: b */
    public final int m8349b(Class cls) {
        return this.f14099a.arrayIndexScale(cls);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo7354c(Object obj, long j);

    /* JADX INFO: renamed from: d */
    public abstract double mo7355d(Object obj, long j);

    /* JADX INFO: renamed from: e */
    public abstract float mo7356e(Object obj, long j);

    /* JADX INFO: renamed from: f */
    public final int m8350f(Object obj, long j) {
        return this.f14099a.getInt(obj, j);
    }

    /* JADX INFO: renamed from: g */
    public final long m8351g(Object obj, long j) {
        return this.f14099a.getLong(obj, j);
    }

    /* JADX INFO: renamed from: h */
    public final Object m8352h(Object obj, long j) {
        return this.f14099a.getObject(obj, j);
    }

    /* JADX INFO: renamed from: i */
    public final long m8353i(Field field) {
        return this.f14099a.objectFieldOffset(field);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo7357j(Object obj, long j, boolean z);

    /* JADX INFO: renamed from: k */
    public abstract void mo7358k(Object obj, long j, double d);

    /* JADX INFO: renamed from: l */
    public abstract void mo7359l(Object obj, long j, float f);

    /* JADX INFO: renamed from: m */
    public final void m8354m(Object obj, long j, int i) {
        this.f14099a.putInt(obj, j, i);
    }

    /* JADX INFO: renamed from: n */
    public final void m8355n(Object obj, long j, long j2) {
        this.f14099a.putLong(obj, j, j2);
    }

    /* JADX INFO: renamed from: o */
    public final void m8356o(Object obj, long j, Object obj2) {
        this.f14099a.putObject(obj, j, obj2);
    }

    /* JADX INFO: renamed from: p */
    public boolean mo7814p() {
        Unsafe unsafe = this.f14099a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            yu2.m8945a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    public abstract boolean mo7360q();
}
