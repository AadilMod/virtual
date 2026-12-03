package p000;

/* JADX INFO: loaded from: classes.dex */
public final class jq0 implements jt1, lm2 {

    /* JADX INFO: renamed from: a */
    public final xq0 f6316a;

    /* JADX INFO: renamed from: b */
    public ra0 f6317b;

    public jq0(xq0 xq0Var) {
        this.f6316a = xq0Var;
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: a */
    public final void mo722a() {
        this.f6316a.mo1794a();
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: b */
    public final void mo723b(ra0 ra0Var) {
        this.f6317b = ra0Var;
        this.f6316a.mo1796g(this);
    }

    @Override // p000.lm2
    public final void cancel() {
        this.f6317b.mo724c();
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: e */
    public final void mo725e(Object obj) {
        this.f6316a.mo603e(obj);
    }

    @Override // p000.jt1
    public final void onError(Throwable th) {
        this.f6316a.onError(th);
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
    }
}
