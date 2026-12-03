package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class h13 {

    /* JADX INFO: renamed from: a */
    public static final h13 f4780a;

    /* JADX INFO: renamed from: b */
    public static final h13 f4781b;

    /* JADX INFO: renamed from: c */
    public static final h13 f4782c;

    /* JADX INFO: renamed from: d */
    public static final h13 f4783d;

    /* JADX INFO: renamed from: e */
    public static final h13 f4784e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ h13[] f4785f;

    static {
        h13 h13Var = new h13("NoChange", 0);
        f4780a = h13Var;
        h13 h13Var2 = new h13("Added", 1);
        f4781b = h13Var2;
        h13 h13Var3 = new h13("Removed", 2);
        f4782c = h13Var3;
        h13 h13Var4 = new h13("Current", 3);
        f4783d = h13Var4;
        h13 h13Var5 = new h13("Reset", 4);
        f4784e = h13Var5;
        f4785f = new h13[]{h13Var, h13Var2, h13Var3, h13Var4, h13Var5};
    }

    public static h13 valueOf(String str) {
        return (h13) Enum.valueOf(h13.class, str);
    }

    public static h13[] values() {
        return (h13[]) f4785f.clone();
    }
}
