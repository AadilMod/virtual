package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cw */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0254cw {

    /* JADX INFO: renamed from: a */
    public static final EnumC0254cw f2725a;

    /* JADX INFO: renamed from: b */
    public static final EnumC0254cw f2726b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0254cw f2727c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0254cw f2728d;

    /* JADX INFO: renamed from: e */
    public static final EnumC0254cw f2729e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ EnumC0254cw[] f2730f;

    static {
        EnumC0254cw enumC0254cw = new EnumC0254cw("CONNECTING", 0);
        f2725a = enumC0254cw;
        EnumC0254cw enumC0254cw2 = new EnumC0254cw("READY", 1);
        f2726b = enumC0254cw2;
        EnumC0254cw enumC0254cw3 = new EnumC0254cw("TRANSIENT_FAILURE", 2);
        f2727c = enumC0254cw3;
        EnumC0254cw enumC0254cw4 = new EnumC0254cw("IDLE", 3);
        f2728d = enumC0254cw4;
        EnumC0254cw enumC0254cw5 = new EnumC0254cw("SHUTDOWN", 4);
        f2729e = enumC0254cw5;
        f2730f = new EnumC0254cw[]{enumC0254cw, enumC0254cw2, enumC0254cw3, enumC0254cw4, enumC0254cw5};
    }

    public static EnumC0254cw valueOf(String str) {
        return (EnumC0254cw) Enum.valueOf(EnumC0254cw.class, str);
    }

    public static EnumC0254cw[] values() {
        return (EnumC0254cw[]) f2730f.clone();
    }
}
