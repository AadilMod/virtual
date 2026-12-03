package p000;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class pe3 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f10295a;

    /* JADX INFO: renamed from: b */
    public static final Class f10296b;

    /* JADX INFO: renamed from: c */
    public static final oe3 f10297c;

    /* JADX INFO: renamed from: d */
    public static final boolean f10298d;

    /* JADX INFO: renamed from: e */
    public static final boolean f10299e;

    static {
        boolean z;
        oe3 oe3Var;
        Unsafe unsafeM6460e = m6460e();
        f10295a = unsafeM6460e;
        int i = dd3.f2952a;
        f10296b = Memory.class;
        Class cls = Long.TYPE;
        boolean zM6468m = m6468m(cls);
        Class cls2 = Integer.TYPE;
        boolean zM6468m2 = m6468m(cls2);
        oe3 me3Var = null;
        if (unsafeM6460e != null) {
            if (zM6468m) {
                me3Var = new ne3(unsafeM6460e);
            } else if (zM6468m2) {
                me3Var = new me3(unsafeM6460e);
            }
        }
        f10297c = me3Var;
        if (me3Var != null) {
            try {
                Class<?> cls3 = ((Unsafe) me3Var.f8967a).getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                m6471p();
            } catch (Throwable th) {
                Logger.getLogger(pe3.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
            }
        }
        oe3 oe3Var2 = f10297c;
        if (oe3Var2 == null) {
            z = false;
        } else {
            try {
                Class<?> cls4 = ((Unsafe) oe3Var2.f8967a).getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z = true;
            } catch (Throwable th2) {
                Logger.getLogger(pe3.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                z = false;
            }
        }
        f10298d = z;
        m6469n(byte[].class);
        m6469n(boolean[].class);
        m6470o(boolean[].class);
        m6469n(int[].class);
        m6470o(int[].class);
        m6469n(long[].class);
        m6470o(long[].class);
        m6469n(float[].class);
        m6470o(float[].class);
        m6469n(double[].class);
        m6470o(double[].class);
        m6469n(Object[].class);
        m6470o(Object[].class);
        Field fieldM6471p = m6471p();
        if (fieldM6471p != null && (oe3Var = f10297c) != null) {
            ((Unsafe) oe3Var.f8967a).objectFieldOffset(fieldM6471p);
        }
        f10299e = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static int m6456a(Object obj, long j) {
        return ((Unsafe) f10297c.f8967a).getInt(obj, j);
    }

    /* JADX INFO: renamed from: b */
    public static long m6457b(Object obj, long j) {
        return ((Unsafe) f10297c.f8967a).getLong(obj, j);
    }

    /* JADX INFO: renamed from: c */
    public static Object m6458c(Class cls) {
        try {
            return f10295a.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Object m6459d(Object obj, long j) {
        return ((Unsafe) f10297c.f8967a).getObject(obj, j);
    }

    /* JADX INFO: renamed from: e */
    public static Unsafe m6460e() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new le3());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(pe3.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m6461f(Object obj, long j, boolean z) {
        Unsafe unsafe = (Unsafe) f10297c.f8967a;
        long j2 = (-4) & j;
        int i = unsafe.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j2, ((z ? 1 : 0) << i2) | ((~(255 << i2)) & i));
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m6462g(Object obj, long j, boolean z) {
        Unsafe unsafe = (Unsafe) f10297c.f8967a;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j2, ((z ? 1 : 0) << i) | ((~(255 << i)) & unsafe.getInt(obj, j2)));
    }

    /* JADX INFO: renamed from: h */
    public static void m6463h(Object obj, long j, int i) {
        ((Unsafe) f10297c.f8967a).putInt(obj, j, i);
    }

    /* JADX INFO: renamed from: i */
    public static void m6464i(Object obj, long j, long j2) {
        ((Unsafe) f10297c.f8967a).putLong(obj, j, j2);
    }

    /* JADX INFO: renamed from: j */
    public static void m6465j(Object obj, long j, Object obj2) {
        ((Unsafe) f10297c.f8967a).putObject(obj, j, obj2);
    }

    /* JADX INFO: renamed from: k */
    public static /* bridge */ /* synthetic */ boolean m6466k(Object obj, long j) {
        return ((byte) ((((Unsafe) f10297c.f8967a).getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: l */
    public static /* bridge */ /* synthetic */ boolean m6467l(Object obj, long j) {
        return ((byte) ((((Unsafe) f10297c.f8967a).getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m6468m(Class cls) {
        int i = dd3.f2952a;
        try {
            Class cls2 = f10296b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m6469n(Class cls) {
        if (f10298d) {
            ((Unsafe) f10297c.f8967a).arrayBaseOffset(cls);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m6470o(Class cls) {
        if (f10298d) {
            ((Unsafe) f10297c.f8967a).arrayIndexScale(cls);
        }
    }

    /* JADX INFO: renamed from: p */
    public static Field m6471p() {
        Field declaredField;
        Field declaredField2;
        int i = dd3.f2952a;
        try {
            declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused) {
            declaredField = null;
        }
        if (declaredField != null) {
            return declaredField;
        }
        try {
            declaredField2 = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField2 = null;
        }
        if (declaredField2 == null || declaredField2.getType() != Long.TYPE) {
            return null;
        }
        return declaredField2;
    }
}
