package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ax1 {

    /* JADX INFO: renamed from: a */
    public static final ax1 f1031a;

    /* JADX INFO: renamed from: b */
    public static final ax1 f1032b;

    /* JADX INFO: renamed from: c */
    public static final ax1 f1033c;

    /* JADX INFO: renamed from: d */
    public static final ax1 f1034d;

    /* JADX INFO: renamed from: e */
    public static final ax1 f1035e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ ax1[] f1036f;

    static {
        ax1 ax1Var = new ax1("Disconnected", 0);
        f1031a = ax1Var;
        ax1 ax1Var2 = new ax1("GettingToken", 1);
        f1032b = ax1Var2;
        ax1 ax1Var3 = new ax1("Connecting", 2);
        f1033c = ax1Var3;
        ax1 ax1Var4 = new ax1("Authenticating", 3);
        f1034d = ax1Var4;
        ax1 ax1Var5 = new ax1("Connected", 4);
        f1035e = ax1Var5;
        f1036f = new ax1[]{ax1Var, ax1Var2, ax1Var3, ax1Var4, ax1Var5};
    }

    public static ax1 valueOf(String str) {
        return (ax1) Enum.valueOf(ax1.class, str);
    }

    public static ax1[] values() {
        return (ax1[]) f1036f.clone();
    }
}
