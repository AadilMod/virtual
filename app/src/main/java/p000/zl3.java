package p000;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* JADX INFO: loaded from: classes.dex */
public final class zl3 extends rm3 {

    /* JADX INFO: renamed from: i */
    public final xl3 f15601i;

    /* JADX INFO: renamed from: j */
    public final ECPoint f15602j;

    /* JADX INFO: renamed from: k */
    public final sa3 f15603k;

    /* JADX INFO: renamed from: l */
    public final sa3 f15604l;

    /* JADX INFO: renamed from: m */
    public final Integer f15605m;

    public zl3(xl3 xl3Var, ECPoint eCPoint, sa3 sa3Var, sa3 sa3Var2, Integer num) {
        this.f15601i = xl3Var;
        this.f15602j = eCPoint;
        this.f15603k = sa3Var;
        this.f15604l = sa3Var2;
        this.f15605m = num;
    }

    /* JADX INFO: renamed from: P */
    public static zl3 m9223P(xl3 xl3Var, sa3 sa3Var, Integer num) throws GeneralSecurityException {
        ul3 ul3Var = xl3Var.f14490a;
        ii3 ii3Var = xl3Var.f14493d;
        if (!ul3Var.equals(ul3.f12870e)) {
            xv2.m8669l("createForCurveX25519 may only be called with parameters for curve X25519");
            return null;
        }
        m9226S(ii3Var, num);
        if (sa3Var.f11886a.length == 32) {
            return new zl3(xl3Var, null, sa3Var, m9225R(ii3Var, num), num);
        }
        xv2.m8669l("Encoded public point byte length for X25519 curve must be 32");
        return null;
    }

    /* JADX INFO: renamed from: Q */
    public static zl3 m9224Q(xl3 xl3Var, ECPoint eCPoint, Integer num) throws GeneralSecurityException {
        EllipticCurve curve;
        ul3 ul3Var = xl3Var.f14490a;
        ii3 ii3Var = xl3Var.f14493d;
        if (ul3Var.equals(ul3.f12870e)) {
            xv2.m8669l("createForNistCurve may only be called with parameters for NIST curve");
            return null;
        }
        m9226S(ii3Var, num);
        if (ul3Var == ul3.f12867b) {
            curve = sn3.f12068a.getCurve();
        } else if (ul3Var == ul3.f12868c) {
            curve = sn3.f12069b.getCurve();
        } else {
            if (ul3Var != ul3.f12869d) {
                pt1.m6581o("Unable to determine NIST curve type for ".concat(String.valueOf(ul3Var)));
                return null;
            }
            curve = sn3.f12070c.getCurve();
        }
        sn3.m7333f(eCPoint, curve);
        return new zl3(xl3Var, eCPoint, null, m9225R(ii3Var, num), num);
    }

    /* JADX INFO: renamed from: R */
    public static sa3 m9225R(ii3 ii3Var, Integer num) {
        if (ii3Var == ii3.f5597u) {
            return po3.f10427a;
        }
        if (num == null) {
            C0933v1.m7860g("idRequirement must be non-null for EciesParameters.Variant: ".concat(String.valueOf(ii3Var)));
            return null;
        }
        if (ii3Var == ii3.f5596t) {
            return po3.m6554a(num.intValue());
        }
        if (ii3Var == ii3.f5595s) {
            return po3.m6555b(num.intValue());
        }
        C0933v1.m7860g("Unknown EciesParameters.Variant: ".concat(String.valueOf(ii3Var)));
        return null;
    }

    /* JADX INFO: renamed from: S */
    public static void m9226S(ii3 ii3Var, Integer num) throws GeneralSecurityException {
        ii3 ii3Var2 = ii3.f5597u;
        if (ii3Var != ii3Var2 && num == null) {
            throw new GeneralSecurityException(hl0.m3742g("'idRequirement' must be non-null for ", String.valueOf(ii3Var), " variant."));
        }
        if (ii3Var == ii3Var2 && num != null) {
            xv2.m8669l("'idRequirement' must be null for NO_PREFIX variant.");
        }
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: I */
    public final /* synthetic */ hg3 mo1801I() {
        return this.f15601i;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: K */
    public final Integer mo1802K() {
        return this.f15605m;
    }

    @Override // p000.rm3
    /* JADX INFO: renamed from: O */
    public final sa3 mo3105O() {
        return this.f15604l;
    }
}
