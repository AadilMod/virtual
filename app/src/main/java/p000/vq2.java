package p000;

/* JADX INFO: loaded from: classes.dex */
public interface vq2 {

    /* JADX INFO: renamed from: k */
    public static final vq2 f13520k;

    static {
        vg3 vg3Var;
        try {
            Class.forName("java.time.Instant");
            vg3Var = new vg3(27);
        } catch (ClassNotFoundException unused) {
            vg3Var = new vg3(14);
        }
        f13520k = vg3Var;
    }

    /* JADX INFO: renamed from: p */
    long mo7987p();
}
