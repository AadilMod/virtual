package p000;

/* JADX INFO: loaded from: classes.dex */
public final class at1 implements jt1, ra0 {

    /* JADX INFO: renamed from: a */
    public final gh2 f1005a;

    /* JADX INFO: renamed from: b */
    public final mg3 f1006b;

    /* JADX INFO: renamed from: c */
    public ra0 f1007c;

    /* JADX INFO: renamed from: d */
    public boolean f1008d;

    public at1(gh2 gh2Var, mg3 mg3Var) {
        this.f1005a = gh2Var;
        this.f1006b = mg3Var;
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: a */
    public final void mo722a() {
        if (this.f1008d) {
            return;
        }
        this.f1008d = true;
        this.f1005a.onSuccess(Boolean.FALSE);
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: b */
    public final void mo723b(ra0 ra0Var) {
        if (ua0.m7669t(this.f1007c, ra0Var)) {
            this.f1007c = ra0Var;
            this.f1005a.mo2747b(this);
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        this.f1007c.mo724c();
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: e */
    public final void mo725e(Object obj) {
        if (this.f1008d) {
            return;
        }
        try {
            if (this.f1006b.test(obj)) {
                this.f1008d = true;
                this.f1007c.mo724c();
                this.f1005a.onSuccess(Boolean.TRUE);
            }
        } catch (Throwable th) {
            lt2.m5156N(th);
            this.f1007c.mo724c();
            onError(th);
        }
    }

    @Override // p000.jt1
    public final void onError(Throwable th) {
        if (this.f1008d) {
            AbstractC0694on.m6246n(th);
        } else {
            this.f1008d = true;
            this.f1005a.onError(th);
        }
    }
}
