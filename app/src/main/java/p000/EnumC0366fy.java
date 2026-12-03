package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fy */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0366fy {

    /* JADX INFO: renamed from: a */
    public static final EnumC0366fy f4284a;

    /* JADX INFO: renamed from: b */
    public static final EnumC0366fy f4285b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0366fy f4286c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0366fy f4287d;

    /* JADX INFO: renamed from: e */
    public static final EnumC0366fy f4288e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ EnumC0366fy[] f4289f;

    static {
        EnumC0366fy enumC0366fy = new EnumC0366fy("CPU_ACQUIRED", 0);
        f4284a = enumC0366fy;
        EnumC0366fy enumC0366fy2 = new EnumC0366fy("BLOCKING", 1);
        f4285b = enumC0366fy2;
        EnumC0366fy enumC0366fy3 = new EnumC0366fy("PARKING", 2);
        f4286c = enumC0366fy3;
        EnumC0366fy enumC0366fy4 = new EnumC0366fy("DORMANT", 3);
        f4287d = enumC0366fy4;
        EnumC0366fy enumC0366fy5 = new EnumC0366fy("TERMINATED", 4);
        f4288e = enumC0366fy5;
        f4289f = new EnumC0366fy[]{enumC0366fy, enumC0366fy2, enumC0366fy3, enumC0366fy4, enumC0366fy5};
    }

    public static EnumC0366fy valueOf(String str) {
        return (EnumC0366fy) Enum.valueOf(EnumC0366fy.class, str);
    }

    public static EnumC0366fy[] values() {
        return (EnumC0366fy[]) f4289f.clone();
    }
}
