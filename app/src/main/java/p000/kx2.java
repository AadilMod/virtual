package p000;

/* JADX INFO: loaded from: classes.dex */
public final class kx2 extends gh0 {

    /* JADX INFO: renamed from: d */
    public final l72 f6992d;

    /* JADX INFO: renamed from: e */
    public final jx2 f6993e;

    /* JADX INFO: renamed from: f */
    public final t22 f6994f;

    public kx2(l72 l72Var, jx2 jx2Var, t22 t22Var) {
        this.f6992d = l72Var;
        this.f6993e = jx2Var;
        this.f6994f = t22Var;
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: a */
    public final gh0 mo1121a(t22 t22Var) {
        return new kx2(this.f6992d, this.f6993e, t22Var);
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: b */
    public final f20 mo1122b(C0112cn c0112cn, t22 t22Var) {
        return new f20(this, new t20(new y30(this.f6992d, t22Var.f12212a), c0112cn.f1762b));
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: c */
    public final void mo1123c(u30 u30Var) {
        this.f6993e.mo4612u(u30Var);
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: d */
    public final t22 mo1124d() {
        return this.f6994f;
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: e */
    public final boolean mo1125e(gh0 gh0Var) {
        return (gh0Var instanceof kx2) && ((kx2) gh0Var).f6993e.equals(this.f6993e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kx2)) {
            return false;
        }
        kx2 kx2Var = (kx2) obj;
        return kx2Var.f6993e.equals(this.f6993e) && kx2Var.f6992d.equals(this.f6992d) && kx2Var.f6994f.equals(this.f6994f);
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: f */
    public final boolean mo1126f(int i) {
        return i == 5;
    }

    public final int hashCode() {
        return this.f6994f.hashCode() + ((this.f6992d.hashCode() + (this.f6993e.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ValueEventRegistration";
    }
}
