package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class zo2 {

    /* JADX INFO: renamed from: a */
    public static final zo2 f15680a;

    /* JADX INFO: renamed from: b */
    public static final zo2 f15681b;

    /* JADX INFO: renamed from: c */
    public static final zo2 f15682c;

    /* JADX INFO: renamed from: d */
    public static final zo2 f15683d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ zo2[] f15684e;

    static {
        zo2 zo2Var = new zo2("QUERY", 0);
        f15680a = zo2Var;
        zo2 zo2Var2 = new zo2("DOCUMENTS", 1);
        f15681b = zo2Var2;
        zo2 zo2Var3 = new zo2("PIPELINE_QUERY", 2);
        f15682c = zo2Var3;
        zo2 zo2Var4 = new zo2("TARGETTYPE_NOT_SET", 3);
        f15683d = zo2Var4;
        f15684e = new zo2[]{zo2Var, zo2Var2, zo2Var3, zo2Var4};
    }

    public static zo2 valueOf(String str) {
        return (zo2) Enum.valueOf(zo2.class, str);
    }

    public static zo2[] values() {
        return (zo2[]) f15684e.clone();
    }
}
