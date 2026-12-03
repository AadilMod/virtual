package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ab0 extends wp1 {

    /* JADX INFO: renamed from: a */
    public static final boolean f152a;

    static {
        boolean z = false;
        try {
            Class.forName("android.app.Application", false, ab0.class.getClassLoader());
            z = true;
        } catch (Exception unused) {
        }
        f152a = z;
    }
}
