package p000;

/* JADX INFO: loaded from: classes.dex */
public final class nx1 {

    /* JADX INFO: renamed from: a */
    public final do0 f8721a;

    /* JADX INFO: renamed from: b */
    public EnumC0254cw f8722b;

    /* JADX INFO: renamed from: c */
    public boolean f8723c = false;

    /* JADX INFO: renamed from: d */
    public C0290dw f8724d;

    public nx1(do0 do0Var) {
        EnumC0254cw enumC0254cw = EnumC0254cw.f2728d;
        this.f8724d = C0290dw.m2404a(enumC0254cw);
        this.f8721a = do0Var;
        this.f8722b = enumC0254cw;
    }

    /* JADX INFO: renamed from: a */
    public static void m5700a(nx1 nx1Var, EnumC0254cw enumC0254cw) {
        nx1Var.f8722b = enumC0254cw;
        if (enumC0254cw == EnumC0254cw.f2726b || enumC0254cw == EnumC0254cw.f2727c) {
            nx1Var.f8723c = true;
        } else if (enumC0254cw == EnumC0254cw.f2728d) {
            nx1Var.f8723c = false;
        }
    }
}
