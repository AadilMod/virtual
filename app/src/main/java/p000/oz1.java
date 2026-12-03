package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class oz1 {

    /* JADX INFO: renamed from: a */
    public static final oz1 f10032a;

    /* JADX INFO: renamed from: b */
    public static final oz1 f10033b;

    /* JADX INFO: renamed from: c */
    public static final oz1 f10034c;

    /* JADX INFO: renamed from: d */
    public static final oz1 f10035d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ oz1[] f10036e;

    static {
        oz1 oz1Var = new oz1("IMMEDIATE", 0);
        f10032a = oz1Var;
        oz1 oz1Var2 = new oz1("HIGH", 1);
        f10033b = oz1Var2;
        oz1 oz1Var3 = new oz1("NORMAL", 2);
        f10034c = oz1Var3;
        oz1 oz1Var4 = new oz1("LOW", 3);
        f10035d = oz1Var4;
        f10036e = new oz1[]{oz1Var, oz1Var2, oz1Var3, oz1Var4};
    }

    public static oz1 valueOf(String str) {
        return (oz1) Enum.valueOf(oz1.class, str);
    }

    public static oz1[] values() {
        return (oz1[]) f10036e.clone();
    }
}
