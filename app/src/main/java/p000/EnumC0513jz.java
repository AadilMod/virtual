package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jz */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0513jz {

    /* JADX INFO: renamed from: a */
    public static final EnumC0513jz f6454a;

    /* JADX INFO: renamed from: b */
    public static final EnumC0513jz f6455b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0513jz f6456c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ EnumC0513jz[] f6457d;

    static {
        EnumC0513jz enumC0513jz = new EnumC0513jz("SENT", 0);
        f6454a = enumC0513jz;
        EnumC0513jz enumC0513jz2 = new EnumC0513jz("TOO_LONG", 1);
        f6455b = enumC0513jz2;
        EnumC0513jz enumC0513jz3 = new EnumC0513jz("FAILED", 2);
        f6456c = enumC0513jz3;
        f6457d = new EnumC0513jz[]{enumC0513jz, enumC0513jz2, enumC0513jz3};
    }

    public static EnumC0513jz valueOf(String str) {
        return (EnumC0513jz) Enum.valueOf(EnumC0513jz.class, str);
    }

    public static EnumC0513jz[] values() {
        return (EnumC0513jz[]) f6457d.clone();
    }
}
