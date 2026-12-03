package p000;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ez0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3723a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ s31 f3724b;

    public /* synthetic */ ez0(s31 s31Var, int i) {
        this.f3723a = i;
        this.f3724b = s31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3723a;
        s31 s31Var = this.f3724b;
        switch (i) {
            case 0:
                s31Var.m7193U("Checking Google", "Registering Google services...", "cloud");
                break;
            default:
                o51 o51Var = (o51) s31Var.f11803d;
                if (o51Var != null) {
                    o51Var.m5800w();
                }
                s31Var.f11803d = null;
                break;
        }
    }
}
