package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ir2 {

    /* JADX INFO: renamed from: a */
    public static final ir2 f5743a;

    /* JADX INFO: renamed from: b */
    public static final ir2 f5744b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ ir2[] f5745c;

    /* JADX INFO: Fake field, exist only in values array */
    ir2 EF0;

    static {
        ir2 ir2Var = new ir2("FAKE", 0);
        ir2 ir2Var2 = new ir2("MTLS", 1);
        f5743a = ir2Var2;
        ir2 ir2Var3 = new ir2("CUSTOM_MANAGERS", 2);
        f5744b = ir2Var3;
        f5745c = new ir2[]{ir2Var, ir2Var2, ir2Var3};
    }

    public static ir2 valueOf(String str) {
        return (ir2) Enum.valueOf(ir2.class, str);
    }

    public static ir2[] values() {
        return (ir2[]) f5745c.clone();
    }
}
