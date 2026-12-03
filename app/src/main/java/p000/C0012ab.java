package p000;

/* JADX INFO: renamed from: ab */
/* JADX INFO: loaded from: classes.dex */
public final class C0012ab extends AbstractC0100cb {
    @Override // p000.AbstractC0100cb
    /* JADX INFO: renamed from: d */
    public final gx2 mo139d(gx2 gx2Var) {
        C0270db c0270dbM2628A = rx2.m7139y(gx2Var) ? (C0270db) gx2Var.m3547G().m4891s() : C0306eb.m2628A();
        for (gx2 gx2Var2 : this.f1637a) {
            int i = 0;
            while (i < ((C0306eb) c0270dbM2628A.f4710b).m2635z()) {
                if (((C0306eb) c0270dbM2628A.f4710b).m2634y(i).equals(gx2Var2)) {
                    c0270dbM2628A.m3527d();
                    C0306eb.m2631v((C0306eb) c0270dbM2628A.f4710b, i);
                } else {
                    i++;
                }
            }
        }
        fx2 fx2VarM3539b0 = gx2.m3539b0();
        fx2VarM3539b0.m3190h(c0270dbM2628A);
        return (gx2) fx2VarM3539b0.m3525b();
    }
}
