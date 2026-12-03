package p000;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class jk1 extends xj1 implements Callable {

    /* JADX INFO: renamed from: a */
    public final Callable f6237a;

    public jk1(Callable callable) {
        this.f6237a = callable;
    }

    @Override // p000.xj1
    /* JADX INFO: renamed from: c */
    public final void mo234c(pk1 pk1Var) {
        df0 df0Var = new df0(xx0.f14610f);
        pk1Var.mo2747b(df0Var);
        if (df0Var.m2243d()) {
            return;
        }
        try {
            Object objCall = this.f6237a.call();
            if (df0Var.m2243d()) {
                return;
            }
            if (objCall == null) {
                pk1Var.mo2746a();
            } else {
                pk1Var.onSuccess(objCall);
            }
        } catch (Throwable th) {
            lt2.m5156N(th);
            if (df0Var.m2243d()) {
                AbstractC0694on.m6246n(th);
            } else {
                pk1Var.onError(th);
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f6237a.call();
    }
}
