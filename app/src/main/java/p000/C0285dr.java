package p000;

/* JADX INFO: renamed from: dr */
/* JADX INFO: loaded from: classes.dex */
public final class C0285dr extends AbstractC0538kn {

    /* JADX INFO: renamed from: a */
    public final AbstractC0538kn f3155a;

    /* JADX INFO: renamed from: b */
    public final nn1 f3156b;

    public C0285dr(AbstractC0538kn abstractC0538kn, nn1 nn1Var) {
        this.f3155a = abstractC0538kn;
        wx0.m8388l(nn1Var, "interceptor");
        this.f3156b = nn1Var;
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: f */
    public final String mo2353f() {
        return this.f3155a.mo2353f();
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: g */
    public final AbstractC0772qq mo2354g(pn1 pn1Var, C0499jl c0499jl) {
        nn1 nn1Var = this.f3156b;
        nn1Var.getClass();
        return new mn1(nn1Var, this.f3155a.mo2354g(pn1Var, c0499jl));
    }
}
