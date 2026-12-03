package p000;

/* JADX INFO: loaded from: classes.dex */
public final class gk1 extends xj1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4554a;

    /* JADX INFO: renamed from: b */
    public final Object f4555b;

    /* JADX INFO: renamed from: c */
    public final Object f4556c;

    public /* synthetic */ gk1(int i, Object obj, Object obj2) {
        this.f4554a = i;
        this.f4555b = obj;
        this.f4556c = obj2;
    }

    @Override // p000.xj1
    /* JADX INFO: renamed from: c */
    public final void mo234c(pk1 pk1Var) {
        int i = this.f4554a;
        Object obj = this.f4556c;
        Object obj2 = this.f4555b;
        switch (i) {
            case 0:
                ((eh2) obj2).m2727a(new ek1(pk1Var, (vy1) obj, 1));
                break;
            default:
                xj1[] xj1VarArr = (xj1[]) obj2;
                int length = xj1VarArr.length;
                if (length == 1) {
                    xj1VarArr[0].m8564b(new C0737pt(pk1Var, new ja2(this, 24), 1));
                } else {
                    sk1 sk1Var = new sk1(pk1Var, length, (vg3) obj);
                    pk1Var.mo2747b(sk1Var);
                    for (int i2 = 0; i2 < length; i2++) {
                        if (!(sk1Var.get() <= 0)) {
                            xj1 xj1Var = xj1VarArr[i2];
                            if (xj1Var == null) {
                                NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                                if (sk1Var.getAndSet(0) > 0) {
                                    sk1Var.m7313a(i2);
                                    sk1Var.f12027a.onError(nullPointerException);
                                } else {
                                    AbstractC0694on.m6246n(nullPointerException);
                                }
                            } else {
                                xj1Var.m8564b(sk1Var.f12029c[i2]);
                            }
                        }
                    }
                }
                break;
        }
    }
}
