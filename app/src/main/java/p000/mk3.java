package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class mk3 extends bi3 {

    /* JADX INFO: renamed from: i */
    public final pk3 f7891i;

    /* JADX INFO: renamed from: j */
    public final z42 f7892j;

    /* JADX INFO: renamed from: k */
    public final sa3 f7893k;

    /* JADX INFO: renamed from: l */
    public final Integer f7894l;

    public mk3(pk3 pk3Var, z42 z42Var, sa3 sa3Var, Integer num) {
        this.f7891i = pk3Var;
        this.f7892j = z42Var;
        this.f7893k = sa3Var;
        this.f7894l = num;
    }

    /* JADX INFO: renamed from: P */
    public static mk3 m5380P(gf3 gf3Var, z42 z42Var, Integer num) throws GeneralSecurityException {
        sa3 sa3VarM6555b;
        String str = gf3Var.f4485b;
        sa3 sa3Var = (sa3) z42Var.f15249a;
        gf3 gf3Var2 = gf3.f4483s;
        if (gf3Var != gf3Var2 && num == null) {
            throw new GeneralSecurityException(hl0.m3742g("For given Variant ", str, " the value of idRequirement must be non-null"));
        }
        if (gf3Var == gf3Var2 && num != null) {
            xv2.m8669l("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (sa3Var.f11886a.length != 32) {
            throw new GeneralSecurityException(hl0.m3740e(sa3Var.f11886a.length, "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        }
        pk3 pk3Var = new pk3(gf3Var);
        if (gf3Var == gf3Var2) {
            sa3VarM6555b = po3.f10427a;
        } else if (gf3Var == gf3.f4482r) {
            sa3VarM6555b = po3.m6554a(num.intValue());
        } else {
            if (gf3Var != gf3.f4481q) {
                C0933v1.m7860g("Unknown Variant: ".concat(str));
                return null;
            }
            sa3VarM6555b = po3.m6555b(num.intValue());
        }
        return new mk3(pk3Var, z42Var, sa3VarM6555b, num);
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: I */
    public final /* synthetic */ hg3 mo1801I() {
        return this.f7891i;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: K */
    public final Integer mo1802K() {
        return this.f7894l;
    }

    @Override // p000.bi3
    /* JADX INFO: renamed from: O */
    public final sa3 mo1065O() {
        return this.f7893k;
    }
}
