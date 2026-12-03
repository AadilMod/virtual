package p000;

/* JADX INFO: loaded from: classes.dex */
public final class u71 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12688a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ph2 f12689b;

    public /* synthetic */ u71(ph2 ph2Var, int i) {
        this.f12688a = i;
        this.f12689b = ph2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12688a) {
            case 0:
                ph2 ph2Var = this.f12689b;
                w71 w71Var = (w71) ph2Var.f10337d;
                w71Var.f13749p = null;
                if (w71Var.f13759z == null) {
                    t71 t71Var = w71Var.f13756w;
                    t71 t71Var2 = (t71) ph2Var.f10336c;
                    if (t71Var == t71Var2) {
                        w71Var.f13757x = t71Var2;
                        w71 w71Var2 = (w71) this.f12689b.f10337d;
                        w71Var2.f13756w = null;
                        w71Var2.f13747n.m5376a();
                        w71.m8149f((w71) this.f12689b.f10337d, EnumC0254cw.f2726b);
                        ph2 ph2Var2 = this.f12689b;
                        w71 w71Var3 = (w71) ph2Var2.f10337d;
                        jm2 jm2Var = w71Var3.f13732A;
                        String str = w71Var3.f13733B;
                        String strM6480a = ph2.m6480a(ph2Var2, w71Var3.f13747n.m5376a());
                        String str2 = (String) ((w71) this.f12689b.f10337d).f13747n.m5376a().f6118a.get(lg0.f7224e);
                        if (str2 == null) {
                            str2 = "";
                        }
                        ph2 ph2Var3 = this.f12689b;
                        String strM6481b = ph2.m6481b(ph2Var3, (ce2) ((w71) ph2Var3.f10337d).f13747n.m5376a().f6118a.get(ay0.f1041b));
                        jm2Var.f6272a.mo6868d(jm2.f6269c, y31.m8727A(str), y31.m8730x(strM6480a, str2));
                        jm2Var.f6272a.mo6869j(jm2.f6271e, 1L, y31.m8727A(str), y31.m8730x(strM6481b, strM6480a, str2));
                    }
                } else {
                    wx0.m8393q("Unexpected non-null activeTransport", w71Var.f13757x == null);
                    ph2 ph2Var4 = this.f12689b;
                    ((t71) ph2Var4.f10336c).mo1059d(((w71) ph2Var4.f10337d).f13759z);
                }
                break;
            default:
                ph2 ph2Var5 = this.f12689b;
                ((w71) ph2Var5.f10337d).f13754u.remove((t71) ph2Var5.f10336c);
                if (((w71) this.f12689b.f10337d).f13758y.f3204a == EnumC0254cw.f2729e && ((w71) this.f12689b.f10337d).f13754u.isEmpty()) {
                    w71 w71Var4 = (w71) this.f12689b.f10337d;
                    w71Var4.f13746m.execute(new p71(w71Var4, 2));
                    break;
                }
                break;
        }
    }
}
