package p000;

/* JADX INFO: loaded from: classes.dex */
public final class yn0 extends ye3 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ d10 f15048i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC0772qq[] f15049j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ao0 f15050k;

    public yn0(ao0 ao0Var, d10 d10Var, AbstractC0772qq[] abstractC0772qqArr) {
        this.f15050k = ao0Var;
        this.f15048i = d10Var;
        this.f15049j = abstractC0772qqArr;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: r */
    public final void mo5548r(ak2 ak2Var, fn1 fn1Var) {
        try {
            d10 d10Var = this.f15048i;
            ((C0444i1) d10Var.f2810c).m3941h(new RunnableC0553l1(1, d10Var, ak2Var));
        } catch (Throwable th) {
            this.f15050k.f888a.m8223d(th);
        }
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: u */
    public final void mo5549u(fn1 fn1Var) {
        try {
            d10 d10Var = this.f15048i;
            ((C0444i1) d10Var.f2810c).m3941h(new RunnableC0553l1(0, d10Var, fn1Var));
        } catch (Throwable th) {
            this.f15050k.f888a.m8223d(th);
        }
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: v */
    public final void mo5550v(Object obj) {
        try {
            d10 d10Var = this.f15048i;
            int i = d10Var.f2809b + 1;
            ((C0444i1) d10Var.f2810c).m3941h(new RunnableC0516k1(d10Var, i, 0, obj));
            d10Var.f2809b = i;
            this.f15049j[0].mo4980c(1);
        } catch (Throwable th) {
            this.f15050k.f888a.m8223d(th);
        }
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: w */
    public final void mo5551w() {
    }
}
