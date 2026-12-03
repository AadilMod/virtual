package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class en0 {

    /* JADX INFO: renamed from: a */
    public static final en0 f3576a;

    /* JADX INFO: renamed from: b */
    public static final en0 f3577b;

    /* JADX INFO: renamed from: c */
    public static final en0 f3578c;

    /* JADX INFO: renamed from: d */
    public static final en0 f3579d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ en0[] f3580e;

    static {
        en0 en0Var = new en0("UNKNOWN_DISMISS_TYPE", 0);
        f3576a = en0Var;
        en0 en0Var2 = new en0("AUTO", 1);
        f3577b = en0Var2;
        en0 en0Var3 = new en0("CLICK", 2);
        f3578c = en0Var3;
        en0 en0Var4 = new en0("SWIPE", 3);
        f3579d = en0Var4;
        f3580e = new en0[]{en0Var, en0Var2, en0Var3, en0Var4};
    }

    public static en0 valueOf(String str) {
        return (en0) Enum.valueOf(en0.class, str);
    }

    public static en0[] values() {
        return (en0[]) f3580e.clone();
    }
}
