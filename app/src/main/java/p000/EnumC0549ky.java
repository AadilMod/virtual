package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ky */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0549ky {

    /* JADX INFO: renamed from: a */
    public static final EnumC0549ky f6995a;

    /* JADX INFO: renamed from: b */
    public static final EnumC0549ky f6996b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ EnumC0549ky[] f6997c;

    static {
        EnumC0549ky enumC0549ky = new EnumC0549ky("DEFAULT", 0);
        f6995a = enumC0549ky;
        EnumC0549ky enumC0549ky2 = new EnumC0549ky("LAZY", 1);
        EnumC0549ky enumC0549ky3 = new EnumC0549ky("ATOMIC", 2);
        f6996b = enumC0549ky3;
        f6997c = new EnumC0549ky[]{enumC0549ky, enumC0549ky2, enumC0549ky3, new EnumC0549ky("UNDISPATCHED", 3)};
    }

    public static EnumC0549ky valueOf(String str) {
        return (EnumC0549ky) Enum.valueOf(EnumC0549ky.class, str);
    }

    public static EnumC0549ky[] values() {
        return (EnumC0549ky[]) f6997c.clone();
    }
}
