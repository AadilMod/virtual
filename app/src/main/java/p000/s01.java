package p000;

/* JADX INFO: loaded from: classes.dex */
public final class s01 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11758a;

    public /* synthetic */ s01() {
        this.f11758a = 1;
    }

    @Override // p000.e12
    public final Object get() {
        switch (this.f11758a) {
            case 0:
                return "firebaseinappmessaging.googleapis.com";
            case 1:
                return new di1(5);
            case 2:
                bd2 bd2Var = kd2.f6741a;
                zx0.m9290f(bd2Var);
                return bd2Var;
            case 3:
                bd2 bd2Var2 = kd2.f6742b;
                zx0.m9290f(bd2Var2);
                return bd2Var2;
            case 4:
                k11 k11Var = AbstractC0788r5.f11366a;
                if (k11Var != null) {
                    return k11Var;
                }
                C0933v1.m7865l("scheduler == null");
                return null;
            default:
                return new no2();
        }
    }

    public /* synthetic */ s01(Object obj, int i) {
        this.f11758a = i;
    }
}
