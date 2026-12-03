package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: fa */
/* JADX INFO: loaded from: classes.dex */
public final class C0342fa extends lk0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f3849d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0342fa(nk0 nk0Var, kk0 kk0Var, gx2 gx2Var, int i) {
        super(nk0Var, kk0Var, gx2Var);
        this.f3849d = i;
    }

    @Override // p000.lk0, p000.zl0
    /* JADX INFO: renamed from: d */
    public final boolean mo3011d(kp1 kp1Var) {
        gx2 gx2VarM9255e;
        int i = this.f3849d;
        nk0 nk0Var = this.f7318c;
        gx2 gx2Var = this.f7317b;
        switch (i) {
            case 0:
                gx2 gx2VarM9255e2 = kp1Var.f6894e.m9255e(nk0Var);
                if (rx2.m7139y(gx2VarM9255e2)) {
                    Iterator it = gx2VarM9255e2.m3547G().mo2206a().iterator();
                    while (it.hasNext()) {
                        if (rx2.m7121g(gx2Var.m3547G(), (gx2) it.next())) {
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                gx2 gx2VarM9255e3 = kp1Var.f6894e.m9255e(nk0Var);
                return rx2.m7139y(gx2VarM9255e3) && rx2.m7121g(gx2VarM9255e3.m3547G(), gx2Var);
            default:
                return (rx2.m7121g(gx2Var.m3547G(), rx2.f11717c) || (gx2VarM9255e = kp1Var.f6894e.m9255e(nk0Var)) == null || gx2VarM9255e.m3564Y() || rx2.m7121g(gx2Var.m3547G(), gx2VarM9255e)) ? false : true;
        }
    }
}
