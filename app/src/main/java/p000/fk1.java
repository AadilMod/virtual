package p000;

/* JADX INFO: loaded from: classes.dex */
public final class fk1 extends AbstractC0745q0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f4014b;

    /* JADX INFO: renamed from: c */
    public final Object f4015c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk1(xj1 xj1Var, Object obj, int i) {
        super(xj1Var);
        this.f4014b = i;
        this.f4015c = obj;
    }

    @Override // p000.xj1
    /* JADX INFO: renamed from: c */
    public final void mo234c(pk1 pk1Var) {
        int i = this.f4014b;
        Object obj = this.f4015c;
        xj1 xj1Var = this.f10614a;
        switch (i) {
            case 0:
                xj1Var.m8564b(new ek1(pk1Var, (vy1) obj, 0));
                break;
            case 1:
                xj1Var.m8564b(new ok1(pk1Var, (bd2) obj));
                break;
            default:
                xj1Var.m8564b(new C0435ht(4, pk1Var, (xj1) obj));
                break;
        }
    }
}
