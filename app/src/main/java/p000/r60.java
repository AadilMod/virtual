package p000;

/* JADX INFO: loaded from: classes.dex */
public final class r60 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11377a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f11378b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ u60 f11379c;

    public /* synthetic */ r60(u60 u60Var, int i, int i2) {
        this.f11377a = i2;
        this.f11379c = u60Var;
        this.f11378b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11377a;
        int i2 = this.f11378b;
        u60 u60Var = this.f11379c;
        switch (i) {
            case 0:
                u60Var.f12663d.mo3068e(i2);
                break;
            case 1:
                u60Var.f12663d.mo3069f(i2);
                break;
            default:
                u60Var.f12663d.mo3066c(i2);
                break;
        }
    }
}
