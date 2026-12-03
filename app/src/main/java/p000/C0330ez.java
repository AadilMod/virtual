package p000;

/* JADX INFO: renamed from: ez */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0330ez implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3721a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vt0 f3722b;

    public /* synthetic */ C0330ez(vt0 vt0Var, int i) {
        this.f3721a = i;
        this.f3722b = vt0Var;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        int i = this.f3721a;
        vt0 vt0Var = this.f3722b;
        switch (i) {
            case 0:
                C0661nz.f8748g = null;
                vt0Var.invoke(Boolean.TRUE);
                return fu2.f4218a;
            case 1:
                gx2 gx2VarMo6996a = ((rg0) vt0Var.invoke((kp1) obj)).mo6996a();
                if (gx2VarMo6996a == null) {
                    return sg0.f11959d;
                }
                ug0 ug0Var = rg0.f11501a;
                return w11.m8125z(!gx2VarMo6996a.m3564Y());
            default:
                gx2 gx2VarMo6996a2 = ((rg0) vt0Var.invoke((kp1) obj)).mo6996a();
                if (gx2VarMo6996a2 == null) {
                    return sg0.f11959d;
                }
                ug0 ug0Var2 = rg0.f11501a;
                return w11.m8125z(gx2VarMo6996a2.m3564Y());
        }
    }
}
