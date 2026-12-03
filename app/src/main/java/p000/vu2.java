package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class vu2 extends xu2 {
    @Override // p000.xu2
    /* JADX INFO: renamed from: c */
    public final boolean mo7595c(Object obj, long j) {
        return this.f14590a.getBoolean(obj, j);
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: d */
    public final double mo7596d(Object obj, long j) {
        return this.f14590a.getDouble(obj, j);
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: e */
    public final float mo7597e(Object obj, long j) {
        return this.f14590a.getFloat(obj, j);
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: j */
    public final void mo7598j(Object obj, long j, boolean z) {
        this.f14590a.putBoolean(obj, j, z);
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: k */
    public final void mo7599k(Object obj, long j, byte b) {
        this.f14590a.putByte(obj, j, b);
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: l */
    public final void mo7600l(Object obj, long j, double d) {
        this.f14590a.putDouble(obj, j, d);
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: m */
    public final void mo7601m(Object obj, long j, float f) {
        this.f14590a.putFloat(obj, j, f);
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: q */
    public final boolean mo8044q() {
        if (!super.mo8044q()) {
            return false;
        }
        try {
            Class<?> cls = this.f14590a.getClass();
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
            zu2.m9260a(th);
            return false;
        }
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: r */
    public final boolean mo7602r() {
        Unsafe unsafe = this.f14590a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (zu2.m9266g() != null) {
                    try {
                        Class<?> cls3 = this.f14590a.getClass();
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
                        zu2.m9260a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                zu2.m9260a(th2);
            }
        }
        return false;
    }
}
