package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ma3 {

    /* JADX INFO: renamed from: a */
    public static final ma3 f7687a;

    /* JADX INFO: renamed from: b */
    public static final ma3 f7688b;

    /* JADX INFO: renamed from: c */
    public static final ma3 f7689c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ ma3[] f7690d;

    static {
        ma3 ma3Var = new ma3("NIST_P256", 0);
        f7687a = ma3Var;
        ma3 ma3Var2 = new ma3("NIST_P384", 1);
        f7688b = ma3Var2;
        ma3 ma3Var3 = new ma3("NIST_P521", 2);
        f7689c = ma3Var3;
        f7690d = new ma3[]{ma3Var, ma3Var2, ma3Var3};
    }

    public static ma3[] values() {
        return (ma3[]) f7690d.clone();
    }
}
