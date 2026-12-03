package p000;

/* JADX INFO: renamed from: x4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1010x4 {

    /* JADX INFO: renamed from: a */
    public static final Class f14227a;

    /* JADX INFO: renamed from: b */
    public static final boolean f14228b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f14227a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f14228b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8471a() {
        return (f14227a == null || f14228b) ? false : true;
    }
}
