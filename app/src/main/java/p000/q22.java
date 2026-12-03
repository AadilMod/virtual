package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class q22 {

    /* JADX INFO: renamed from: a */
    public static final q22 f10639a;

    /* JADX INFO: renamed from: b */
    public static final q22 f10640b;

    /* JADX INFO: renamed from: c */
    public static final q22 f10641c;

    /* JADX INFO: renamed from: d */
    public static final q22 f10642d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ q22[] f10643e;

    static {
        q22 q22Var = new q22("LISTEN", 0);
        f10639a = q22Var;
        q22 q22Var2 = new q22("EXISTENCE_FILTER_MISMATCH", 1);
        f10640b = q22Var2;
        q22 q22Var3 = new q22("EXISTENCE_FILTER_MISMATCH_BLOOM", 2);
        f10641c = q22Var3;
        q22 q22Var4 = new q22("LIMBO_RESOLUTION", 3);
        f10642d = q22Var4;
        f10643e = new q22[]{q22Var, q22Var2, q22Var3, q22Var4};
    }

    public static q22 valueOf(String str) {
        return (q22) Enum.valueOf(q22.class, str);
    }

    public static q22[] values() {
        return (q22[]) f10643e.clone();
    }
}
