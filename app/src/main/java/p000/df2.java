package p000;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class df2 extends AbstractC0041ap {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ xx0 f2984i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ HashMap f2985j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ s82 f2986k;

    public df2(xx0 xx0Var, HashMap map, s82 s82Var) {
        this.f2984i = xx0Var;
        this.f2985j = map;
        this.f2986k = s82Var;
    }

    @Override // p000.AbstractC0041ap
    /* JADX INFO: renamed from: S */
    public final void mo591S(C1067yo c1067yo, rr1 rr1Var) {
        rr1 rr1VarM2469v = dy0.m2469v(rr1Var, this.f2984i.mo5200f(c1067yo), this.f2985j);
        if (rr1VarM2469v != rr1Var) {
            iw1 iw1Var = new iw1(c1067yo.f15063a);
            s82 s82Var = this.f2986k;
            s82Var.f11874a = ((rr1) s82Var.f11874a).mo1778o(iw1Var, rr1VarM2469v);
        }
    }
}
