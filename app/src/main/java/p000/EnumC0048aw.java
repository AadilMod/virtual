package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: aw */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0048aw {

    /* JADX INFO: renamed from: a */
    public static final EnumC0048aw f1021a;

    /* JADX INFO: renamed from: b */
    public static final EnumC0048aw f1022b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ EnumC0048aw[] f1023c;

    static {
        EnumC0048aw enumC0048aw = new EnumC0048aw("UNREACHABLE", 0);
        f1021a = enumC0048aw;
        EnumC0048aw enumC0048aw2 = new EnumC0048aw("REACHABLE", 1);
        f1022b = enumC0048aw2;
        f1023c = new EnumC0048aw[]{enumC0048aw, enumC0048aw2};
    }

    public static EnumC0048aw valueOf(String str) {
        return (EnumC0048aw) Enum.valueOf(EnumC0048aw.class, str);
    }

    public static EnumC0048aw[] values() {
        return (EnumC0048aw[]) f1023c.clone();
    }
}
