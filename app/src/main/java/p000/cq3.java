package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class cq3 extends ye3 {

    /* JADX INFO: renamed from: i */
    public final dq3 f2542i;

    /* JADX INFO: renamed from: j */
    public final z42 f2543j;

    public cq3(dq3 dq3Var, z42 z42Var) {
        this.f2542i = dq3Var;
        this.f2543j = z42Var;
    }

    /* JADX INFO: renamed from: O */
    public static cq3 m1800O(dq3 dq3Var, z42 z42Var) throws GeneralSecurityException {
        if (dq3Var.f3154a == ((sa3) z42Var.f15249a).f11886a.length) {
            return new cq3(dq3Var, z42Var);
        }
        xv2.m8669l("Key size mismatch");
        return null;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: I */
    public final /* synthetic */ hg3 mo1801I() {
        return this.f2542i;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: K */
    public final Integer mo1802K() {
        return null;
    }
}
