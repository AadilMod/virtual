package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class dd2 {

    /* JADX INFO: renamed from: a */
    public static final dd2 f2948a;

    /* JADX INFO: renamed from: b */
    public static final dd2 f2949b;

    /* JADX INFO: renamed from: c */
    public static final dd2 f2950c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ dd2[] f2951d;

    static {
        dd2 dd2Var = new dd2("NETWORK_UNMETERED", 0);
        f2948a = dd2Var;
        dd2 dd2Var2 = new dd2("DEVICE_IDLE", 1);
        f2949b = dd2Var2;
        dd2 dd2Var3 = new dd2("DEVICE_CHARGING", 2);
        f2950c = dd2Var3;
        f2951d = new dd2[]{dd2Var, dd2Var2, dd2Var3};
    }

    public static dd2 valueOf(String str) {
        return (dd2) Enum.valueOf(dd2.class, str);
    }

    public static dd2[] values() {
        return (dd2[]) f2951d.clone();
    }
}
