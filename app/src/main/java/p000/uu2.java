package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class uu2 extends wu2 {
    @Override // p000.wu2
    /* JADX INFO: renamed from: c */
    public final boolean mo7354c(Object obj, long j) {
        return this.f14099a.getBoolean(obj, j);
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: d */
    public final double mo7355d(Object obj, long j) {
        return this.f14099a.getDouble(obj, j);
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: e */
    public final float mo7356e(Object obj, long j) {
        return this.f14099a.getFloat(obj, j);
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: j */
    public final void mo7357j(Object obj, long j, boolean z) {
        this.f14099a.putBoolean(obj, j, z);
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: k */
    public final void mo7358k(Object obj, long j, double d) {
        this.f14099a.putDouble(obj, j, d);
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: l */
    public final void mo7359l(Object obj, long j, float f) {
        this.f14099a.putFloat(obj, j, f);
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: p */
    public final boolean mo7814p() {
        if (!super.mo7814p()) {
            return false;
        }
        try {
            Class<?> cls = this.f14099a.getClass();
            Class cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            yu2.m8945a(th);
            return false;
        }
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: q */
    public final boolean mo7360q() {
        Unsafe unsafe = this.f14099a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (yu2.m8953i() != null) {
                    try {
                        Class<?> cls3 = this.f14099a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        yu2.m8945a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                yu2.m8945a(th2);
            }
        }
        return false;
    }
}
