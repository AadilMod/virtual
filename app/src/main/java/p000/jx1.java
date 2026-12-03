package p000;

/* JADX INFO: loaded from: classes.dex */
public final class jx1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6448a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ px1 f6449b;

    public /* synthetic */ jx1(px1 px1Var, int i) {
        this.f6448a = i;
        this.f6449b = px1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6448a;
        px1 px1Var = this.f6449b;
        switch (i) {
            case 0:
                px1Var.f10566H = null;
                px1Var.f10571y.f5902a = 0;
                px1Var.mo1015r();
                break;
            default:
                px1Var.f10560B = null;
                if (px1Var.f10571y.m4320g()) {
                    px1Var.mo1015r();
                }
                break;
        }
    }
}
