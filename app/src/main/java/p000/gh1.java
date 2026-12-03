package p000;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class gh1 extends sr0 {

    /* JADX INFO: renamed from: a */
    public final f71 f4516a;

    /* JADX INFO: renamed from: b */
    public final AbstractC0538kn f4517b;

    /* JADX INFO: renamed from: c */
    public final Executor f4518c;

    /* JADX INFO: renamed from: d */
    public final pn1 f4519d;

    /* JADX INFO: renamed from: e */
    public final C0548kx f4520e;

    /* JADX INFO: renamed from: f */
    public C0499jl f4521f;

    /* JADX INFO: renamed from: g */
    public AbstractC0772qq f4522g;

    public gh1(f71 f71Var, kh1 kh1Var, Executor executor, pn1 pn1Var, C0499jl c0499jl) {
        this.f4516a = f71Var;
        this.f4517b = kh1Var;
        this.f4519d = pn1Var;
        Executor executor2 = c0499jl.f6242b;
        executor = executor2 != null ? executor2 : executor;
        this.f4518c = executor;
        C0463il c0463ilM4493c = C0499jl.m4493c(c0499jl);
        c0463ilM4493c.f5644b = executor;
        this.f4521f = new C0499jl(c0463ilM4493c);
        this.f4520e = C0548kx.m4895b();
    }

    @Override // p000.sr0, p000.AbstractC0772qq
    /* JADX INFO: renamed from: a */
    public final void mo3387a(String str, Throwable th) {
        AbstractC0772qq abstractC0772qq = this.f4522g;
        if (abstractC0772qq != null) {
            abstractC0772qq.mo3387a(str, th);
        }
    }

    @Override // p000.sr0, p000.AbstractC0772qq
    /* JADX INFO: renamed from: e */
    public final void mo3388e(ye3 ye3Var, fn1 fn1Var) {
        C0499jl c0499jl = this.f4521f;
        eh1 eh1Var = qh1.f10927k0;
        pn1 pn1Var = this.f4519d;
        wx0.m8388l(pn1Var, "method");
        wx0.m8388l(fn1Var, "headers");
        wx0.m8388l(c0499jl, "callOptions");
        wx0.m8388l(eh1Var, "pickDetailsConsumer");
        te0 te0VarMo1045a = this.f4516a.mo1045a();
        ak2 ak2Var = (ak2) te0VarMo1045a.f12359b;
        if (!ak2Var.m240f()) {
            this.f4518c.execute(new m60(this, ye3Var, x01.m8428g(ak2Var)));
            this.f4522g = qh1.f10928l0;
            return;
        }
        zh1 zh1Var = (zh1) te0VarMo1045a.f12360c;
        xh1 xh1Var = (xh1) zh1Var.f15540b.get((String) pn1Var.f10395d);
        if (xh1Var == null) {
            xh1Var = (xh1) zh1Var.f15541c.get((String) pn1Var.f10396e);
        }
        if (xh1Var == null) {
            xh1Var = zh1Var.f15539a;
        }
        if (xh1Var != null) {
            this.f4521f = this.f4521f.m4496d(xh1.f14415g, xh1Var);
        }
        AbstractC0772qq abstractC0772qqMo2354g = this.f4517b.mo2354g(pn1Var, this.f4521f);
        this.f4522g = abstractC0772qqMo2354g;
        abstractC0772qqMo2354g.mo3388e(ye3Var, fn1Var);
    }

    @Override // p000.sr0
    /* JADX INFO: renamed from: f */
    public final AbstractC0772qq mo3389f() {
        return this.f4522g;
    }
}
