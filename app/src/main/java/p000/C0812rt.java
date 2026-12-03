package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: rt */
/* JADX INFO: loaded from: classes.dex */
public final class C0812rt extends AtomicReference implements InterfaceC0700ot, ra0, pk1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11665a;

    /* JADX INFO: renamed from: b */
    public boolean f11666b;

    /* JADX INFO: renamed from: c */
    public final Object f11667c;

    /* JADX INFO: renamed from: d */
    public final ku0 f11668d;

    public C0812rt(pk1 pk1Var, ku0 ku0Var) {
        this.f11665a = 1;
        this.f11667c = pk1Var;
        this.f11668d = ku0Var;
        this.f11666b = true;
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: a */
    public final void mo1327a() {
        switch (this.f11665a) {
            case 0:
                ((InterfaceC0700ot) this.f11667c).mo1327a();
                break;
            default:
                ((pk1) this.f11667c).mo2746a();
                break;
        }
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: b */
    public final void mo1328b(ra0 ra0Var) {
        switch (this.f11665a) {
            case 0:
                ua0.m7667q(this, ra0Var);
                break;
            default:
                if (ua0.m7668s(this, ra0Var)) {
                    ((pk1) this.f11667c).mo2747b(this);
                }
                break;
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        switch (this.f11665a) {
            case 0:
                ua0.m7665a(this);
                break;
            default:
                ua0.m7665a(this);
                break;
        }
    }

    @Override // p000.InterfaceC0700ot
    public final void onError(Throwable th) {
        int i = this.f11665a;
        ku0 ku0Var = this.f11668d;
        Object obj = this.f11667c;
        switch (i) {
            case 0:
                InterfaceC0700ot interfaceC0700ot = (InterfaceC0700ot) obj;
                if (this.f11666b) {
                    interfaceC0700ot.onError(th);
                    return;
                }
                this.f11666b = true;
                try {
                    ((p41) ku0Var).getClass();
                    try {
                        mo1328b(ff0.f3909a);
                        mo1327a();
                        return;
                    } catch (NullPointerException e) {
                        throw e;
                    } catch (Throwable th2) {
                        lt2.m5156N(th2);
                        AbstractC0694on.m6246n(th2);
                        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
                        nullPointerException.initCause(th2);
                        throw nullPointerException;
                    }
                } catch (Throwable th3) {
                    lt2.m5156N(th3);
                    interfaceC0700ot.onError(new C1036xu(th, th3));
                    return;
                }
            default:
                pk1 pk1Var = (pk1) obj;
                if (!this.f11666b && !(th instanceof Exception)) {
                    pk1Var.onError(th);
                    return;
                }
                try {
                    Object objApply = ku0Var.apply(th);
                    xk1.m8604v(objApply, "The resumeFunction returned a null MaybeSource");
                    xj1 xj1Var = (xj1) objApply;
                    ua0.m7667q(this, null);
                    xj1Var.m8564b(new te0(23, pk1Var, this));
                    return;
                } catch (Throwable th4) {
                    lt2.m5156N(th4);
                    pk1Var.onError(new C1036xu(th, th4));
                    return;
                }
        }
    }

    @Override // p000.pk1, p000.gh2
    public void onSuccess(Object obj) {
        ((pk1) this.f11667c).onSuccess(obj);
    }

    public C0812rt(InterfaceC0700ot interfaceC0700ot, p41 p41Var) {
        this.f11665a = 0;
        this.f11667c = interfaceC0700ot;
        this.f11668d = p41Var;
    }
}
