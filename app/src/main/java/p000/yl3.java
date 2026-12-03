package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class yl3 extends qm3 {

    /* JADX INFO: renamed from: i */
    public final zl3 f15023i;

    /* JADX INFO: renamed from: j */
    public final s82 f15024j;

    /* JADX INFO: renamed from: k */
    public final z42 f15025k;

    public yl3(zl3 zl3Var, s82 s82Var, z42 z42Var) {
        this.f15023i = zl3Var;
        this.f15024j = s82Var;
        this.f15025k = z42Var;
    }

    /* JADX INFO: renamed from: Q */
    public static yl3 m8893Q(zl3 zl3Var, z42 z42Var) throws GeneralSecurityException {
        sa3 sa3Var = zl3Var.f15603k;
        if (sa3Var == null) {
            xv2.m8669l("ECIES private key for X25519 curve cannot be constructed with NIST-curve public key");
            return null;
        }
        byte[] bArrM7231b = ((sa3) z42Var.f15249a).m7231b();
        byte[] bArrM7231b2 = sa3Var.m7231b();
        if (bArrM7231b.length != 32) {
            xv2.m8669l("Private key bytes length for X25519 curve must be 32");
            return null;
        }
        if (Arrays.equals(xx0.m8671A(bArrM7231b), bArrM7231b2)) {
            return new yl3(zl3Var, null, z42Var);
        }
        xv2.m8669l("Invalid private key for public key.");
        return null;
    }

    /* JADX INFO: renamed from: R */
    public static yl3 m8894R(zl3 zl3Var, s82 s82Var) throws GeneralSecurityException {
        ECPoint eCPoint = zl3Var.f15602j;
        if (eCPoint == null) {
            xv2.m8669l("ECIES private key for NIST curve cannot be constructed with X25519-curve public key");
            return null;
        }
        BigInteger bigInteger = (BigInteger) s82Var.f11874a;
        ul3 ul3Var = zl3Var.f15601i.f14490a;
        BigInteger order = m8895S(ul3Var).getOrder();
        if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
            xv2.m8669l("Invalid private value");
            return null;
        }
        if (sn3.m7332e(bigInteger, m8895S(ul3Var)).equals(eCPoint)) {
            return new yl3(zl3Var, s82Var, null);
        }
        xv2.m8669l("Invalid private value");
        return null;
    }

    /* JADX INFO: renamed from: S */
    public static ECParameterSpec m8895S(ul3 ul3Var) {
        if (ul3Var == ul3.f12867b) {
            return sn3.f12068a;
        }
        if (ul3Var == ul3.f12868c) {
            return sn3.f12069b;
        }
        if (ul3Var == ul3.f12869d) {
            return sn3.f12070c;
        }
        pt1.m6581o("Unable to determine NIST curve type for ".concat(String.valueOf(ul3Var)));
        return null;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: I */
    public final hg3 mo1801I() {
        return this.f15023i.f15601i;
    }

    @Override // p000.qm3
    /* JADX INFO: renamed from: O */
    public final /* synthetic */ ye3 mo2784O() {
        return this.f15023i;
    }

    @Override // p000.qm3
    /* JADX INFO: renamed from: P */
    public final /* synthetic */ rm3 mo2785P() {
        return this.f15023i;
    }
}
