package p000;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h22 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4790a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ kx2 f4791b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ y30 f4792c;

    public /* synthetic */ h22(y30 y30Var, kx2 kx2Var, int i) {
        this.f4790a = i;
        this.f4792c = y30Var;
        this.f4791b = kx2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List listM2337j;
        int i = this.f4790a;
        kx2 kx2Var = this.f4791b;
        y30 y30Var = this.f4792c;
        switch (i) {
            case 0:
                l72 l72Var = y30Var.f14708a;
                l72Var.getClass();
                C1067yo c1067yo = AbstractC0364fw.f4235a;
                t22 t22Var = kx2Var.f6994f;
                if (c1067yo.equals(t22Var.f12212a.m4226v())) {
                    do2 do2Var = l72Var.f7109m;
                    do2Var.getClass();
                    listM2337j = do2Var.m2337j(t22Var, kx2Var, null, false);
                } else {
                    do2 do2Var2 = l72Var.f7110n;
                    do2Var2.getClass();
                    listM2337j = do2Var2.m2337j(t22Var, kx2Var, null, false);
                }
                l72Var.m4993i(listM2337j);
                break;
            default:
                l72 l72Var2 = y30Var.f14708a;
                l72Var2.getClass();
                C1067yo c1067yoM4226v = kx2Var.f6994f.f12212a.m4226v();
                l72Var2.m4993i((c1067yoM4226v == null || !c1067yoM4226v.equals(AbstractC0364fw.f4235a)) ? l72Var2.f7110n.m2332c(kx2Var, false) : l72Var2.f7109m.m2332c(kx2Var, false));
                break;
        }
    }
}
