package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class w03 {
    private static final /* synthetic */ ig0 $ENTRIES;
    private static final /* synthetic */ w03[] $VALUES;
    public static final w03 ACTIVE;
    public static final w03 DEVICE_MISMATCH;
    public static final w03 EXPIRED;
    public static final w03 NONE;

    static {
        w03 w03Var = new w03("NONE", 0);
        NONE = w03Var;
        w03 w03Var2 = new w03("EXPIRED", 1);
        EXPIRED = w03Var2;
        w03 w03Var3 = new w03("DEVICE_MISMATCH", 2);
        DEVICE_MISMATCH = w03Var3;
        w03 w03Var4 = new w03("ACTIVE", 3);
        ACTIVE = w03Var4;
        w03[] w03VarArr = {w03Var, w03Var2, w03Var3, w03Var4};
        $VALUES = w03VarArr;
        $ENTRIES = new jg0(w03VarArr);
    }

    public static w03 valueOf(String str) {
        return (w03) Enum.valueOf(w03.class, str);
    }

    public static w03[] values() {
        return (w03[]) $VALUES.clone();
    }
}
