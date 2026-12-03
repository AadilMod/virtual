package p000;

/* JADX INFO: loaded from: classes.dex */
public class ze1 extends oz2 {

    /* JADX INFO: renamed from: d */
    public static final ct0 f15418d = new ct0(1);

    /* JADX INFO: renamed from: b */
    public final si2 f15419b = new si2();

    /* JADX INFO: renamed from: c */
    public boolean f15420c = false;

    @Override // p000.oz2
    /* JADX INFO: renamed from: b */
    public final void mo2387b() {
        si2 si2Var = this.f15419b;
        int i = si2Var.f11977c;
        for (int i2 = 0; i2 < i; i2++) {
            ye1 ye1Var = (ye1) si2Var.f11976b[i2];
            n73 n73Var = ye1Var.f14919l;
            n73Var.m5567a();
            n73Var.f8270c = true;
            C0351fj c0351fj = ye1Var.f14921n;
            if (c0351fj != null) {
                ye1Var.mo5121g(c0351fj);
            }
            ye1 ye1Var2 = n73Var.f8268a;
            if (ye1Var2 == null) {
                C0933v1.m7860g("No listener register");
                return;
            }
            if (ye1Var2 != ye1Var) {
                pt1.m6581o("Attempting to unregister the wrong listener");
                return;
            }
            n73Var.f8268a = null;
            if (c0351fj != null) {
                boolean z = c0351fj.f4000b;
            }
            n73Var.f8271d = true;
            n73Var.f8269b = false;
            n73Var.f8270c = false;
            n73Var.f8272e = false;
        }
        int i3 = si2Var.f11977c;
        Object[] objArr = si2Var.f11976b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        si2Var.f11977c = 0;
    }
}
