package p000;

/* JADX INFO: loaded from: classes.dex */
public final class wp0 implements xq0, ra0 {

    /* JADX INFO: renamed from: a */
    public final pk1 f14007a;

    /* JADX INFO: renamed from: b */
    public lm2 f14008b;

    /* JADX INFO: renamed from: c */
    public long f14009c;

    /* JADX INFO: renamed from: d */
    public boolean f14010d;

    public wp0(pk1 pk1Var) {
        this.f14007a = pk1Var;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        this.f14008b = rm2.f11600a;
        if (this.f14010d) {
            return;
        }
        this.f14010d = true;
        this.f14007a.mo2746a();
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        this.f14008b.cancel();
        this.f14008b = rm2.f11600a;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (this.f14010d) {
            return;
        }
        long j = this.f14009c;
        if (j != 0) {
            this.f14009c = j + 1;
            return;
        }
        this.f14010d = true;
        this.f14008b.cancel();
        this.f14008b = rm2.f11600a;
        this.f14007a.onSuccess(obj);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7061s(this.f14008b, lm2Var)) {
            this.f14008b = lm2Var;
            this.f14007a.mo2747b(this);
            lm2Var.mo2348d(Long.MAX_VALUE);
        }
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        if (this.f14010d) {
            AbstractC0694on.m6246n(th);
            return;
        }
        this.f14010d = true;
        this.f14008b = rm2.f11600a;
        this.f14007a.onError(th);
    }
}
