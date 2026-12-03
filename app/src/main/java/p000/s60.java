package p000;

/* JADX INFO: loaded from: classes.dex */
public final class s60 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11841a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ u60 f11842b;

    public /* synthetic */ s60(u60 u60Var, int i) {
        this.f11841a = i;
        this.f11842b = u60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11841a;
        u60 u60Var = this.f11842b;
        switch (i) {
            case 0:
                u60Var.f12663d.mo3073l();
                break;
            case 1:
                u60Var.m7643o();
                break;
            case 2:
                u60Var.f12663d.flush();
                break;
            default:
                u60Var.f12663d.mo3074m();
                break;
        }
    }
}
