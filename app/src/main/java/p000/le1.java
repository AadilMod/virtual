package p000;

/* JADX INFO: loaded from: classes.dex */
public final class le1 extends me1 implements cc1 {

    /* JADX INFO: renamed from: e */
    public final hc1 f7205e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ lp1 f7206f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le1(lp1 lp1Var, hc1 hc1Var, kt1 kt1Var) {
        super(lp1Var, kt1Var);
        this.f7206f = lp1Var;
        this.f7205e = hc1Var;
    }

    @Override // p000.me1
    /* JADX INFO: renamed from: b */
    public final void mo5030b() {
        this.f7205e.mo3682i().m4450f(this);
    }

    @Override // p000.me1
    /* JADX INFO: renamed from: c */
    public final boolean mo5031c(hc1 hc1Var) {
        return this.f7205e == hc1Var;
    }

    @Override // p000.me1
    /* JADX INFO: renamed from: d */
    public final boolean mo4737d() {
        return this.f7205e.mo3682i().f6123c.compareTo(wb1.f13811d) >= 0;
    }

    @Override // p000.cc1
    /* JADX INFO: renamed from: f */
    public final void mo1375f(hc1 hc1Var, vb1 vb1Var) {
        hc1 hc1Var2 = this.f7205e;
        wb1 wb1Var = hc1Var2.mo3682i().f6123c;
        if (wb1Var == wb1.f13808a) {
            this.f7206f.mo5121g(this.f7738a);
            return;
        }
        wb1 wb1Var2 = null;
        while (wb1Var2 != wb1Var) {
            m5326a(mo4737d());
            wb1Var2 = wb1Var;
            wb1Var = hc1Var2.mo3682i().f6123c;
        }
    }
}
