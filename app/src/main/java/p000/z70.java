package p000;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z70 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15281a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ s31 f15282b;

    public /* synthetic */ z70(s31 s31Var, int i) {
        this.f15281a = i;
        this.f15282b = s31Var;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        int i = this.f15281a;
        fu2 fu2Var = fu2.f4218a;
        s31 s31Var = this.f15282b;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                o51 o51Var = (o51) s31Var.f11803d;
                if (o51Var != null) {
                    ((ks0) o51Var.f8859b).runOnUiThread(new RunnableC0073bk(null, null, null, str, o51Var, 0));
                }
                break;
            default:
                String str2 = (String) obj;
                str2.getClass();
                o51 o51Var2 = (o51) s31Var.f11803d;
                if (o51Var2 != null) {
                    ((ks0) o51Var2.f8859b).runOnUiThread(new RunnableC0073bk(null, null, null, str2, o51Var2, 0));
                }
                break;
        }
        return fu2Var;
    }
}
