package p000;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class wq0 extends fp0 {

    /* JADX INFO: renamed from: b */
    public final Object f14016b;

    /* JADX INFO: renamed from: c */
    public final ku0 f14017c;

    public wq0(Object obj, ku0 ku0Var) {
        this.f14016b = obj;
        this.f14017c = ku0Var;
    }

    @Override // p000.fp0
    /* JADX INFO: renamed from: e */
    public final void mo1150e(xq0 xq0Var) {
        try {
            Object objApply = this.f14017c.apply(this.f14016b);
            xk1.m8604v(objApply, "The mapper returned a null Publisher");
            r12 r12Var = (r12) objApply;
            if (!(r12Var instanceof Callable)) {
                r12Var.mo3117a(xq0Var);
                return;
            }
            try {
                Object objCall = ((Callable) r12Var).call();
                if (objCall == null) {
                    nf0.m5619a(xq0Var);
                } else {
                    xq0Var.mo1796g(new wc2(xq0Var, objCall));
                }
            } catch (Throwable th) {
                lt2.m5156N(th);
                nf0.m5620c(th, xq0Var);
            }
        } catch (Throwable th2) {
            nf0.m5620c(th2, xq0Var);
        }
    }
}
