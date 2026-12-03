package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sj */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0839sj {

    /* JADX INFO: renamed from: a */
    public static final EnumC0839sj f11980a;

    /* JADX INFO: renamed from: b */
    public static final EnumC0839sj f11981b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0839sj f11982c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ EnumC0839sj[] f11983d;

    static {
        EnumC0839sj enumC0839sj = new EnumC0839sj("SUSPEND", 0);
        f11980a = enumC0839sj;
        EnumC0839sj enumC0839sj2 = new EnumC0839sj("DROP_OLDEST", 1);
        f11981b = enumC0839sj2;
        EnumC0839sj enumC0839sj3 = new EnumC0839sj("DROP_LATEST", 2);
        f11982c = enumC0839sj3;
        f11983d = new EnumC0839sj[]{enumC0839sj, enumC0839sj2, enumC0839sj3};
    }

    public static EnumC0839sj valueOf(String str) {
        return (EnumC0839sj) Enum.valueOf(EnumC0839sj.class, str);
    }

    public static EnumC0839sj[] values() {
        return (EnumC0839sj[]) f11983d.clone();
    }
}
