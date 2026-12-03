package p000;

/* JADX INFO: loaded from: classes.dex */
public final class tp0 extends AbstractC0968w {

    /* JADX INFO: renamed from: c */
    public final qm0 f12474c;

    /* JADX INFO: renamed from: d */
    public final w11 f12475d;

    /* JADX INFO: renamed from: e */
    public final ae0 f12476e;

    /* JADX INFO: renamed from: f */
    public final ae0 f12477f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp0(fp0 fp0Var, qm0 qm0Var) {
        super(fp0Var);
        w11 w11Var = xx0.f14612n;
        ae0 ae0Var = xx0.f14611m;
        this.f12474c = qm0Var;
        this.f12475d = w11Var;
        this.f12476e = ae0Var;
        this.f12477f = ae0Var;
    }

    @Override // p000.fp0
    /* JADX INFO: renamed from: e */
    public final void mo1150e(xq0 xq0Var) {
        boolean z = xq0Var instanceof InterfaceC0739pv;
        fp0 fp0Var = this.f13659b;
        qm0 qm0Var = this.f12474c;
        if (z) {
            fp0Var.m3120d(new rp0((InterfaceC0739pv) xq0Var, qm0Var, this.f12475d, this.f12476e, this.f12477f));
        } else {
            fp0Var.m3120d(new sp0(xq0Var, qm0Var, this.f12475d, this.f12476e, this.f12477f));
        }
    }
}
