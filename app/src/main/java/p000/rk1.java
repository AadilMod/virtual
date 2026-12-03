package p000;

/* JADX INFO: loaded from: classes.dex */
public final class rk1 extends f60 implements pk1 {

    /* JADX INFO: renamed from: c */
    public ra0 f11580c;

    @Override // p000.pk1
    /* JADX INFO: renamed from: a */
    public final void mo2746a() {
        this.f3800a.mo1794a();
    }

    @Override // p000.pk1, p000.gh2
    /* JADX INFO: renamed from: b */
    public final void mo2747b(ra0 ra0Var) {
        if (ua0.m7669t(this.f11580c, ra0Var)) {
            this.f11580c = ra0Var;
            this.f3800a.mo1796g(this);
        }
    }

    @Override // p000.lm2
    public final void cancel() {
        set(4);
        this.f3801b = null;
        this.f11580c.mo724c();
    }

    @Override // p000.pk1, p000.gh2
    public final void onError(Throwable th) {
        this.f3800a.onError(th);
    }
}
