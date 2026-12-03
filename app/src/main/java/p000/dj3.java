package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class dj3 extends bi3 {

    /* JADX INFO: renamed from: i */
    public final hj3 f3019i;

    /* JADX INFO: renamed from: j */
    public final z42 f3020j;

    /* JADX INFO: renamed from: k */
    public final sa3 f3021k;

    /* JADX INFO: renamed from: l */
    public final Integer f3022l;

    public dj3(hj3 hj3Var, z42 z42Var, sa3 sa3Var, Integer num) {
        this.f3019i = hj3Var;
        this.f3020j = z42Var;
        this.f3021k = sa3Var;
        this.f3022l = num;
    }

    /* JADX INFO: renamed from: P */
    public static dj3 m2271P(ji3 ji3Var, z42 z42Var, Integer num) throws GeneralSecurityException {
        sa3 sa3VarM6555b;
        String str = ji3Var.f6216b;
        sa3 sa3Var = (sa3) z42Var.f15249a;
        ji3 ji3Var2 = ji3.f6205h;
        if (ji3Var != ji3Var2 && num == null) {
            throw new GeneralSecurityException(hl0.m3742g("For given Variant ", str, " the value of idRequirement must be non-null"));
        }
        if (ji3Var == ji3Var2 && num != null) {
            xv2.m8669l("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (sa3Var.f11886a.length != 32) {
            throw new GeneralSecurityException(hl0.m3740e(sa3Var.f11886a.length, "ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        }
        hj3 hj3Var = new hj3(ji3Var);
        if (ji3Var == ji3Var2) {
            sa3VarM6555b = po3.f10427a;
        } else if (ji3Var == ji3.f6204g) {
            sa3VarM6555b = po3.m6554a(num.intValue());
        } else {
            if (ji3Var != ji3.f6203f) {
                C0933v1.m7860g("Unknown Variant: ".concat(str));
                return null;
            }
            sa3VarM6555b = po3.m6555b(num.intValue());
        }
        return new dj3(hj3Var, z42Var, sa3VarM6555b, num);
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: I */
    public final /* synthetic */ hg3 mo1801I() {
        return this.f3019i;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: K */
    public final Integer mo1802K() {
        return this.f3022l;
    }

    @Override // p000.bi3
    /* JADX INFO: renamed from: O */
    public final sa3 mo1065O() {
        return this.f3021k;
    }
}
