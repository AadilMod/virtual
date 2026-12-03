package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class vl0 {

    /* JADX INFO: renamed from: a */
    public static final vl0 f13410a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ vl0[] f13411b;

    /* JADX INFO: Fake field, exist only in values array */
    vl0 EF0;

    static {
        vl0 vl0Var = new vl0("TOP_DOWN", 0);
        vl0 vl0Var2 = new vl0("BOTTOM_UP", 1);
        f13410a = vl0Var2;
        f13411b = new vl0[]{vl0Var, vl0Var2};
    }

    public static vl0 valueOf(String str) {
        return (vl0) Enum.valueOf(vl0.class, str);
    }

    public static vl0[] values() {
        return (vl0[]) f13411b.clone();
    }
}
