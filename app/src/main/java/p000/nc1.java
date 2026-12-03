package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class nc1 {

    /* JADX INFO: renamed from: a */
    public static final nc1 f8362a;

    /* JADX INFO: renamed from: b */
    public static final nc1 f8363b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ nc1[] f8364c;

    static {
        nc1 nc1Var = new nc1("ADDED", 0);
        f8362a = nc1Var;
        nc1 nc1Var2 = new nc1("REMOVED", 1);
        f8363b = nc1Var2;
        f8364c = new nc1[]{nc1Var, nc1Var2};
    }

    public static nc1 valueOf(String str) {
        return (nc1) Enum.valueOf(nc1.class, str);
    }

    public static nc1[] values() {
        return (nc1[]) f8364c.clone();
    }
}
