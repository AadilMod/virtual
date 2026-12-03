package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class r70 {

    /* JADX INFO: renamed from: a */
    public static final r70 f11387a;

    /* JADX INFO: renamed from: b */
    public static final r70 f11388b;

    /* JADX INFO: renamed from: c */
    public static final r70 f11389c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ r70[] f11390d;

    static {
        r70 r70Var = new r70("NONE", 0);
        f11387a = r70Var;
        r70 r70Var2 = new r70("OFFSET", 1);
        f11388b = r70Var2;
        r70 r70Var3 = new r70("CUSTOM", 2);
        f11389c = r70Var3;
        f11390d = new r70[]{r70Var, r70Var2, r70Var3};
    }

    public static r70 valueOf(String str) {
        return (r70) Enum.valueOf(r70.class, str);
    }

    public static r70[] values() {
        return (r70[]) f11390d.clone();
    }
}
