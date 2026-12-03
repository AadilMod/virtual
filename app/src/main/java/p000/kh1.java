package p000;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class kh1 extends AbstractC0538kn {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ nh1 f6787a;

    public kh1(nh1 nh1Var) {
        this.f6787a = nh1Var;
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: f */
    public final String mo2353f() {
        return this.f6787a.f8478b;
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: g */
    public final AbstractC0772qq mo2354g(pn1 pn1Var, C0499jl c0499jl) {
        qh1 qh1Var = this.f6787a.f8480d;
        Logger logger = qh1.f10921e0;
        Executor executor = c0499jl.f6242b;
        if (executor == null) {
            executor = qh1Var.f10968j;
        }
        C0958vq c0958vq = new C0958vq(pn1Var, executor, c0499jl, qh1Var.f10956a0, qh1Var.f10938J ? null : this.f6787a.f8480d.f10966h.f5030a.mo3734o(), this.f6787a.f8480d.f10941M);
        c0958vq.f13514n = this.f6787a.f8480d.f10974p;
        return c0958vq;
    }
}
