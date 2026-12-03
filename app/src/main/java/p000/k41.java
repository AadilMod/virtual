package p000;

/* JADX INFO: loaded from: classes.dex */
public final class k41 {

    /* JADX INFO: renamed from: c */
    public static final C0990wl f6566c = C0990wl.m8284v();

    /* JADX INFO: renamed from: a */
    public final r02 f6567a;

    /* JADX INFO: renamed from: b */
    public xj1 f6568b = dk1.f3026a;

    public k41(r02 r02Var) {
        this.f6567a = r02Var;
    }

    /* JADX INFO: renamed from: a */
    public final qk1 m4643a() {
        xj1 xj1Var = this.f6568b;
        bw1 bw1VarM8287y = C0990wl.m8287y();
        r02 r02Var = this.f6567a;
        r02Var.getClass();
        jk1 jk1Var = new jk1(new pj0(2, r02Var, bw1VarM8287y));
        final int i = 0;
        InterfaceC1112zw interfaceC1112zw = new InterfaceC1112zw(this) { // from class: i41

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ k41 f5376b;

            {
                this.f5376b = this;
            }

            @Override // p000.InterfaceC1112zw
            public final void accept(Object obj) {
                int i2 = i;
                k41 k41Var = this.f5376b;
                switch (i2) {
                    case 0:
                        k41Var.f6568b = xj1.m8563a((C0990wl) obj);
                        break;
                    default:
                        k41Var.f6568b = dk1.f3026a;
                        break;
                }
            }
        };
        w11 w11Var = xx0.f14612n;
        fk1 fk1Var = new fk1(xj1Var, new qk1(jk1Var, interfaceC1112zw, w11Var), 2);
        final int i2 = 1;
        return new qk1(fk1Var, w11Var, new InterfaceC1112zw(this) { // from class: i41

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ k41 f5376b;

            {
                this.f5376b = this;
            }

            @Override // p000.InterfaceC1112zw
            public final void accept(Object obj) {
                int i3 = i2;
                k41 k41Var = this.f5376b;
                switch (i3) {
                    case 0:
                        k41Var.f6568b = xj1.m8563a((C0990wl) obj);
                        break;
                    default:
                        k41Var.f6568b = dk1.f3026a;
                        break;
                }
            }
        });
    }
}
