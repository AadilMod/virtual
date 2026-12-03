package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: br */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0080br {

    /* JADX INFO: renamed from: a */
    public static final EnumC0080br f1388a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ EnumC0080br[] f1389b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0080br EF0;

    static {
        EnumC0080br enumC0080br = new EnumC0080br("UNKNOWN", 0);
        EnumC0080br enumC0080br2 = new EnumC0080br("ANDROID_FIREBASE", 1);
        f1388a = enumC0080br2;
        f1389b = new EnumC0080br[]{enumC0080br, enumC0080br2};
    }

    public static EnumC0080br valueOf(String str) {
        return (EnumC0080br) Enum.valueOf(EnumC0080br.class, str);
    }

    public static EnumC0080br[] values() {
        return (EnumC0080br[]) f1389b.clone();
    }
}
