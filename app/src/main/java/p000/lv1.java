package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class lv1 extends ay0 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ay0 f7473m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ nv1 f7474n;

    public lv1(nv1 nv1Var, ay0 ay0Var) {
        this.f7474n = nv1Var;
        this.f7473m = ay0Var;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: G */
    public final void mo764G() {
        this.f7473m.mo764G();
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: H */
    public final void mo765H(int i) {
        this.f7473m.mo765H(i);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: I */
    public final void mo766I(int i, long j, long j2) {
        this.f7473m.mo766I(i, j, j2);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: J */
    public final void mo767J(long j) {
        this.f7473m.mo767J(j);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: K */
    public final void mo768K(long j) {
        this.f7473m.mo768K(j);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: M */
    public final void mo769M() {
        this.f7473m.mo769M();
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: N */
    public final void mo770N(String str) {
        this.f7473m.mo770N(str);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: O */
    public final void mo771O(String str, String str2) {
        this.f7473m.mo771O(str, str2);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: R */
    public final void mo772R(ak2 ak2Var) {
        fv1 fv1Var = this.f7474n.f8701a;
        boolean zM240f = ak2Var.m240f();
        kv1 kv1Var = fv1Var.f4227a;
        if (kv1Var.f6976e != null || kv1Var.f6977f != null) {
            ev1 ev1Var = fv1Var.f4228b;
            if (zM240f) {
                ((AtomicLong) ev1Var.f3682b).getAndIncrement();
            } else {
                ((AtomicLong) ev1Var.f3683c).getAndIncrement();
            }
        }
        this.f7473m.mo772R(ak2Var);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: S */
    public final void mo773S(C0490jc c0490jc, fn1 fn1Var) {
        this.f7473m.mo773S(c0490jc, fn1Var);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: f */
    public final void mo777f() {
        this.f7473m.mo777f();
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: q */
    public final void mo780q() {
        this.f7473m.mo780q();
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: r */
    public final void mo781r(fn1 fn1Var) {
        this.f7473m.mo781r(fn1Var);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: s */
    public final void mo782s(int i) {
        this.f7473m.mo782s(i);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: t */
    public final void mo783t(int i, long j, long j2) {
        this.f7473m.mo783t(i, j, j2);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f7473m, "delegate");
        return y90VarM8980u.toString();
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: u */
    public final void mo784u(fn1 fn1Var) {
        this.f7473m.mo784u(fn1Var);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: v */
    public final void mo785v(long j) {
        this.f7473m.mo785v(j);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: w */
    public final void mo786w(long j) {
        this.f7473m.mo786w(j);
    }
}
