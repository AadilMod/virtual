package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class tk1 extends AtomicReference implements pk1 {

    /* JADX INFO: renamed from: a */
    public final sk1 f12429a;

    /* JADX INFO: renamed from: b */
    public final int f12430b;

    public tk1(sk1 sk1Var, int i) {
        this.f12429a = sk1Var;
        this.f12430b = i;
    }

    @Override // p000.pk1
    /* JADX INFO: renamed from: a */
    public final void mo2746a() {
        sk1 sk1Var = this.f12429a;
        if (sk1Var.getAndSet(0) > 0) {
            sk1Var.m7313a(this.f12430b);
            sk1Var.f12027a.mo2746a();
        }
    }

    @Override // p000.pk1, p000.gh2
    /* JADX INFO: renamed from: b */
    public final void mo2747b(ra0 ra0Var) {
        ua0.m7668s(this, ra0Var);
    }

    @Override // p000.pk1, p000.gh2
    public final void onError(Throwable th) {
        sk1 sk1Var = this.f12429a;
        if (sk1Var.getAndSet(0) <= 0) {
            AbstractC0694on.m6246n(th);
        } else {
            sk1Var.m7313a(this.f12430b);
            sk1Var.f12027a.onError(th);
        }
    }

    @Override // p000.pk1, p000.gh2
    public final void onSuccess(Object obj) {
        sk1 sk1Var = this.f12429a;
        pk1 pk1Var = sk1Var.f12027a;
        Object[] objArr = sk1Var.f12030d;
        objArr[this.f12430b] = obj;
        if (sk1Var.decrementAndGet() == 0) {
            try {
                pk1Var.onSuccess(sk1Var.f12028b.apply(objArr));
            } catch (Throwable th) {
                lt2.m5156N(th);
                pk1Var.onError(th);
            }
        }
    }
}
