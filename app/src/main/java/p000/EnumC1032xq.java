package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xq */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1032xq {

    /* JADX INFO: renamed from: a */
    public static final EnumC1032xq f14560a;

    /* JADX INFO: renamed from: b */
    public static final EnumC1032xq f14561b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ EnumC1032xq[] f14562c;

    static {
        EnumC1032xq enumC1032xq = new EnumC1032xq("BLOCKING", 0);
        f14560a = enumC1032xq;
        EnumC1032xq enumC1032xq2 = new EnumC1032xq("FUTURE", 1);
        EnumC1032xq enumC1032xq3 = new EnumC1032xq("ASYNC", 2);
        f14561b = enumC1032xq3;
        f14562c = new EnumC1032xq[]{enumC1032xq, enumC1032xq2, enumC1032xq3};
    }

    public static EnumC1032xq valueOf(String str) {
        return (EnumC1032xq) Enum.valueOf(EnumC1032xq.class, str);
    }

    public static EnumC1032xq[] values() {
        return (EnumC1032xq[]) f14562c.clone();
    }
}
