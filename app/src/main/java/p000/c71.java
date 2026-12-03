package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c71 {

    /* JADX INFO: renamed from: a */
    public static final c71 f1587a;

    /* JADX INFO: renamed from: b */
    public static final c71 f1588b;

    /* JADX INFO: renamed from: c */
    public static final c71 f1589c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ c71[] f1590d;

    /* JADX INFO: Fake field, exist only in values array */
    c71 EF0;

    static {
        c71 c71Var = new c71("CT_UNKNOWN", 0);
        c71 c71Var2 = new c71("CT_INFO", 1);
        f1587a = c71Var2;
        c71 c71Var3 = new c71("CT_WARNING", 2);
        f1588b = c71Var3;
        c71 c71Var4 = new c71("CT_ERROR", 3);
        f1589c = c71Var4;
        f1590d = new c71[]{c71Var, c71Var2, c71Var3, c71Var4};
    }

    public static c71 valueOf(String str) {
        return (c71) Enum.valueOf(c71.class, str);
    }

    public static c71[] values() {
        return (c71[]) f1590d.clone();
    }
}
