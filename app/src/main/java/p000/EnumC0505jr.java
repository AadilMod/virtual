package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jr */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0505jr {

    /* JADX INFO: renamed from: a */
    public static final EnumC0505jr f6372a;

    /* JADX INFO: renamed from: b */
    public static final EnumC0505jr f6373b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0505jr f6374c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0505jr f6375d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ EnumC0505jr[] f6376e;

    static {
        EnumC0505jr enumC0505jr = new EnumC0505jr("PROCESSED", 0);
        f6372a = enumC0505jr;
        EnumC0505jr enumC0505jr2 = new EnumC0505jr("REFUSED", 1);
        f6373b = enumC0505jr2;
        EnumC0505jr enumC0505jr3 = new EnumC0505jr("DROPPED", 2);
        f6374c = enumC0505jr3;
        EnumC0505jr enumC0505jr4 = new EnumC0505jr("MISCARRIED", 3);
        f6375d = enumC0505jr4;
        f6376e = new EnumC0505jr[]{enumC0505jr, enumC0505jr2, enumC0505jr3, enumC0505jr4};
    }

    public static EnumC0505jr valueOf(String str) {
        return (EnumC0505jr) Enum.valueOf(EnumC0505jr.class, str);
    }

    public static EnumC0505jr[] values() {
        return (EnumC0505jr[]) f6376e.clone();
    }
}
