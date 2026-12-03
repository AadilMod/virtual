package p000;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c42 implements InterfaceC1112zw, ku0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1566a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ d42 f1567b;

    public /* synthetic */ c42(d42 d42Var, int i) {
        this.f1566a = i;
        this.f1567b = d42Var;
    }

    @Override // p000.InterfaceC1112zw
    public void accept(Object obj) {
        int i = this.f1566a;
        d42 d42Var = this.f1567b;
        switch (i) {
            case 0:
                d42Var.f2853c = xj1.m8563a((a42) obj);
                break;
            default:
                d42Var.f2853c = dk1.f3026a;
                break;
        }
    }

    @Override // p000.ku0
    public Object apply(Object obj) {
        a42 a42Var = (a42) obj;
        d42 d42Var = this.f1567b;
        r02 r02Var = d42Var.f2851a;
        r02Var.getClass();
        return new C0655nt(new pj0(3, r02Var, a42Var), 1).m3514a(new C0058b5(25, d42Var, a42Var));
    }
}
