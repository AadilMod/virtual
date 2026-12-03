package p000;

/* JADX INFO: loaded from: classes.dex */
public final class s11 extends se1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11763a;

    /* JADX INFO: renamed from: b */
    public final se1 f11764b;

    public /* synthetic */ s11(se1 se1Var, int i) {
        this.f11763a = i;
        this.f11764b = se1Var;
    }

    @Override // p000.se1
    /* JADX INFO: renamed from: a */
    public final qe1 mo5478a(ux1 ux1Var) {
        int i = this.f11763a;
        se1 se1Var = this.f11764b;
        switch (i) {
            case 0:
                qe1 qe1VarMo5478a = se1Var.mo5478a(ux1Var);
                do0 do0Var = qe1VarMo5478a.f10883a;
                if (!(do0Var instanceof u11)) {
                    return qe1VarMo5478a;
                }
                do0 do0Var2 = ((u11) do0Var).f12603o;
                wx0.m8388l(do0Var2, "subchannel");
                return new qe1(do0Var2, qe1VarMo5478a.f10884b, qe1VarMo5478a.f10885c, qe1VarMo5478a.f10886d, qe1VarMo5478a.f10887e, qe1VarMo5478a.f10888f);
            default:
                qe1 qe1VarMo5478a2 = se1Var.mo5478a(ux1Var);
                do0 do0Var3 = qe1VarMo5478a2.f10883a;
                if (do0Var3 == null) {
                    return qe1VarMo5478a2;
                }
                C0490jc c0490jcMo2325u = do0Var3.mo2325u();
                fv1 fv1Var = (fv1) c0490jcMo2325u.f6118a.get(pv1.f10518E);
                if (do0Var3 instanceof ov1) {
                    do0Var3 = ((ov1) do0Var3).f9970o;
                }
                do0 do0Var4 = do0Var3;
                wx0.m8388l(do0Var4, "subchannel");
                qe1 qe1Var = new qe1(do0Var4, qe1VarMo5478a2.f10884b, qe1VarMo5478a2.f10885c, qe1VarMo5478a2.f10886d, qe1VarMo5478a2.f10887e, qe1VarMo5478a2.f10888f);
                return new qe1(do0Var4, new nv1(fv1Var, qe1VarMo5478a2.f10884b), qe1Var.f10885c, qe1Var.f10886d, qe1Var.f10887e, qe1Var.f10888f);
        }
    }
}
