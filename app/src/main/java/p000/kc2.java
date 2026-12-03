package p000;

/* JADX INFO: loaded from: classes.dex */
public final class kc2 implements cc1, AutoCloseable {

    /* JADX INFO: renamed from: a */
    public final String f6727a;

    /* JADX INFO: renamed from: b */
    public final jc2 f6728b;

    /* JADX INFO: renamed from: c */
    public boolean f6729c;

    public kc2(String str, jc2 jc2Var) {
        this.f6727a = str;
        this.f6728b = jc2Var;
    }

    @Override // p000.cc1
    /* JADX INFO: renamed from: f */
    public final void mo1375f(hc1 hc1Var, vb1 vb1Var) {
        if (vb1Var == vb1.ON_DESTROY) {
            this.f6729c = false;
            hc1Var.mo3682i().m4450f(this);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4708g(ev1 ev1Var, jc1 jc1Var) {
        ev1Var.getClass();
        jc1Var.getClass();
        if (this.f6729c) {
            C0933v1.m7860g("Already attached to lifecycleOwner");
            return;
        }
        this.f6729c = true;
        jc1Var.m4445a(this);
        ev1Var.m2825I(this.f6727a, (ts0) this.f6728b.f6130a.f11746f);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
