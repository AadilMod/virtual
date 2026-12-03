package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: iy */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0475iy {

    /* JADX INFO: renamed from: a */
    public static final EnumC0475iy f5865a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ EnumC0475iy[] f5866b;

    static {
        EnumC0475iy enumC0475iy = new EnumC0475iy("COROUTINE_SUSPENDED", 0);
        f5865a = enumC0475iy;
        f5866b = new EnumC0475iy[]{enumC0475iy, new EnumC0475iy("UNDECIDED", 1), new EnumC0475iy("RESUMED", 2)};
    }

    public static EnumC0475iy valueOf(String str) {
        return (EnumC0475iy) Enum.valueOf(EnumC0475iy.class, str);
    }

    public static EnumC0475iy[] values() {
        return (EnumC0475iy[]) f5866b.clone();
    }
}
