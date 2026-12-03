package p000;

/* JADX INFO: loaded from: classes.dex */
public final class c02 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1519a;

    /* JADX INFO: renamed from: b */
    public final b02 f1520b;

    public /* synthetic */ c02(b02 b02Var, int i) {
        this.f1519a = i;
        this.f1520b = b02Var;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f1519a;
        b02 b02Var = this.f1520b;
        switch (i) {
            case 0:
                pt1 pt1Var = new pt1(b02Var);
                int i2 = fp0.f4086a;
                hl0.m3746k(3, "mode is null");
                vq0 vq0VarM3119c = new qp0(pt1Var, 0).m3119c();
                vq0VarM3119c.m8029f();
                return vq0VarM3119c;
            default:
                return (a02) b02Var.f1076a;
        }
    }
}
