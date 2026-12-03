package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class vb0 {

    /* JADX INFO: renamed from: a */
    public static final vb0 f13262a;

    /* JADX INFO: renamed from: b */
    public static final vb0 f13263b;

    /* JADX INFO: renamed from: c */
    public static final vb0 f13264c;

    /* JADX INFO: renamed from: d */
    public static final vb0 f13265d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ vb0[] f13266e;

    static {
        vb0 vb0Var = new vb0("REMOVED", 0);
        f13262a = vb0Var;
        vb0 vb0Var2 = new vb0("ADDED", 1);
        f13263b = vb0Var2;
        vb0 vb0Var3 = new vb0("MODIFIED", 2);
        f13264c = vb0Var3;
        vb0 vb0Var4 = new vb0("METADATA", 3);
        f13265d = vb0Var4;
        f13266e = new vb0[]{vb0Var, vb0Var2, vb0Var3, vb0Var4};
    }

    public static vb0 valueOf(String str) {
        return (vb0) Enum.valueOf(vb0.class, str);
    }

    public static vb0[] values() {
        return (vb0[]) f13266e.clone();
    }
}
