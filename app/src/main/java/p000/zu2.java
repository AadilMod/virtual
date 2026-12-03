package p000;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class zu2 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f15741a;

    /* JADX INFO: renamed from: b */
    public static final Class f15742b;

    /* JADX INFO: renamed from: c */
    public static final xu2 f15743c;

    /* JADX INFO: renamed from: d */
    public static final boolean f15744d;

    /* JADX INFO: renamed from: e */
    public static final boolean f15745e;

    /* JADX INFO: renamed from: f */
    public static final long f15746f;

    /* JADX INFO: renamed from: g */
    public static final boolean f15747g;

    static {
        Unsafe unsafeM9268i = m9268i();
        f15741a = unsafeM9268i;
        f15742b = AbstractC1047y4.f14712a;
        boolean zM9267h = m9267h(Long.TYPE);
        boolean zM9267h2 = m9267h(Integer.TYPE);
        char c = 1;
        int i = 0;
        xu2 vu2Var = null;
        if (unsafeM9268i != null) {
            if (!AbstractC1047y4.m8733a()) {
                vu2Var = new vu2(unsafeM9268i);
            } else if (zM9267h) {
                vu2Var = new tu2(unsafeM9268i, c == true ? 1 : 0);
            } else if (zM9267h2) {
                vu2Var = new tu2(unsafeM9268i, i);
            }
        }
        f15743c = vu2Var;
        f15744d = vu2Var == null ? false : vu2Var.mo7602r();
        f15745e = vu2Var == null ? false : vu2Var.mo8044q();
        f15746f = m9264e(byte[].class);
        m9264e(boolean[].class);
        m9265f(boolean[].class);
        m9264e(int[].class);
        m9265f(int[].class);
        m9264e(long[].class);
        m9265f(long[].class);
        m9264e(float[].class);
        m9265f(float[].class);
        m9264e(double[].class);
        m9265f(double[].class);
        m9264e(Object[].class);
        m9265f(Object[].class);
        Field fieldM9266g = m9266g();
        if (fieldM9266g != null && vu2Var != null) {
            vu2Var.m8654i(fieldM9266g);
        }
        f15747g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m9260a(Throwable th) {
        Logger.getLogger(zu2.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m9261b(Object obj, long j) {
        return ((byte) ((f15743c.m8651f(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m9262c(Object obj, long j) {
        return ((byte) ((f15743c.m8651f(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static Object m9263d(Class cls) {
        try {
            return f15741a.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m9264e(Class cls) {
        if (f15745e) {
            return f15743c.m8649a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static void m9265f(Class cls) {
        if (f15745e) {
            f15743c.m8650b(cls);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Field m9266g() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC1047y4.m8733a()) {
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

    /* JADX INFO: renamed from: h */
    public static boolean m9267h(Class cls) {
        if (!AbstractC1047y4.m8733a()) {
            return false;
        }
        try {
            Class cls2 = f15742b;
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

    /* JADX INFO: renamed from: i */
    public static Unsafe m9268i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new ru2());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m9269j(byte[] bArr, long j, byte b) {
        f15743c.mo7599k(bArr, f15746f + j, b);
    }

    /* JADX INFO: renamed from: k */
    public static void m9270k(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int iM8651f = f15743c.m8651f(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        m9272m(obj, j2, ((255 & b) << i) | (iM8651f & (~(255 << i))));
    }

    /* JADX INFO: renamed from: l */
    public static void m9271l(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m9272m(obj, j2, ((255 & b) << i) | (f15743c.m8651f(obj, j2) & (~(255 << i))));
    }

    /* JADX INFO: renamed from: m */
    public static void m9272m(Object obj, long j, int i) {
        f15743c.m8655n(obj, j, i);
    }

    /* JADX INFO: renamed from: n */
    public static void m9273n(Object obj, long j, long j2) {
        f15743c.m8656o(obj, j, j2);
    }

    /* JADX INFO: renamed from: o */
    public static void m9274o(Object obj, long j, Object obj2) {
        f15743c.m8657p(obj, j, obj2);
    }
}
