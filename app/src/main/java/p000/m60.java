package p000;

/* JADX INFO: loaded from: classes.dex */
public final class m60 extends AbstractRunnableC1091zb {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f7637c = 1;

    /* JADX INFO: renamed from: d */
    public final ye3 f7638d;

    /* JADX INFO: renamed from: e */
    public final ak2 f7639e;

    public m60(mh1 mh1Var, ye3 ye3Var, ak2 ak2Var) {
        super(mh1Var.f7796d, 1);
        this.f7638d = ye3Var;
        this.f7639e = ak2Var;
    }

    @Override // p000.AbstractRunnableC1091zb
    /* JADX INFO: renamed from: b */
    public final void mo5254b() {
        int i = this.f7637c;
        ak2 ak2Var = this.f7639e;
        ye3 ye3Var = this.f7638d;
        switch (i) {
            case 0:
                ye3Var.mo5548r(ak2Var, new fn1());
                break;
            default:
                ye3Var.mo5548r(ak2Var, new fn1());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m60(gh1 gh1Var, ye3 ye3Var, ak2 ak2Var) {
        super(gh1Var.f4520e, 1);
        this.f7638d = ye3Var;
        this.f7639e = ak2Var;
    }
}
