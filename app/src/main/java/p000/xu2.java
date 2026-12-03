package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class xu2 {

    /* JADX INFO: renamed from: a */
    public final Unsafe f14590a;

    public xu2(Unsafe unsafe) {
        this.f14590a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public final int m8649a(Class cls) {
        return this.f14590a.arrayBaseOffset(cls);
    }

    /* JADX INFO: renamed from: b */
    public final int m8650b(Class cls) {
        return this.f14590a.arrayIndexScale(cls);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo7595c(Object obj, long j);

    /* JADX INFO: renamed from: d */
    public abstract double mo7596d(Object obj, long j);

    /* JADX INFO: renamed from: e */
    public abstract float mo7597e(Object obj, long j);

    /* JADX INFO: renamed from: f */
    public final int m8651f(Object obj, long j) {
        return this.f14590a.getInt(obj, j);
    }

    /* JADX INFO: renamed from: g */
    public final long m8652g(Object obj, long j) {
        return this.f14590a.getLong(obj, j);
    }

    /* JADX INFO: renamed from: h */
    public final Object m8653h(Object obj, long j) {
        return this.f14590a.getObject(obj, j);
    }

    /* JADX INFO: renamed from: i */
    public final long m8654i(Field field) {
        return this.f14590a.objectFieldOffset(field);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo7598j(Object obj, long j, boolean z);

    /* JADX INFO: renamed from: k */
    public abstract void mo7599k(Object obj, long j, byte b);

    /* JADX INFO: renamed from: l */
    public abstract void mo7600l(Object obj, long j, double d);

    /* JADX INFO: renamed from: m */
    public abstract void mo7601m(Object obj, long j, float f);

    /* JADX INFO: renamed from: n */
    public final void m8655n(Object obj, long j, int i) {
        this.f14590a.putInt(obj, j, i);
    }

    /* JADX INFO: renamed from: o */
    public final void m8656o(Object obj, long j, long j2) {
        this.f14590a.putLong(obj, j, j2);
    }

    /* JADX INFO: renamed from: p */
    public final void m8657p(Object obj, long j, Object obj2) {
        this.f14590a.putObject(obj, j, obj2);
    }

    /* JADX INFO: renamed from: q */
    public boolean mo8044q() {
        Unsafe unsafe = this.f14590a;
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
            zu2.m9260a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: r */
    public abstract boolean mo7602r();
}
