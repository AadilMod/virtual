package p000;

/* JADX INFO: loaded from: classes.dex */
public final class w92 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13781a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ev1 f13782b;

    public /* synthetic */ w92(ev1 ev1Var, int i) {
        this.f13781a = i;
        this.f13782b = ev1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13781a;
        ev1 ev1Var = this.f13782b;
        switch (i) {
            case 0:
                fh1 fh1Var = (fh1) ev1Var.f3683c;
                fh1Var.f3985z = true;
                InterfaceC0542kr interfaceC0542kr = fh1Var.f3980u;
                s31 s31Var = fh1Var.f3978s;
                interfaceC0542kr.mo2837j((ak2) s31Var.f11801b, (EnumC0505jr) s31Var.f11802c, (fn1) s31Var.f11803d);
                break;
            default:
                fh1 fh1Var2 = (fh1) ev1Var.f3683c;
                if (!fh1Var2.f3985z) {
                    fh1Var2.f3980u.mo2832d();
                }
                break;
        }
    }
}
