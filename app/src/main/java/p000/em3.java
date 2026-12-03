package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class em3 extends qm3 {

    /* JADX INFO: renamed from: i */
    public final fm3 f3574i;

    /* JADX INFO: renamed from: j */
    public final z42 f3575j;

    public em3(fm3 fm3Var, z42 z42Var) {
        this.f3574i = fm3Var;
        this.f3575j = z42Var;
    }

    /* JADX INFO: renamed from: Q */
    public static em3 m2783Q(fm3 fm3Var, z42 z42Var) throws GeneralSecurityException {
        ECParameterSpec eCParameterSpec;
        dm3 dm3Var = fm3Var.f4057i;
        cm3 cm3Var = dm3Var.f3045a;
        sa3 sa3Var = (sa3) z42Var.f15249a;
        int length = sa3Var.f11886a.length;
        String str = "Encoded private key byte length for " + String.valueOf(cm3Var) + " must be %d, not " + length;
        cm3 cm3Var2 = cm3.f1760h;
        cm3 cm3Var3 = cm3.f1759g;
        cm3 cm3Var4 = cm3.f1758f;
        cm3 cm3Var5 = cm3.f1757e;
        cm3 cm3Var6 = cm3.f1756d;
        if (cm3Var == cm3Var6) {
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else if (cm3Var == cm3Var5) {
            if (length != 48) {
                throw new GeneralSecurityException(String.format(str, 48));
            }
        } else if (cm3Var == cm3Var4) {
            if (length != 66) {
                throw new GeneralSecurityException(String.format(str, 66));
            }
        } else if (cm3Var == cm3Var3) {
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else {
            if (cm3Var != cm3Var2) {
                throw new GeneralSecurityException("Unable to validate private key length for ".concat(String.valueOf(cm3Var)));
            }
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        }
        cm3 cm3Var7 = dm3Var.f3045a;
        byte[] bArrM7231b = fm3Var.f4058j.m7231b();
        byte[] bArrM7231b2 = sa3Var.m7231b();
        if (cm3Var7 == cm3Var6 || cm3Var7 == cm3Var5 || cm3Var7 == cm3Var4) {
            if (cm3Var7 == cm3Var6) {
                eCParameterSpec = sn3.f12068a;
            } else if (cm3Var7 == cm3Var5) {
                eCParameterSpec = sn3.f12069b;
            } else {
                if (cm3Var7 != cm3Var4) {
                    pt1.m6581o("Unable to determine NIST curve params for ".concat(String.valueOf(cm3Var7)));
                    return null;
                }
                eCParameterSpec = sn3.f12070c;
            }
            BigInteger order = eCParameterSpec.getOrder();
            BigInteger bigInteger = new BigInteger(1, bArrM7231b2);
            if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
                xv2.m8669l("Invalid private key.");
                return null;
            }
            if (!sn3.m7332e(bigInteger, eCParameterSpec).equals(e20.m2558m0(eCParameterSpec.getCurve(), na3.f8341a, bArrM7231b))) {
                xv2.m8669l("Invalid private key for public key.");
                return null;
            }
        } else if (cm3Var7 == cm3Var3) {
            if (!Arrays.equals(xx0.m8671A(bArrM7231b2), bArrM7231b)) {
                xv2.m8669l("Invalid private key for public key.");
                return null;
            }
        } else if (cm3Var7 != cm3Var2) {
            pt1.m6581o("Unable to validate key pair for ".concat(String.valueOf(cm3Var7)));
            return null;
        }
        return new em3(fm3Var, z42Var);
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: I */
    public final hg3 mo1801I() {
        return this.f3574i.f4057i;
    }

    @Override // p000.qm3
    /* JADX INFO: renamed from: O */
    public final /* synthetic */ ye3 mo2784O() {
        return this.f3574i;
    }

    @Override // p000.qm3
    /* JADX INFO: renamed from: P */
    public final /* synthetic */ rm3 mo2785P() {
        return this.f3574i;
    }
}
