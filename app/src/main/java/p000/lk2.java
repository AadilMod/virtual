package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class lk2 {

    /* JADX INFO: renamed from: a */
    public static final lk2 f7319a;

    /* JADX INFO: renamed from: b */
    public static final lk2 f7320b;

    /* JADX INFO: renamed from: c */
    public static final lk2 f7321c;

    /* JADX INFO: renamed from: d */
    public static final lk2 f7322d;

    /* JADX INFO: renamed from: e */
    public static final lk2 f7323e;

    /* JADX INFO: renamed from: f */
    public static final lk2 f7324f;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ lk2[] f7325m;

    static {
        lk2 lk2Var = new lk2("Initial", 0);
        f7319a = lk2Var;
        lk2 lk2Var2 = new lk2("Starting", 1);
        f7320b = lk2Var2;
        lk2 lk2Var3 = new lk2("Open", 2);
        f7321c = lk2Var3;
        lk2 lk2Var4 = new lk2("Healthy", 3);
        f7322d = lk2Var4;
        lk2 lk2Var5 = new lk2("Error", 4);
        f7323e = lk2Var5;
        lk2 lk2Var6 = new lk2("Backoff", 5);
        f7324f = lk2Var6;
        f7325m = new lk2[]{lk2Var, lk2Var2, lk2Var3, lk2Var4, lk2Var5, lk2Var6};
    }

    public static lk2 valueOf(String str) {
        return (lk2) Enum.valueOf(lk2.class, str);
    }

    public static lk2[] values() {
        return (lk2[]) f7325m.clone();
    }
}
