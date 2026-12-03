package p000;

/* JADX INFO: loaded from: classes.dex */
public final class lp0 extends AbstractC0968w {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f7384c = 0;

    /* JADX INFO: renamed from: d */
    public final int f7385d;

    /* JADX INFO: renamed from: e */
    public final int f7386e;

    /* JADX INFO: renamed from: f */
    public final ku0 f7387f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp0(qp0 qp0Var, int i) {
        super(qp0Var);
        po2 po2Var = xx0.f14609e;
        this.f7387f = po2Var;
        this.f7385d = 3;
        this.f7386e = i;
    }

    @Override // p000.fp0
    /* JADX INFO: renamed from: e */
    public final void mo1150e(xq0 xq0Var) {
        xq0 hp0Var;
        switch (this.f7384c) {
            case 0:
                o41 o41Var = (o41) this.f7387f;
                fp0 fp0Var = this.f13659b;
                if (!xx0.m8689s(fp0Var, xq0Var, o41Var)) {
                    int iM5079t = li2.m5079t(this.f7386e);
                    int i = this.f7385d;
                    if (iM5079t != 1) {
                        hp0Var = iM5079t != 2 ? new ip0(xq0Var, o41Var, i) : new hp0(xq0Var, o41Var, i, true);
                    } else {
                        hp0Var = new hp0(xq0Var, o41Var, i, false);
                    }
                    fp0Var.m3120d(hp0Var);
                    break;
                }
                break;
            default:
                po2 po2Var = (po2) this.f7387f;
                fp0 fp0Var2 = this.f13659b;
                if (!xx0.m8689s(fp0Var2, xq0Var, po2Var)) {
                    fp0Var2.m3120d(new dq0(xq0Var, po2Var, this.f7385d, this.f7386e));
                    break;
                }
                break;
        }
    }

    public lp0(fq0 fq0Var, o41 o41Var) {
        super(fq0Var);
        this.f7387f = o41Var;
        this.f7385d = 2;
        this.f7386e = 1;
    }
}
