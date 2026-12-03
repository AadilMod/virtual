package p000;

/* JADX INFO: renamed from: y4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1047y4 {

    /* JADX INFO: renamed from: a */
    public static final Class f14712a;

    /* JADX INFO: renamed from: b */
    public static final boolean f14713b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f14712a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f14713b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8733a() {
        return (f14712a == null || f14713b) ? false : true;
    }
}
