package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ea2 extends ye3 {

    /* JADX INFO: renamed from: i */
    public final ye3 f3398i;

    /* JADX INFO: renamed from: j */
    public final C1058yf f3399j;

    public ea2(ye3 ye3Var, C1058yf c1058yf) {
        this.f3398i = ye3Var;
        this.f3399j = c1058yf;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: B */
    public final void mo2619B(ay0 ay0Var) {
        this.f3398i.mo2619B(new da2(this, ay0Var));
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: m */
    public String mo2620m() {
        return this.f3398i.mo2620m();
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f3398i, "delegate");
        return y90VarM8980u.toString();
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: x */
    public final void mo2621x() {
        this.f3398i.mo2621x();
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: z */
    public final void mo2622z() {
        this.f3398i.mo2622z();
        C1058yf c1058yf = this.f3399j;
        fo2 fo2Var = c1058yf.f14932b;
        fo2Var.m3115d();
        fo2Var.execute(new RunnableC0590m1(c1058yf, 6));
    }
}
