package p000;

/* JADX INFO: renamed from: aa */
/* JADX INFO: loaded from: classes.dex */
public final class C0011aa extends AbstractC0694on {

    /* JADX INFO: renamed from: r */
    public static volatile C0011aa f129r;

    /* JADX INFO: renamed from: q */
    public final a60 f130q = new a60();

    /* JADX INFO: renamed from: D */
    public static C0011aa m117D() {
        if (f129r != null) {
            return f129r;
        }
        synchronized (C0011aa.class) {
            try {
                if (f129r == null) {
                    f129r = new C0011aa();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f129r;
    }
}
