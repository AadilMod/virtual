package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class ik3 extends bi3 {

    /* JADX INFO: renamed from: i */
    public final lk3 f5639i;

    /* JADX INFO: renamed from: j */
    public final z42 f5640j;

    /* JADX INFO: renamed from: k */
    public final sa3 f5641k;

    /* JADX INFO: renamed from: l */
    public final Integer f5642l;

    public ik3(lk3 lk3Var, z42 z42Var, sa3 sa3Var, Integer num) {
        this.f5639i = lk3Var;
        this.f5640j = z42Var;
        this.f5641k = sa3Var;
        this.f5642l = num;
    }

    /* JADX INFO: renamed from: P */
    public static ik3 m4142P(lk3 lk3Var, z42 z42Var, Integer num) throws GeneralSecurityException {
        sa3 sa3VarM6555b;
        sa3 sa3Var = (sa3) z42Var.f15249a;
        ji3 ji3Var = lk3Var.f7326a;
        ji3 ji3Var2 = ji3.f6207j;
        if (ji3Var != ji3Var2 && num == null) {
            throw new GeneralSecurityException(hl0.m3742g("For given Variant ", ji3Var.f6216b, " the value of idRequirement must be non-null"));
        }
        if (ji3Var == ji3Var2 && num != null) {
            xv2.m8669l("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (sa3Var.f11886a.length != 32) {
            throw new GeneralSecurityException(hl0.m3740e(sa3Var.f11886a.length, "XAesGcmKey key must be constructed with key of length 32 bytes, not "));
        }
        if (ji3Var == ji3Var2) {
            sa3VarM6555b = po3.f10427a;
        } else {
            if (ji3Var != ji3.f6206i) {
                C0933v1.m7860g("Unknown Variant: ".concat(ji3Var.f6216b));
                return null;
            }
            sa3VarM6555b = po3.m6555b(num.intValue());
        }
        return new ik3(lk3Var, z42Var, sa3VarM6555b, num);
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: I */
    public final /* synthetic */ hg3 mo1801I() {
        return this.f5639i;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: K */
    public final Integer mo1802K() {
        return this.f5642l;
    }

    @Override // p000.bi3
    /* JADX INFO: renamed from: O */
    public final sa3 mo1065O() {
        return this.f5641k;
    }
}
