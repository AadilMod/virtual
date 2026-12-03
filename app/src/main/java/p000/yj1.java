package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class yj1 extends AtomicReference implements pk1, ra0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15001a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f15002b;

    /* JADX INFO: renamed from: c */
    public final Object f15003c;

    /* JADX INFO: renamed from: d */
    public Object f15004d;

    public yj1() {
        w11 w11Var = xx0.f14612n;
        vg3 vg3Var = xx0.f14613o;
        ae0 ae0Var = xx0.f14611m;
        this.f15002b = w11Var;
        this.f15003c = vg3Var;
        this.f15004d = ae0Var;
    }

    @Override // p000.pk1
    /* JADX INFO: renamed from: a */
    public final void mo2746a() {
        switch (this.f15001a) {
            case 0:
                lazySet(ua0.f12714a);
                try {
                    ((ae0) this.f15004d).getClass();
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    AbstractC0694on.m6246n(th);
                    return;
                }
                break;
            default:
                ((pk1) this.f15002b).mo2746a();
                break;
        }
    }

    @Override // p000.pk1, p000.gh2
    /* JADX INFO: renamed from: b */
    public final void mo2747b(ra0 ra0Var) {
        switch (this.f15001a) {
            case 0:
                ua0.m7668s(this, ra0Var);
                break;
            default:
                if (ua0.m7669t((ra0) this.f15004d, ra0Var)) {
                    this.f15004d = ra0Var;
                    ((pk1) this.f15002b).mo2747b(this);
                }
                break;
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        switch (this.f15001a) {
            case 0:
                ua0.m7665a(this);
                break;
            default:
                ua0.m7665a(this);
                ((ra0) this.f15004d).mo724c();
                break;
        }
    }

    @Override // p000.pk1, p000.gh2
    public final void onError(Throwable th) {
        switch (this.f15001a) {
            case 0:
                lazySet(ua0.f12714a);
                try {
                    ((vg3) this.f15003c).accept(th);
                } catch (Throwable th2) {
                    lt2.m5156N(th2);
                    AbstractC0694on.m6246n(new C1036xu(th, th2));
                    return;
                }
                break;
            default:
                ((pk1) this.f15002b).onError(th);
                break;
        }
    }

    @Override // p000.pk1, p000.gh2
    public final void onSuccess(Object obj) {
        int i = this.f15001a;
        Object obj2 = this.f15002b;
        switch (i) {
            case 0:
                lazySet(ua0.f12714a);
                try {
                    ((w11) obj2).getClass();
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    AbstractC0694on.m6246n(th);
                }
                break;
            default:
                try {
                    Object objApply = ((ku0) this.f15003c).apply(obj);
                    xk1.m8604v(objApply, "The mapper returned a null MaybeSource");
                    xj1 xj1Var = (xj1) objApply;
                    if (!ua0.m7666d((ra0) get())) {
                        xj1Var.m8564b(new w73(this));
                    }
                } catch (Exception e) {
                    lt2.m5156N(e);
                    ((pk1) obj2).onError(e);
                    return;
                }
                break;
        }
    }

    public yj1(pk1 pk1Var, ku0 ku0Var) {
        this.f15002b = pk1Var;
        this.f15003c = ku0Var;
    }
}
