package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class g61 {
    private static final /* synthetic */ ig0 $ENTRIES;
    private static final /* synthetic */ g61[] $VALUES;
    public static final g61 BUSY;
    public static final g61 INSTALLED;
    public static final g61 NOT_INSTALLED;
    public static final g61 UPDATE;

    static {
        g61 g61Var = new g61("NOT_INSTALLED", 0);
        NOT_INSTALLED = g61Var;
        g61 g61Var2 = new g61("INSTALLED", 1);
        INSTALLED = g61Var2;
        g61 g61Var3 = new g61("UPDATE", 2);
        UPDATE = g61Var3;
        g61 g61Var4 = new g61("BUSY", 3);
        BUSY = g61Var4;
        g61[] g61VarArr = {g61Var, g61Var2, g61Var3, g61Var4};
        $VALUES = g61VarArr;
        $ENTRIES = new jg0(g61VarArr);
    }

    public static g61 valueOf(String str) {
        return (g61) Enum.valueOf(g61.class, str);
    }

    public static g61[] values() {
        return (g61[]) $VALUES.clone();
    }
}
