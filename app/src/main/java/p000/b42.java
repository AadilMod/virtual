package p000;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b42 implements ku0, vy1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1139a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ d42 f1140b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1020xe f1141c;

    public /* synthetic */ b42(d42 d42Var, C1020xe c1020xe, int i) {
        this.f1139a = i;
        this.f1140b = d42Var;
        this.f1141c = c1020xe;
    }

    @Override // p000.ku0
    public Object apply(Object obj) {
        int i = this.f1139a;
        C1020xe c1020xe = this.f1141c;
        d42 d42Var = this.f1140b;
        a42 a42Var = (a42) obj;
        d42Var.getClass();
        switch (i) {
            case 0:
                c1020xe.getClass();
                return new C0507jt(3, new dt1(new dt1(new dt1(new ht1(a42Var.m64v(d42Var.m2187b())), new b42(d42Var, c1020xe, 1), 0), new ht1(d42Var.m2187b()), 2), new C0058b5(24, a42Var, c1020xe), 1), new c42(d42Var, 2));
            default:
                c1020xe.getClass();
                return a42Var.m64v(d42Var.m2187b());
        }
    }

    @Override // p000.vy1
    public boolean test(Object obj) {
        int i = this.f1139a;
        C1020xe c1020xe = this.f1141c;
        d42 d42Var = this.f1140b;
        x32 x32Var = (x32) obj;
        switch (i) {
            case 1:
                d42Var.f2852b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis() - x32Var.m8469x();
                c1020xe.getClass();
                return !(jCurrentTimeMillis > 86400000);
            default:
                d42Var.f2852b.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - x32Var.m8469x();
                c1020xe.getClass();
                return jCurrentTimeMillis2 > 86400000 || x32Var.m8470y() < 1;
        }
    }
}
