package p000;

/* JADX INFO: loaded from: classes.dex */
public final class up0 extends f60 implements xq0 {

    /* JADX INFO: renamed from: c */
    public lm2 f12909c;

    /* JADX INFO: renamed from: d */
    public long f12910d;

    /* JADX INFO: renamed from: e */
    public boolean f12911e;

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        if (this.f12911e) {
            return;
        }
        this.f12911e = true;
        this.f3800a.mo1794a();
    }

    @Override // p000.lm2
    public final void cancel() {
        set(4);
        this.f3801b = null;
        this.f12909c.cancel();
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (this.f12911e) {
            return;
        }
        long j = this.f12910d;
        if (j != 0) {
            this.f12910d = j + 1;
            return;
        }
        this.f12911e = true;
        this.f12909c.cancel();
        m2988c(obj);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7061s(this.f12909c, lm2Var)) {
            this.f12909c = lm2Var;
            this.f3800a.mo1796g(this);
            lm2Var.mo2348d(Long.MAX_VALUE);
        }
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        if (this.f12911e) {
            AbstractC0694on.m6246n(th);
        } else {
            this.f12911e = true;
            this.f3800a.onError(th);
        }
    }
}
