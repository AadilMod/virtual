package p000;

/* JADX INFO: renamed from: zy */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1114zy implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15780a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0257cz f15781b;

    public /* synthetic */ RunnableC1114zy(C0257cz c0257cz, int i) {
        this.f15780a = i;
        this.f15781b = c0257cz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f15780a;
        C0257cz c0257cz = this.f15781b;
        switch (i) {
            case 0:
                c0257cz.m2103X();
                break;
            case 1:
                ns0 ns0Var = c0257cz.f2784e0;
                if (ns0Var != null) {
                    C0257cz.m2098b0(ns0Var, null);
                }
                c0257cz.m2103X();
                break;
            default:
                ns0 ns0Var2 = c0257cz.f2784e0;
                if (ns0Var2 != null) {
                    C0257cz.m2098b0(ns0Var2, null);
                }
                c0257cz.m2103X();
                break;
        }
    }
}
