package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ss1 extends ts1 {
    @Override // p000.gs2
    /* JADX INFO: renamed from: b */
    public final gx2 mo1033b(gx2 gx2Var, fr2 fr2Var) {
        boolean zM7111H = rx2.m7111H(gx2Var);
        gx2 gx2Var2 = this.f12517a;
        if (zM7111H) {
            if (rx2.m7110G(gx2Var) || rx2.m7140z(gx2Var)) {
                return gx2Var;
            }
            if (!rx2.m7110G(gx2Var2) && !rx2.m7140z(gx2Var2) && rx2.m7117c(gx2Var2, gx2Var) >= 0) {
                return gx2Var;
            }
        }
        return gx2Var2;
    }
}
