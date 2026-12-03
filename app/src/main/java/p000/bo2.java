package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bo2 extends gh0 {

    /* JADX INFO: renamed from: d */
    public final t22 f1366d;

    public bo2(t22 t22Var) {
        this.f1366d = t22Var;
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: a */
    public final gh0 mo1121a(t22 t22Var) {
        return new bo2(t22Var);
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: b */
    public final f20 mo1122b(C0112cn c0112cn, t22 t22Var) {
        return null;
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: d */
    public final t22 mo1124d() {
        return this.f1366d;
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: e */
    public final boolean mo1125e(gh0 gh0Var) {
        return gh0Var instanceof bo2;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof bo2) && ((bo2) obj).f1366d.equals(this.f1366d);
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: f */
    public final boolean mo1126f(int i) {
        return false;
    }

    public final int hashCode() {
        return this.f1366d.hashCode();
    }

    @Override // p000.gh0
    /* JADX INFO: renamed from: c */
    public final void mo1123c(u30 u30Var) {
    }
}
