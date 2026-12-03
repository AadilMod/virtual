package p000;

/* JADX INFO: renamed from: q6 */
/* JADX INFO: loaded from: classes.dex */
public final class C0751q6 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10720a;

    /* JADX INFO: renamed from: b */
    public final o51 f10721b;

    public /* synthetic */ C0751q6(o51 o51Var, int i) {
        this.f10720a = i;
        this.f10721b = o51Var;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f10720a;
        o51 o51Var = this.f10721b;
        switch (i) {
            case 0:
                return (hm0) o51Var.f8859b;
            case 1:
                mn0 mn0Var = (mn0) o51Var.f8860c;
                zx0.m9290f(mn0Var);
                return mn0Var;
            default:
                return new z42((hm0) o51Var.f8859b);
        }
    }
}
