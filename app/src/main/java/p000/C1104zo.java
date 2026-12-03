package p000;

/* JADX INFO: renamed from: zo */
/* JADX INFO: loaded from: classes.dex */
public final class C1104zo extends xk1 {

    /* JADX INFO: renamed from: i */
    public boolean f15670i = false;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC0041ap f15671j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0247cp f15672k;

    public C1104zo(C0247cp c0247cp, AbstractC0041ap abstractC0041ap) {
        this.f15672k = c0247cp;
        this.f15671j = abstractC0041ap;
    }

    @Override // p000.xk1
    /* JADX INFO: renamed from: I */
    public final void mo590I(Object obj, Object obj2) {
        C1067yo c1067yo = (C1067yo) obj;
        rr1 rr1Var = (rr1) obj2;
        boolean z = this.f15670i;
        AbstractC0041ap abstractC0041ap = this.f15671j;
        if (!z) {
            C1067yo c1067yo2 = C1067yo.f15062d;
            if (c1067yo.compareTo(c1067yo2) > 0) {
                this.f15670i = true;
                abstractC0041ap.mo591S(c1067yo2, this.f15672k.mo1769f());
            }
        }
        abstractC0041ap.mo591S(c1067yo, rr1Var);
    }
}
