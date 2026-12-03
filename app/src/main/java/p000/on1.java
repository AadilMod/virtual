package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class on1 {

    /* JADX INFO: renamed from: a */
    public static final on1 f9877a;

    /* JADX INFO: renamed from: b */
    public static final on1 f9878b;

    /* JADX INFO: renamed from: c */
    public static final on1 f9879c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ on1[] f9880d;

    static {
        on1 on1Var = new on1("UNARY", 0);
        f9877a = on1Var;
        on1 on1Var2 = new on1("CLIENT_STREAMING", 1);
        on1 on1Var3 = new on1("SERVER_STREAMING", 2);
        f9878b = on1Var3;
        on1 on1Var4 = new on1("BIDI_STREAMING", 3);
        f9879c = on1Var4;
        f9880d = new on1[]{on1Var, on1Var2, on1Var3, on1Var4, new on1("UNKNOWN", 4)};
    }

    public static on1 valueOf(String str) {
        return (on1) Enum.valueOf(on1.class, str);
    }

    public static on1[] values() {
        return (on1[]) f9880d.clone();
    }
}
