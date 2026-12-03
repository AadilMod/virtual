package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ek1 implements pk1, ra0, gh2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3537a;

    /* JADX INFO: renamed from: b */
    public final pk1 f3538b;

    /* JADX INFO: renamed from: c */
    public final vy1 f3539c;

    /* JADX INFO: renamed from: d */
    public ra0 f3540d;

    public /* synthetic */ ek1(pk1 pk1Var, vy1 vy1Var, int i) {
        this.f3537a = i;
        this.f3538b = pk1Var;
        this.f3539c = vy1Var;
    }

    @Override // p000.pk1
    /* JADX INFO: renamed from: a */
    public void mo2746a() {
        this.f3538b.mo2746a();
    }

    @Override // p000.pk1, p000.gh2
    /* JADX INFO: renamed from: b */
    public final void mo2747b(ra0 ra0Var) {
        int i = this.f3537a;
        pk1 pk1Var = this.f3538b;
        switch (i) {
            case 0:
                if (ua0.m7669t(this.f3540d, ra0Var)) {
                    this.f3540d = ra0Var;
                    pk1Var.mo2747b(this);
                }
                break;
            default:
                if (ua0.m7669t(this.f3540d, ra0Var)) {
                    this.f3540d = ra0Var;
                    pk1Var.mo2747b(this);
                }
                break;
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        int i = this.f3537a;
        ua0 ua0Var = ua0.f12714a;
        switch (i) {
            case 0:
                ra0 ra0Var = this.f3540d;
                this.f3540d = ua0Var;
                ra0Var.mo724c();
                break;
            default:
                ra0 ra0Var2 = this.f3540d;
                this.f3540d = ua0Var;
                ra0Var2.mo724c();
                break;
        }
    }

    @Override // p000.pk1, p000.gh2
    public final void onError(Throwable th) {
        int i = this.f3537a;
        pk1 pk1Var = this.f3538b;
        switch (i) {
            case 0:
                pk1Var.onError(th);
                break;
            default:
                pk1Var.onError(th);
                break;
        }
    }

    @Override // p000.pk1, p000.gh2
    public final void onSuccess(Object obj) {
        int i = this.f3537a;
        vy1 vy1Var = this.f3539c;
        pk1 pk1Var = this.f3538b;
        switch (i) {
            case 0:
                try {
                    if (!vy1Var.test(obj)) {
                        pk1Var.mo2746a();
                    } else {
                        pk1Var.onSuccess(obj);
                    }
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    pk1Var.onError(th);
                    return;
                }
                break;
            default:
                try {
                    if (!vy1Var.test(obj)) {
                        pk1Var.mo2746a();
                    } else {
                        pk1Var.onSuccess(obj);
                    }
                } catch (Throwable th2) {
                    lt2.m5156N(th2);
                    pk1Var.onError(th2);
                }
                break;
        }
    }
}
