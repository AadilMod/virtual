package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class tj3 extends bi3 {

    /* JADX INFO: renamed from: i */
    public final vj3 f12420i;

    /* JADX INFO: renamed from: j */
    public final sa3 f12421j;

    /* JADX INFO: renamed from: k */
    public final Integer f12422k;

    public tj3(vj3 vj3Var, sa3 sa3Var, Integer num) {
        this.f12420i = vj3Var;
        this.f12421j = sa3Var;
        this.f12422k = num;
    }

    /* JADX INFO: renamed from: P */
    public static tj3 m7547P(vj3 vj3Var, Integer num) throws GeneralSecurityException {
        sa3 sa3VarM6555b;
        ii3 ii3Var = vj3Var.f13398a;
        if (ii3Var == ii3.f5594r) {
            if (num != null) {
                xv2.m8669l("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            sa3VarM6555b = po3.f10427a;
        } else {
            if (ii3Var != ii3.f5593q) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(ii3Var)));
            }
            if (num == null) {
                xv2.m8669l("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            sa3VarM6555b = po3.m6555b(num.intValue());
        }
        return new tj3(vj3Var, sa3VarM6555b, num);
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: I */
    public final /* synthetic */ hg3 mo1801I() {
        return this.f12420i;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: K */
    public final Integer mo1802K() {
        return this.f12422k;
    }

    @Override // p000.bi3
    /* JADX INFO: renamed from: O */
    public final sa3 mo1065O() {
        return this.f12421j;
    }
}
