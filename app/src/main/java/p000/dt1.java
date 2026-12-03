package p000;

/* JADX INFO: loaded from: classes.dex */
public final class dt1 extends lt2 {

    /* JADX INFO: renamed from: q */
    public final lt2 f3173q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f3174r;

    /* JADX INFO: renamed from: s */
    public final Object f3175s;

    public dt1(lt2 lt2Var, Object obj, int i) {
        this.f3174r = i;
        this.f3173q = lt2Var;
        this.f3175s = obj;
    }

    @Override // p000.lt2
    /* JADX INFO: renamed from: L */
    public final void mo2391L(jt1 jt1Var) {
        int i = this.f3174r;
        lt2 lt2Var = this.f3173q;
        Object obj = this.f3175s;
        switch (i) {
            case 0:
                lt2Var.m5182K(new ct1(jt1Var, (b42) obj, 0));
                break;
            case 1:
                lt2Var.m5182K(new ct1(jt1Var, (ku0) obj, 1));
                break;
            default:
                y90 y90Var = new y90(jt1Var, (ht1) obj);
                jt1Var.mo723b((df0) y90Var.f14798e);
                lt2Var.m5182K(y90Var);
                break;
        }
    }
}
