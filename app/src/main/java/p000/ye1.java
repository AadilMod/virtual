package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ye1 extends lp1 {

    /* JADX INFO: renamed from: l */
    public final n73 f14919l;

    /* JADX INFO: renamed from: m */
    public hc1 f14920m;

    /* JADX INFO: renamed from: n */
    public C0351fj f14921n;

    public ye1(n73 n73Var) {
        this.f14919l = n73Var;
        if (n73Var.f8268a == null) {
            n73Var.f8268a = this;
        } else {
            C0933v1.m7860g("There is already a listener registered");
            throw null;
        }
    }

    @Override // p000.lp1
    /* JADX INFO: renamed from: e */
    public final void mo5119e() {
        n73 n73Var = this.f14919l;
        n73Var.f8269b = true;
        n73Var.f8271d = false;
        n73Var.f8270c = false;
        n73Var.f8276i.drainPermits();
        n73Var.m5569c();
    }

    @Override // p000.lp1
    /* JADX INFO: renamed from: f */
    public final void mo5120f() {
        this.f14919l.f8269b = false;
    }

    @Override // p000.lp1
    /* JADX INFO: renamed from: g */
    public final void mo5121g(kt1 kt1Var) {
        super.mo5121g(kt1Var);
        this.f14920m = null;
        this.f14921n = null;
    }

    /* JADX INFO: renamed from: i */
    public final void m8822i() {
        hc1 hc1Var = this.f14920m;
        C0351fj c0351fj = this.f14921n;
        if (hc1Var == null || c0351fj == null) {
            return;
        }
        super.mo5121g(c0351fj);
        m5118d(hc1Var, c0351fj);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.f14919l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
