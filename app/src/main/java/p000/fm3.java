package p000;

import java.security.GeneralSecurityException;
import java.security.spec.EllipticCurve;

/* JADX INFO: loaded from: classes.dex */
public final class fm3 extends rm3 {

    /* JADX INFO: renamed from: i */
    public final dm3 f4057i;

    /* JADX INFO: renamed from: j */
    public final sa3 f4058j;

    /* JADX INFO: renamed from: k */
    public final sa3 f4059k;

    /* JADX INFO: renamed from: l */
    public final Integer f4060l;

    public fm3(dm3 dm3Var, sa3 sa3Var, sa3 sa3Var2, Integer num) {
        this.f4057i = dm3Var;
        this.f4058j = sa3Var;
        this.f4059k = sa3Var2;
        this.f4060l = num;
    }

    /* JADX INFO: renamed from: P */
    public static fm3 m3104P(dm3 dm3Var, sa3 sa3Var, Integer num) throws GeneralSecurityException {
        EllipticCurve curve;
        sa3 sa3VarM6555b;
        ji3 ji3Var = dm3Var.f3048d;
        ji3 ji3Var2 = ji3.f6210m;
        if (!ji3Var.equals(ji3Var2) && num == null) {
            throw new GeneralSecurityException(hl0.m3742g("'idRequirement' must be non-null for ", String.valueOf(ji3Var), " variant."));
        }
        if (ji3Var == ji3Var2 && num != null) {
            xv2.m8669l("'idRequirement' must be null for NO_PREFIX variant.");
            return null;
        }
        cm3 cm3Var = dm3Var.f3045a;
        int length = sa3Var.f11886a.length;
        String str = "Encoded public key byte length for " + String.valueOf(cm3Var) + " must be %d, not " + length;
        cm3 cm3Var2 = cm3.f1758f;
        cm3 cm3Var3 = cm3.f1757e;
        cm3 cm3Var4 = cm3.f1756d;
        if (cm3Var == cm3Var4) {
            if (length != 65) {
                throw new GeneralSecurityException(String.format(str, 65));
            }
        } else if (cm3Var == cm3Var3) {
            if (length != 97) {
                throw new GeneralSecurityException(String.format(str, 97));
            }
        } else if (cm3Var == cm3Var2) {
            if (length != 133) {
                throw new GeneralSecurityException(String.format(str, 133));
            }
        } else if (cm3Var == cm3.f1759g) {
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else {
            if (cm3Var != cm3.f1760h) {
                throw new GeneralSecurityException("Unable to validate public key length for ".concat(String.valueOf(cm3Var)));
            }
            if (length != 1216) {
                throw new GeneralSecurityException(String.format(str, 1216));
            }
        }
        if (cm3Var == cm3Var4 || cm3Var == cm3Var3 || cm3Var == cm3Var2) {
            if (cm3Var == cm3Var4) {
                curve = sn3.f12068a.getCurve();
            } else if (cm3Var == cm3Var3) {
                curve = sn3.f12069b.getCurve();
            } else {
                if (cm3Var != cm3Var2) {
                    pt1.m6581o("Unable to determine NIST curve type for ".concat(String.valueOf(cm3Var)));
                    return null;
                }
                curve = sn3.f12070c.getCurve();
            }
            sn3.m7333f(e20.m2558m0(curve, na3.f8341a, sa3Var.m7231b()), curve);
        }
        if (ji3Var == ji3Var2) {
            sa3VarM6555b = po3.f10427a;
        } else {
            if (num == null) {
                C0933v1.m7860g("idRequirement must be non-null for HpkeParameters.Variant ".concat(String.valueOf(ji3Var)));
                return null;
            }
            if (ji3Var == ji3.f6209l) {
                sa3VarM6555b = po3.m6554a(num.intValue());
            } else {
                if (ji3Var != ji3.f6208k) {
                    C0933v1.m7860g("Unknown HpkeParameters.Variant: ".concat(String.valueOf(ji3Var)));
                    return null;
                }
                sa3VarM6555b = po3.m6555b(num.intValue());
            }
        }
        return new fm3(dm3Var, sa3Var, sa3VarM6555b, num);
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: I */
    public final /* synthetic */ hg3 mo1801I() {
        return this.f4057i;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: K */
    public final Integer mo1802K() {
        return this.f4060l;
    }

    @Override // p000.rm3
    /* JADX INFO: renamed from: O */
    public final sa3 mo3105O() {
        return this.f4059k;
    }
}
