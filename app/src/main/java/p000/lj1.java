package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class lj1 {

    /* JADX INFO: renamed from: a */
    public static final lj1 f7287a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ lj1[] f7288b;

    /* JADX INFO: Fake field, exist only in values array */
    lj1 EF0;

    static {
        lj1 lj1Var = new lj1("NONE", 0);
        lj1 lj1Var2 = new lj1("START", 1);
        lj1 lj1Var3 = new lj1("END", 2);
        lj1 lj1Var4 = new lj1("BOTH", 3);
        f7287a = lj1Var4;
        f7288b = new lj1[]{lj1Var, lj1Var2, lj1Var3, lj1Var4};
    }

    public static lj1 valueOf(String str) {
        return (lj1) Enum.valueOf(lj1.class, str);
    }

    public static lj1[] values() {
        return (lj1[]) f7288b.clone();
    }
}
