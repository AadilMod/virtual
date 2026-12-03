package p000;

/* JADX INFO: renamed from: pt */
/* JADX INFO: loaded from: classes.dex */
public final class C0737pt implements InterfaceC0700ot, ra0, pk1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10492a;

    /* JADX INFO: renamed from: b */
    public ra0 f10493b;

    /* JADX INFO: renamed from: c */
    public final Object f10494c;

    /* JADX INFO: renamed from: d */
    public final Object f10495d;

    public C0737pt(C0775qt c0775qt, InterfaceC0700ot interfaceC0700ot) {
        this.f10492a = 0;
        this.f10495d = c0775qt;
        this.f10494c = interfaceC0700ot;
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: a */
    public final void mo1327a() {
        int i = this.f10492a;
        ua0 ua0Var = ua0.f12714a;
        Object obj = this.f10494c;
        switch (i) {
            case 0:
                InterfaceC0700ot interfaceC0700ot = (InterfaceC0700ot) obj;
                C0775qt c0775qt = (C0775qt) this.f10495d;
                if (this.f10493b != ua0Var) {
                    try {
                        c0775qt.f11124c.run();
                        interfaceC0700ot.mo1327a();
                    } catch (Throwable th) {
                        lt2.m5156N(th);
                        interfaceC0700ot.onError(th);
                        return;
                    }
                    break;
                }
                break;
            case 1:
                ((pk1) obj).mo2746a();
                break;
            default:
                if (this.f10493b != ua0Var) {
                    this.f10493b = ua0Var;
                    ((pk1) obj).mo2746a();
                    break;
                }
                break;
        }
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: b */
    public final void mo1328b(ra0 ra0Var) {
        int i = this.f10492a;
        Object obj = this.f10494c;
        switch (i) {
            case 0:
                InterfaceC0700ot interfaceC0700ot = (InterfaceC0700ot) obj;
                if (ua0.m7669t(this.f10493b, ra0Var)) {
                    this.f10493b = ra0Var;
                    interfaceC0700ot.mo1328b(this);
                }
                break;
            case 1:
                if (ua0.m7669t(this.f10493b, ra0Var)) {
                    this.f10493b = ra0Var;
                    ((pk1) obj).mo2747b(this);
                }
                break;
            default:
                pk1 pk1Var = (pk1) obj;
                if (ua0.m7669t(this.f10493b, ra0Var)) {
                    this.f10493b = ra0Var;
                    pk1Var.mo2747b(this);
                }
                break;
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        int i = this.f10492a;
        ua0 ua0Var = ua0.f12714a;
        switch (i) {
            case 0:
                this.f10493b.mo724c();
                break;
            case 1:
                ra0 ra0Var = this.f10493b;
                this.f10493b = ua0Var;
                ra0Var.mo724c();
                break;
            default:
                this.f10493b.mo724c();
                this.f10493b = ua0Var;
                break;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m6569d(Throwable th) {
        try {
            ((qk1) this.f10495d).f11033c.accept(th);
        } catch (Throwable th2) {
            lt2.m5156N(th2);
            th = new C1036xu(th, th2);
        }
        this.f10493b = ua0.f12714a;
        ((pk1) this.f10494c).onError(th);
    }

    @Override // p000.InterfaceC0700ot
    public final void onError(Throwable th) {
        int i = this.f10492a;
        Object obj = this.f10494c;
        ua0 ua0Var = ua0.f12714a;
        switch (i) {
            case 0:
                C0775qt c0775qt = (C0775qt) this.f10495d;
                if (this.f10493b != ua0Var) {
                    try {
                        c0775qt.f11123b.accept(th);
                    } catch (Throwable th2) {
                        lt2.m5156N(th2);
                        th = new C1036xu(th, th2);
                    }
                    ((InterfaceC0700ot) obj).onError(th);
                } else {
                    AbstractC0694on.m6246n(th);
                }
                break;
            case 1:
                ((pk1) obj).onError(th);
                break;
            default:
                if (this.f10493b != ua0Var) {
                    m6569d(th);
                } else {
                    AbstractC0694on.m6246n(th);
                }
                break;
        }
    }

    @Override // p000.pk1, p000.gh2
    public void onSuccess(Object obj) {
        int i = this.f10492a;
        Object obj2 = this.f10494c;
        Object obj3 = this.f10495d;
        switch (i) {
            case 1:
                pk1 pk1Var = (pk1) obj2;
                try {
                    Object objApply = ((ku0) obj3).apply(obj);
                    xk1.m8604v(objApply, "The mapper returned a null item");
                    pk1Var.onSuccess(objApply);
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    pk1Var.onError(th);
                    return;
                }
                break;
            default:
                ra0 ra0Var = this.f10493b;
                ua0 ua0Var = ua0.f12714a;
                if (ra0Var != ua0Var) {
                    try {
                        ((qk1) obj3).f11032b.accept(obj);
                        this.f10493b = ua0Var;
                        ((pk1) obj2).onSuccess(obj);
                    } catch (Throwable th2) {
                        lt2.m5156N(th2);
                        m6569d(th2);
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ C0737pt(pk1 pk1Var, Object obj, int i) {
        this.f10492a = i;
        this.f10494c = pk1Var;
        this.f10495d = obj;
    }
}
