package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class xn2 extends xk1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ rr1 f14518i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ sy2 f14519j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ge0 f14520k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ArrayList f14521l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ do2 f14522m;

    public xn2(do2 do2Var, rr1 rr1Var, sy2 sy2Var, ge0 ge0Var, ArrayList arrayList) {
        this.f14522m = do2Var;
        this.f14518i = rr1Var;
        this.f14519j = sy2Var;
        this.f14520k = ge0Var;
        this.f14521l = arrayList;
    }

    @Override // p000.xk1
    /* JADX INFO: renamed from: I */
    public final void mo590I(Object obj, Object obj2) {
        C1067yo c1067yo = (C1067yo) obj;
        f41 f41Var = (f41) obj2;
        rr1 rr1Var = this.f14518i;
        rr1 rr1VarMo1768e = rr1Var != null ? rr1Var.mo1768e(c1067yo) : null;
        sy2 sy2Var = this.f14519j;
        sy2 sy2Var2 = new sy2(6, ((iw1) sy2Var.f12164b).m4221d(c1067yo), (o51) sy2Var.f12165c);
        ge0 ge0VarMo1026p = this.f14520k.mo1026p(c1067yo);
        if (ge0VarMo1026p != null) {
            this.f14521l.addAll(this.f14522m.m2333d(ge0VarMo1026p, f41Var, rr1VarMo1768e, sy2Var2));
        }
    }
}
