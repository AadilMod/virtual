package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class cy1 {

    /* JADX INFO: renamed from: a */
    public static final cy1 f2778a;

    /* JADX INFO: renamed from: b */
    public static final cy1 f2779b;

    /* JADX INFO: renamed from: c */
    public static final cy1 f2780c;

    /* JADX INFO: renamed from: d */
    public static final cy1 f2781d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ cy1[] f2782e;

    static {
        cy1 cy1Var = new cy1("COLLECTION", 0);
        f2778a = cy1Var;
        cy1 cy1Var2 = new cy1("COLLECTION_GROUP", 1);
        f2779b = cy1Var2;
        cy1 cy1Var3 = new cy1("DATABASE", 2);
        cy1 cy1Var4 = new cy1("DOCUMENTS", 3);
        f2780c = cy1Var4;
        cy1 cy1Var5 = new cy1("UNKNOWN", 4);
        f2781d = cy1Var5;
        f2782e = new cy1[]{cy1Var, cy1Var2, cy1Var3, cy1Var4, cy1Var5};
    }

    public static cy1 valueOf(String str) {
        return (cy1) Enum.valueOf(cy1.class, str);
    }

    public static cy1[] values() {
        return (cy1[]) f2782e.clone();
    }
}
