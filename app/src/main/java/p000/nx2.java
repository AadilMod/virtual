package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class nx2 {

    /* JADX INFO: renamed from: a */
    public static final nx2 f8725a;

    /* JADX INFO: renamed from: b */
    public static final nx2 f8726b;

    /* JADX INFO: renamed from: c */
    public static final nx2 f8727c;

    /* JADX INFO: renamed from: d */
    public static final nx2 f8728d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ nx2[] f8729e;

    static {
        nx2 nx2Var = new nx2("LESS_THAN", 0);
        f8725a = nx2Var;
        nx2 nx2Var2 = new nx2("EQUAL", 1);
        f8726b = nx2Var2;
        nx2 nx2Var3 = new nx2("GREATER_THAN", 2);
        f8727c = nx2Var3;
        nx2 nx2Var4 = new nx2("TYPE_MISMATCH", 3);
        f8728d = nx2Var4;
        f8729e = new nx2[]{nx2Var, nx2Var2, nx2Var3, nx2Var4};
    }

    public static nx2 valueOf(String str) {
        return (nx2) Enum.valueOf(nx2.class, str);
    }

    public static nx2[] values() {
        return (nx2[]) f8729e.clone();
    }
}
