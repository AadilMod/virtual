package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ik1 extends AbstractC0745q0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5633b;

    /* JADX INFO: renamed from: c */
    public final ku0 f5634c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ik1(xj1 xj1Var, ku0 ku0Var, int i) {
        super(xj1Var);
        this.f5633b = i;
        this.f5634c = ku0Var;
    }

    @Override // p000.xj1
    /* JADX INFO: renamed from: c */
    public final void mo234c(pk1 pk1Var) {
        int i = this.f5633b;
        ku0 ku0Var = this.f5634c;
        xj1 xj1Var = this.f10614a;
        switch (i) {
            case 0:
                xj1Var.m8564b(new yj1(pk1Var, ku0Var));
                break;
            case 1:
                xj1Var.m8564b(new C0737pt(pk1Var, ku0Var, 1));
                break;
            default:
                xj1Var.m8564b(new C0812rt(pk1Var, ku0Var));
                break;
        }
    }
}
