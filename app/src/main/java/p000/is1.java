package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class is1 {

    /* JADX INFO: renamed from: a */
    public static final is1 f5811a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ is1[] f5812b;

    static {
        is1 is1Var = new is1("COMPLETE", 0);
        f5811a = is1Var;
        f5812b = new is1[]{is1Var};
    }

    public static is1 valueOf(String str) {
        return (is1) Enum.valueOf(is1.class, str);
    }

    public static is1[] values() {
        return (is1[]) f5812b.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "NotificationLite.Complete";
    }
}
