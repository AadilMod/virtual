package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ta2 extends zx0 {
    @Override // p000.zx0
    /* JADX INFO: renamed from: i */
    public final void mo5756i(cg2 cg2Var, float f, float f2) {
        float f3 = f2 * f;
        cg2Var.m1390d(f3, 180.0f, 90.0f);
        float f4 = f3 * 2.0f;
        yf2 yf2Var = new yf2(0.0f, 0.0f, f4, f4);
        yf2Var.f14944f = 180.0f;
        yf2Var.f14945g = 90.0f;
        cg2Var.f1698f.add(yf2Var);
        wf2 wf2Var = new wf2(yf2Var);
        cg2Var.m1387a(180.0f);
        cg2Var.f1699g.add(wf2Var);
        cg2Var.f1696d = 270.0f;
        float f5 = (0.0f + f4) * 0.5f;
        float f6 = (f4 - 0.0f) / 2.0f;
        cg2Var.f1694b = (((float) Math.cos(Math.toRadians(270.0d))) * f6) + f5;
        cg2Var.f1695c = (f6 * ((float) Math.sin(Math.toRadians(270.0d)))) + f5;
    }
}
