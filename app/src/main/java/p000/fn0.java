package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class fn0 {

    /* JADX INFO: renamed from: a */
    public static final fn0 f4063a;

    /* JADX INFO: renamed from: b */
    public static final fn0 f4064b;

    /* JADX INFO: renamed from: c */
    public static final fn0 f4065c;

    /* JADX INFO: renamed from: d */
    public static final fn0 f4066d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ fn0[] f4067e;

    static {
        fn0 fn0Var = new fn0("UNSPECIFIED_RENDER_ERROR", 0);
        f4063a = fn0Var;
        fn0 fn0Var2 = new fn0("IMAGE_FETCH_ERROR", 1);
        f4064b = fn0Var2;
        fn0 fn0Var3 = new fn0("IMAGE_DISPLAY_ERROR", 2);
        f4065c = fn0Var3;
        fn0 fn0Var4 = new fn0("IMAGE_UNSUPPORTED_FORMAT", 3);
        f4066d = fn0Var4;
        f4067e = new fn0[]{fn0Var, fn0Var2, fn0Var3, fn0Var4};
    }

    public static fn0 valueOf(String str) {
        return (fn0) Enum.valueOf(fn0.class, str);
    }

    public static fn0[] values() {
        return (fn0[]) f4067e.clone();
    }
}
