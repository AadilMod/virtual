package p000;

/* JADX INFO: renamed from: hm */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0428hm implements lu0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5062a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5063b;

    public /* synthetic */ C0428hm(sp1 sp1Var, rp1 rp1Var) {
        this.f5062a = 1;
        this.f5063b = sp1Var;
    }

    @Override // p000.lu0
    /* JADX INFO: renamed from: a */
    public final Object mo2179a(Object obj, Object obj2, Object obj3) {
        int i = this.f5062a;
        fu2 fu2Var = fu2.f4218a;
        Object obj4 = this.f5063b;
        switch (i) {
            case 0:
                ((C0782r) obj4).invoke((Throwable) obj);
                break;
            case 1:
                sp1 sp1Var = (sp1) obj4;
                sp1.f12087i.set(sp1Var, null);
                sp1Var.m7343g(null);
                break;
            default:
                ((le2) obj4).m5033b();
                break;
        }
        return fu2Var;
    }

    public /* synthetic */ C0428hm(Object obj, int i) {
        this.f5062a = i;
        this.f5063b = obj;
    }
}
