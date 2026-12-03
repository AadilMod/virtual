package p000;

/* JADX INFO: loaded from: classes.dex */
public final class o71 extends oe3 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f8882b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ h71 f8883c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o71(h71 h71Var, int i) {
        super(4);
        this.f8882b = i;
        this.f8883c = h71Var;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: j */
    public final void mo5813j() {
        int i = this.f8882b;
        h71 h71Var = this.f8883c;
        switch (i) {
            case 0:
                w71 w71Var = (w71) h71Var;
                ((ph1) w71Var.f13737d.f12360c).f10332x.f10954Z.m5866r(w71Var, true);
                break;
            case 1:
                ((qh1) h71Var).m6769p();
                break;
            default:
                ((wt1) h71Var).f14071j.m6492m(true);
                break;
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: k */
    public final void mo5814k() {
        int i = this.f8882b;
        h71 h71Var = this.f8883c;
        switch (i) {
            case 0:
                w71 w71Var = (w71) h71Var;
                ((ph1) w71Var.f13737d.f12360c).f10332x.f10954Z.m5866r(w71Var, false);
                break;
            case 1:
                qh1 qh1Var = (qh1) h71Var;
                if (!qh1Var.f10935G.get()) {
                    qh1Var.m6771s();
                    break;
                }
                break;
            default:
                ((wt1) h71Var).f14071j.m6492m(false);
                break;
        }
    }
}
