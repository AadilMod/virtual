package p000;

/* JADX INFO: loaded from: classes.dex */
public final class o60 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8869a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ my0 f8870b;

    public /* synthetic */ o60(my0 my0Var, int i) {
        this.f8869a = i;
        this.f8870b = my0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8869a;
        my0 my0Var = this.f8870b;
        switch (i) {
            case 0:
                my0Var.m5491L(true);
                break;
            case 1:
                my0Var.m5491L(false);
                break;
            default:
                qh1 qh1Var = (qh1) my0Var.f8105b;
                wx0.m8393q("Channel must have been shut down", qh1Var.f10935G.get());
                qh1Var.f10937I = true;
                qh1Var.m6772t(false);
                qh1.m6764l(qh1Var);
                qh1.m6765m(qh1Var);
                break;
        }
    }
}
