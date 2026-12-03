package p000;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class yu2 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f15132a;

    /* JADX INFO: renamed from: b */
    public static final Class f15133b;

    /* JADX INFO: renamed from: c */
    public static final wu2 f15134c;

    /* JADX INFO: renamed from: d */
    public static final boolean f15135d;

    /* JADX INFO: renamed from: e */
    public static final boolean f15136e;

    static {
        Unsafe unsafeM8955k = m8955k();
        f15132a = unsafeM8955k;
        f15133b = AbstractC1010x4.f14227a;
        boolean zM8954j = m8954j(Long.TYPE);
        boolean zM8954j2 = m8954j(Integer.TYPE);
        char c = 1;
        int i = 0;
        wu2 uu2Var = null;
        if (unsafeM8955k != null) {
            if (!AbstractC1010x4.m8471a()) {
                uu2Var = new uu2(unsafeM8955k);
            } else if (zM8954j) {
                uu2Var = new su2(unsafeM8955k, c == true ? 1 : 0);
            } else if (zM8954j2) {
                uu2Var = new su2(unsafeM8955k, i);
            }
        }
        f15134c = uu2Var;
        if (uu2Var != null) {
            uu2Var.mo7360q();
        }
        f15135d = uu2Var == null ? false : uu2Var.mo7814p();
        m8951g(byte[].class);
        m8951g(boolean[].class);
        m8952h(boolean[].class);
        m8951g(int[].class);
        m8952h(int[].class);
        m8951g(long[].class);
        m8952h(long[].class);
        m8951g(float[].class);
        m8952h(float[].class);
        m8951g(double[].class);
        m8952h(double[].class);
        m8951g(Object[].class);
        m8952h(Object[].class);
        Field fieldM8953i = m8953i();
        if (fieldM8953i != null && uu2Var != null) {
            uu2Var.m8353i(fieldM8953i);
        }
        f15136e = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m8945a(Throwable th) {
        Logger.getLogger(yu2.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8946b(Object obj, long j) {
        return ((byte) ((f15134c.m8350f(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8947c(Object obj, long j) {
        return ((byte) ((f15134c.m8350f(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static void m8948d(Object obj, long j, boolean z) {
        byte b = z ? (byte) 1 : (byte) 0;
        long j2 = (-4) & j;
        int iM8350f = f15134c.m8350f(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        m8956l(obj, j2, ((255 & b) << i) | (iM8350f & (~(255 << i))));
    }

    /* JADX INFO: renamed from: e */
    public static void m8949e(Object obj, long j, boolean z) {
        byte b = z ? (byte) 1 : (byte) 0;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m8956l(obj, j2, ((255 & b) << i) | (f15134c.m8350f(obj, j2) & (~(255 << i))));
    }

    /* JADX INFO: renamed from: f */
    public static Object m8950f(Class cls) {
        try {
            return f15132a.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m8951g(Class cls) {
        if (f15135d) {
            return f15134c.m8348a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static void m8952h(Class cls) {
        if (f15135d) {
            f15134c.m8349b(cls);
        }
    }

    /* JADX INFO: renamed from: i */
    public static Field m8953i() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC1010x4.m8471a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m8954j(Class cls) {
        if (!AbstractC1010x4.m8471a()) {
            return false;
        }
        try {
            Class cls2 = f15133b;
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

    /* JADX INFO: renamed from: k */
    public static Unsafe m8955k() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new qu2());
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
            Logger.getLogger(yu2.class.getName()).log(Level.WARNING, "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m8956l(Object obj, long j, int i) {
        f15134c.m8354m(obj, j, i);
    }

    /* JADX INFO: renamed from: m */
    public static void m8957m(Object obj, long j, long j2) {
        f15134c.m8355n(obj, j, j2);
    }

    /* JADX INFO: renamed from: n */
    public static void m8958n(Object obj, long j, Object obj2) {
        f15134c.m8356o(obj, j, obj2);
    }
}
