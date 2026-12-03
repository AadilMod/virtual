package p000;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e01 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3266a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ i01 f3267b;

    public /* synthetic */ e01(int i, i01 i01Var) {
        this.f3266a = i;
        this.f3267b = i01Var;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        int i = this.f3266a;
        fu2 fu2Var = fu2.f4218a;
        i01 i01Var = this.f3267b;
        String str = (String) obj;
        switch (i) {
            case 0:
                str.getClass();
                i01Var.m3932k0(new uz0(i01Var, str, 3));
                break;
            case 1:
                str.getClass();
                i01Var.m3932k0(new uz0(i01Var, str, 2));
                break;
            default:
                str.getClass();
                i01Var.m3932k0(new uz0(i01Var, str, 0));
                break;
        }
        return fu2Var;
    }
}
