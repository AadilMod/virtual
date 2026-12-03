package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ce2 {

    /* JADX INFO: renamed from: a */
    public static final ce2 f1669a;

    /* JADX INFO: renamed from: b */
    public static final ce2 f1670b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ ce2[] f1671c;

    static {
        ce2 ce2Var = new ce2("NONE", 0);
        f1669a = ce2Var;
        ce2 ce2Var2 = new ce2("INTEGRITY", 1);
        ce2 ce2Var3 = new ce2("PRIVACY_AND_INTEGRITY", 2);
        f1670b = ce2Var3;
        f1671c = new ce2[]{ce2Var, ce2Var2, ce2Var3};
    }

    public static ce2 valueOf(String str) {
        return (ce2) Enum.valueOf(ce2.class, str);
    }

    public static ce2[] values() {
        return (ce2[]) f1671c.clone();
    }
}
