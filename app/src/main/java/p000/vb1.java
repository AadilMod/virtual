package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class vb1 {
    private static final /* synthetic */ ig0 $ENTRIES;
    private static final /* synthetic */ vb1[] $VALUES;
    public static final tb1 Companion;
    public static final vb1 ON_ANY;
    public static final vb1 ON_CREATE;
    public static final vb1 ON_DESTROY;
    public static final vb1 ON_PAUSE;
    public static final vb1 ON_RESUME;
    public static final vb1 ON_START;
    public static final vb1 ON_STOP;

    static {
        vb1 vb1Var = new vb1("ON_CREATE", 0);
        ON_CREATE = vb1Var;
        vb1 vb1Var2 = new vb1("ON_START", 1);
        ON_START = vb1Var2;
        vb1 vb1Var3 = new vb1("ON_RESUME", 2);
        ON_RESUME = vb1Var3;
        vb1 vb1Var4 = new vb1("ON_PAUSE", 3);
        ON_PAUSE = vb1Var4;
        vb1 vb1Var5 = new vb1("ON_STOP", 4);
        ON_STOP = vb1Var5;
        vb1 vb1Var6 = new vb1("ON_DESTROY", 5);
        ON_DESTROY = vb1Var6;
        vb1 vb1Var7 = new vb1("ON_ANY", 6);
        ON_ANY = vb1Var7;
        vb1[] vb1VarArr = {vb1Var, vb1Var2, vb1Var3, vb1Var4, vb1Var5, vb1Var6, vb1Var7};
        $VALUES = vb1VarArr;
        $ENTRIES = new jg0(vb1VarArr);
        Companion = new tb1();
    }

    public static vb1 valueOf(String str) {
        return (vb1) Enum.valueOf(vb1.class, str);
    }

    public static vb1[] values() {
        return (vb1[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final wb1 m7967a() {
        switch (ub1.f12725a[ordinal()]) {
            case 1:
            case 2:
                return wb1.f13810c;
            case 3:
            case 4:
                return wb1.f13811d;
            case 5:
                return wb1.f13812e;
            case 6:
                return wb1.f13808a;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                p41.m6402a();
                return null;
        }
    }
}
