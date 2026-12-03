package p000;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0406h0 extends wx0 {

    /* JADX INFO: renamed from: g */
    public static final Unsafe f4758g;

    /* JADX INFO: renamed from: h */
    public static final long f4759h;

    /* JADX INFO: renamed from: i */
    public static final long f4760i;

    /* JADX INFO: renamed from: j */
    public static final long f4761j;

    /* JADX INFO: renamed from: k */
    public static final long f4762k;

    /* JADX INFO: renamed from: l */
    public static final long f4763l;

    static {
        Unsafe unsafeM3588R;
        try {
            try {
                unsafeM3588R = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeM3588R = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new C0369g0());
                } catch (Exception unused2) {
                    unsafeM3588R = m3588R();
                    Unsafe unsafe = unsafeM3588R;
                }
            }
            try {
                f4760i = unsafeM3588R.objectFieldOffset(AbstractFutureC0478j0.class.getDeclaredField("c"));
                f4759h = unsafeM3588R.objectFieldOffset(AbstractFutureC0478j0.class.getDeclaredField("b"));
                f4761j = unsafeM3588R.objectFieldOffset(AbstractFutureC0478j0.class.getDeclaredField("a"));
                f4762k = unsafeM3588R.objectFieldOffset(C0443i0.class.getDeclaredField("a"));
                f4763l = unsafeM3588R.objectFieldOffset(C0443i0.class.getDeclaredField("b"));
                f4758g = unsafeM3588R;
            } catch (NoSuchFieldException e) {
                qm0.m6797h(e);
            }
        } catch (Exception e2) {
            C0933v1.m7863j("Could not initialize intrinsics", e2);
        }
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ Unsafe m3588R() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: A */
    public final C0001a0 mo809A(C0995wq c0995wq) {
        C0001a0 c0001a0;
        C0001a0 c0001a1 = C0001a0.f1b;
        do {
            c0001a0 = c0995wq.f5910b;
            if (c0001a1 == c0001a0) {
                break;
            }
        } while (!AbstractC0259d0.m2142a(f4758g, c0995wq, f4759h, c0001a0));
        return c0001a0;
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: B */
    public final C0443i0 mo810B(C0995wq c0995wq) {
        C0443i0 c0443i0;
        C0443i0 c0443i1 = C0443i0.f5300c;
        do {
            c0443i0 = c0995wq.f5911c;
            if (c0443i1 == c0443i0) {
                break;
            }
        } while (!mo814d(c0995wq, c0443i0, c0443i1));
        return c0443i0;
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: I */
    public final void mo811I(C0443i0 c0443i0, C0443i0 c0443i1) {
        f4758g.putObject(c0443i0, f4763l, c0443i1);
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: J */
    public final void mo812J(C0443i0 c0443i0, Thread thread) {
        f4758g.putObject(c0443i0, f4762k, thread);
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: c */
    public final boolean mo813c(AbstractFutureC0478j0 abstractFutureC0478j0, Object obj, Object obj2) {
        return AbstractC0295e0.m2485a(f4758g, abstractFutureC0478j0, f4761j, obj, obj2);
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: d */
    public final boolean mo814d(AbstractFutureC0478j0 abstractFutureC0478j0, C0443i0 c0443i0, C0443i0 c0443i1) {
        return AbstractC0332f0.m2873a(f4758g, abstractFutureC0478j0, f4760i, c0443i0, c0443i1);
    }
}
