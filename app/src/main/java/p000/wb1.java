package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class wb1 {

    /* JADX INFO: renamed from: a */
    public static final wb1 f13808a;

    /* JADX INFO: renamed from: b */
    public static final wb1 f13809b;

    /* JADX INFO: renamed from: c */
    public static final wb1 f13810c;

    /* JADX INFO: renamed from: d */
    public static final wb1 f13811d;

    /* JADX INFO: renamed from: e */
    public static final wb1 f13812e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ wb1[] f13813f;

    static {
        wb1 wb1Var = new wb1("DESTROYED", 0);
        f13808a = wb1Var;
        wb1 wb1Var2 = new wb1("INITIALIZED", 1);
        f13809b = wb1Var2;
        wb1 wb1Var3 = new wb1("CREATED", 2);
        f13810c = wb1Var3;
        wb1 wb1Var4 = new wb1("STARTED", 3);
        f13811d = wb1Var4;
        wb1 wb1Var5 = new wb1("RESUMED", 4);
        f13812e = wb1Var5;
        f13813f = new wb1[]{wb1Var, wb1Var2, wb1Var3, wb1Var4, wb1Var5};
    }

    public static wb1 valueOf(String str) {
        return (wb1) Enum.valueOf(wb1.class, str);
    }

    public static wb1[] values() {
        return (wb1[]) f13813f.clone();
    }
}
