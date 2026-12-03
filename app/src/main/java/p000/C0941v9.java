package p000;

/* JADX INFO: renamed from: v9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0941v9 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13206a;

    /* JADX INFO: renamed from: b */
    public final C0097c8 f13207b;

    public /* synthetic */ C0941v9(C0097c8 c0097c8, int i) {
        this.f13206a = i;
        this.f13207b = c0097c8;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f13206a;
        C0097c8 c0097c8 = this.f13207b;
        switch (i) {
            case 0:
                j12 j12Var = (j12) c0097c8.f1599b;
                zx0.m9290f(j12Var);
                return j12Var;
            default:
                km2 km2Var = (km2) c0097c8.f1600c;
                zx0.m9290f(km2Var);
                return km2Var;
        }
    }
}
