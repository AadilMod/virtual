package p000;

/* JADX INFO: renamed from: bd */
/* JADX INFO: loaded from: classes.dex */
public final class C0066bd extends v41 {

    /* JADX INFO: renamed from: v */
    public final f40 f1246v;

    /* JADX INFO: renamed from: w */
    public v41 f1247w;

    /* JADX INFO: renamed from: x */
    public ue1 f1248x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ C0102cd f1249y;

    public C0066bd(C0102cd c0102cd, f40 f40Var) {
        this.f1249y = c0102cd;
        this.f1246v = f40Var;
        ue1 ue1Var = c0102cd.f1650c;
        this.f1248x = ue1Var;
        this.f1247w = ue1Var.mo1028b(f40Var);
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: b */
    public final ak2 mo596b(re1 re1Var) {
        ff2 ff2Var = (ff2) re1Var.f11488c;
        if (ff2Var == null) {
            ff2Var = new ff2(this.f1249y.f1650c, null);
        }
        Object obj = ff2Var.f3913b;
        ue1 ue1Var = ff2Var.f3912a;
        ue1 ue1Var2 = this.f1248x;
        f40 f40Var = this.f1246v;
        if (ue1Var2 == null || !ue1Var.mo1027a().equals(this.f1248x.mo1027a())) {
            f40Var.mo2973y(EnumC0254cw.f2725a, new oe1(qe1.f10882g));
            this.f1247w.mo598v();
            this.f1248x = ue1Var;
            v41 v41Var = this.f1247w;
            this.f1247w = ue1Var.mo1028b(f40Var);
            f40Var.mo2967k().mo6260k(2, "Load balancer changed from {0} to {1}", v41Var.getClass().getSimpleName(), this.f1247w.getClass().getSimpleName());
        }
        if (obj != null) {
            f40Var.mo2967k().mo6260k(1, "Load-balancing config: {0}", obj);
        }
        v41 v41Var2 = this.f1247w;
        C0490jc c0490jc = C0490jc.f6117b;
        return v41Var2.mo596b(new re1(re1Var.f11486a, re1Var.f11487b, obj));
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: o */
    public final void mo597o(ak2 ak2Var) {
        this.f1247w.mo597o(ak2Var);
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: r */
    public final void mo1015r() {
        this.f1247w.mo1015r();
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: v */
    public final void mo598v() {
        this.f1247w.mo598v();
        this.f1247w = null;
    }
}
