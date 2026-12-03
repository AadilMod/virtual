package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ya0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14807a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f14808b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14809c;

    public /* synthetic */ ya0(int i, Object obj, boolean z) {
        this.f14807a = i;
        this.f14809c = obj;
        this.f14808b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f14807a;
        boolean z = this.f14808b;
        Object obj = this.f14809c;
        switch (i) {
            case 0:
                za0 za0Var = (za0) ((RunnableC0592m3) obj).f7602c;
                if (z) {
                    za0Var.f15348t = true;
                    if (za0Var.f15344p > 0) {
                        hk2 hk2Var = za0Var.f15347s;
                        hk2Var.f5018a = false;
                        hk2Var.m3733b();
                    }
                }
                za0Var.f15351w = false;
                break;
            default:
                iw2.m4254c();
                y90 y90Var = (y90) ((C0300e5) obj).f3335b;
                boolean z2 = y90Var.f14795b;
                y90Var.f14795b = z;
                if (z2 != z) {
                    ((oh2) y90Var.f14796c).mo5875a(z);
                }
                break;
        }
    }
}
