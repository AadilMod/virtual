package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class bx2 {

    /* JADX INFO: renamed from: a */
    public static final bx2 f1480a;

    /* JADX INFO: renamed from: b */
    public static final bx2 f1481b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ bx2[] f1482c;

    static {
        bx2 bx2Var = new bx2("NORMAL", 0);
        f1480a = bx2Var;
        bx2 bx2Var2 = new bx2("DEVELOPER", 1);
        f1481b = bx2Var2;
        f1482c = new bx2[]{bx2Var, bx2Var2};
    }

    public static bx2 valueOf(String str) {
        return (bx2) Enum.valueOf(bx2.class, str);
    }

    public static bx2[] values() {
        return (bx2[]) f1482c.clone();
    }
}
