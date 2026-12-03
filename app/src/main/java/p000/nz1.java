package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class nz1 {

    /* JADX INFO: renamed from: a */
    public static final nz1 f8776a;

    /* JADX INFO: renamed from: b */
    public static final nz1 f8777b;

    /* JADX INFO: renamed from: c */
    public static final nz1 f8778c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ nz1[] f8779d;

    static {
        nz1 nz1Var = new nz1("DEFAULT", 0);
        f8776a = nz1Var;
        nz1 nz1Var2 = new nz1("VERY_LOW", 1);
        f8777b = nz1Var2;
        nz1 nz1Var3 = new nz1("HIGHEST", 2);
        f8778c = nz1Var3;
        f8779d = new nz1[]{nz1Var, nz1Var2, nz1Var3};
    }

    public static nz1 valueOf(String str) {
        return (nz1) Enum.valueOf(nz1.class, str);
    }

    public static nz1[] values() {
        return (nz1[]) f8779d.clone();
    }
}
