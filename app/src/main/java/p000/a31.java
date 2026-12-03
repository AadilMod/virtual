package p000;

/* JADX INFO: loaded from: classes.dex */
public final class a31 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ la1 f49b;

    public a31(la1 la1Var, long j) {
        this.f49b = la1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f48a;
        la1 la1Var = this.f49b;
        switch (i) {
            case 0:
                la1Var.getClass();
                break;
            default:
                ((wt1) la1Var.f7158a.f6097b).m8342r(ak2.f309n.m242h("Keepalive failed. The connection is likely gone"));
                break;
        }
    }

    public a31(la1 la1Var, ak2 ak2Var) {
        this.f49b = la1Var;
    }
}
