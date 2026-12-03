package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ht */
/* JADX INFO: loaded from: classes.dex */
public final class C0435ht extends AtomicReference implements InterfaceC0700ot, ra0, pk1, jt1, gh2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5213a;

    /* JADX INFO: renamed from: b */
    public final Object f5214b;

    /* JADX INFO: renamed from: c */
    public final Object f5215c;

    public C0435ht(pk1 pk1Var) {
        this.f5213a = 3;
        this.f5215c = pk1Var;
        this.f5214b = new df0(2);
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: a */
    public void mo1327a() {
        int i = this.f5213a;
        Object obj = this.f5215c;
        Object obj2 = this.f5214b;
        switch (i) {
            case 0:
                ((AbstractC0398gt) obj).m3516c(new C0097c8(19, this, (InterfaceC0700ot) obj2));
                break;
            case 1:
                ((InterfaceC0700ot) obj2).mo1327a();
                break;
            case 2:
                ((jt1) obj2).mo722a();
                break;
            case 3:
                ((pk1) obj).mo2746a();
                break;
            default:
                ra0 ra0Var = (ra0) get();
                if (ra0Var != ua0.f12714a && compareAndSet(ra0Var, null)) {
                    ((xj1) obj).m8564b(new te0(24, (pk1) obj2, this));
                    break;
                }
                break;
        }
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: b */
    public final void mo1328b(ra0 ra0Var) {
        int i = this.f5213a;
        Object obj = this.f5214b;
        switch (i) {
            case 0:
                if (ua0.m7668s(this, ra0Var)) {
                    ((InterfaceC0700ot) obj).mo1328b(this);
                }
                break;
            case 1:
                ua0.m7667q(this, ra0Var);
                break;
            case 2:
                ua0.m7667q(this, ra0Var);
                break;
            case 3:
                ua0.m7668s(this, ra0Var);
                break;
            case 4:
                if (ua0.m7668s(this, ra0Var)) {
                    ((pk1) obj).mo2747b(this);
                }
                break;
            default:
                if (ua0.m7668s(this, ra0Var)) {
                    ((gh2) obj).mo2747b(this);
                }
                break;
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        switch (this.f5213a) {
            case 0:
                ua0.m7665a(this);
                break;
            case 1:
                ua0.m7665a(this);
                break;
            case 2:
                ua0.m7665a(this);
                break;
            case 3:
                ua0.m7665a(this);
                df0 df0Var = (df0) this.f5214b;
                df0Var.getClass();
                ua0.m7665a(df0Var);
                break;
            case 4:
                ua0.m7665a(this);
                break;
            default:
                ua0.m7665a(this);
                break;
        }
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: e */
    public void mo725e(Object obj) {
        ((jt1) this.f5214b).mo725e(obj);
    }

    @Override // p000.InterfaceC0700ot
    public final void onError(Throwable th) {
        int i = this.f5213a;
        Object obj = this.f5215c;
        Object obj2 = this.f5214b;
        switch (i) {
            case 0:
                ((InterfaceC0700ot) obj2).onError(th);
                break;
            case 1:
                ((InterfaceC0700ot) obj2).onError(th);
                break;
            case 2:
                ((jt1) obj2).onError(th);
                break;
            case 3:
                ((pk1) obj).onError(th);
                break;
            case 4:
                ((pk1) obj2).onError(th);
                break;
            default:
                gh2 gh2Var = (gh2) obj2;
                try {
                    ((eh2) ((w90) obj).f13779b).m2727a(new ev1(13, this, gh2Var));
                } catch (Throwable th2) {
                    lt2.m5156N(th2);
                    gh2Var.onError(new C1036xu(th, th2));
                }
                break;
        }
    }

    @Override // p000.pk1, p000.gh2
    public void onSuccess(Object obj) {
        int i = this.f5213a;
        Object obj2 = this.f5215c;
        Object obj3 = this.f5214b;
        switch (i) {
            case 1:
                try {
                    Object objApply = ((ku0) obj2).apply(obj);
                    xk1.m8604v(objApply, "The mapper returned a null CompletableSource");
                    AbstractC0398gt abstractC0398gt = (AbstractC0398gt) objApply;
                    if (!ua0.m7666d((ra0) get())) {
                        abstractC0398gt.m3516c(this);
                    }
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    onError(th);
                    return;
                }
                break;
            case 2:
                try {
                    ((lt2) ((qm0) obj2).apply(obj)).m5182K(this);
                } catch (Throwable th2) {
                    lt2.m5156N(th2);
                    ((jt1) obj3).onError(th2);
                    return;
                }
                break;
            case 3:
                ((pk1) obj2).onSuccess(obj);
                break;
            case 4:
                ((pk1) obj3).onSuccess(obj);
                break;
            default:
                ((gh2) obj3).onSuccess(obj);
                break;
        }
    }

    public /* synthetic */ C0435ht(int i, Object obj, Object obj2) {
        this.f5213a = i;
        this.f5214b = obj;
        this.f5215c = obj2;
    }
}
