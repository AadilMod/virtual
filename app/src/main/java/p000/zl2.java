package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class zl2 {

    /* JADX INFO: renamed from: a */
    public static final zl2 f15596a;

    /* JADX INFO: renamed from: b */
    public static final zl2 f15597b;

    /* JADX INFO: renamed from: c */
    public static final zl2 f15598c;

    /* JADX INFO: renamed from: d */
    public static final zl2 f15599d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ zl2[] f15600e;

    static {
        zl2 zl2Var = new zl2("COMPOSITE_FILTER", 0);
        f15596a = zl2Var;
        zl2 zl2Var2 = new zl2("FIELD_FILTER", 1);
        f15597b = zl2Var2;
        zl2 zl2Var3 = new zl2("UNARY_FILTER", 2);
        f15598c = zl2Var3;
        zl2 zl2Var4 = new zl2("FILTERTYPE_NOT_SET", 3);
        f15599d = zl2Var4;
        f15600e = new zl2[]{zl2Var, zl2Var2, zl2Var3, zl2Var4};
    }

    public static zl2 valueOf(String str) {
        return (zl2) Enum.valueOf(zl2.class, str);
    }

    public static zl2[] values() {
        return (zl2[]) f15600e.clone();
    }
}
