package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class la3 implements df3 {

    /* JADX INFO: renamed from: a */
    public static final p53 f7161a;

    /* JADX INFO: renamed from: b */
    public static final p53 f7162b;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ma3 ma3Var = ma3.f7687a;
        ul3 ul3Var = ul3.f12867b;
        map.put(ma3Var, ul3Var);
        map2.put(ul3Var, ma3Var);
        ma3 ma3Var2 = ma3.f7688b;
        ul3 ul3Var2 = ul3.f12868c;
        map.put(ma3Var2, ul3Var2);
        map2.put(ul3Var2, ma3Var2);
        ma3 ma3Var3 = ma3.f7689c;
        ul3 ul3Var3 = ul3.f12869d;
        map.put(ma3Var3, ul3Var3);
        map2.put(ul3Var3, ma3Var3);
        f7161a = new p53(Collections.unmodifiableMap(map), Collections.unmodifiableMap(map2));
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        na3 na3Var = na3.f8341a;
        wl3 wl3Var = wl3.f13962c;
        map3.put(na3Var, wl3Var);
        map4.put(wl3Var, na3Var);
        na3 na3Var2 = na3.f8342b;
        wl3 wl3Var2 = wl3.f13961b;
        map3.put(na3Var2, wl3Var2);
        map4.put(wl3Var2, na3Var2);
        na3 na3Var3 = na3.f8343c;
        wl3 wl3Var3 = wl3.f13963d;
        map3.put(na3Var3, wl3Var3);
        map4.put(wl3Var3, na3Var3);
        f7162b = new p53(Collections.unmodifiableMap(map3), Collections.unmodifiableMap(map4));
    }

    /* JADX INFO: renamed from: a */
    public static la3 m5004a(zl3 zl3Var) throws GeneralSecurityException {
        xl3 xl3Var = zl3Var.f15601i;
        ma3 ma3Var = (ma3) f7161a.m6420b(xl3Var.f14490a);
        ECPoint eCPoint = zl3Var.f15602j;
        byte[] byteArray = eCPoint.getAffineX().toByteArray();
        byte[] byteArray2 = eCPoint.getAffineY().toByteArray();
        ECParameterSpec eCParameterSpecM2556l0 = e20.m2556l0(ma3Var);
        ECPoint eCPoint2 = new ECPoint(new BigInteger(1, byteArray), new BigInteger(1, byteArray2));
        sn3.m7333f(eCPoint2, eCParameterSpecM2556l0.getCurve());
        ECPublicKeySpec eCPublicKeySpec = new ECPublicKeySpec(eCPoint2, eCParameterSpecM2556l0);
        ja2 ja2Var = ja2.f6095r;
        List list = Collections.EMPTY_LIST;
        ECPublicKey eCPublicKey = (ECPublicKey) ((KeyFactory) ja2Var.m4424E("EC")).generatePublic(eCPublicKeySpec);
        sa3 sa3Var = xl3Var.f14495f;
        if (sa3Var != null) {
            sa3Var.m7231b();
        }
        m5005b(xl3Var.f14491b);
        r43.m6910u(xl3Var);
        zl3Var.f15604l.m7231b();
        la3 la3Var = new la3();
        sn3.m7333f(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
        return la3Var;
    }

    /* JADX INFO: renamed from: b */
    public static final String m5005b(vl3 vl3Var) throws GeneralSecurityException {
        if (vl3Var.equals(vl3.f13413b)) {
            return "HmacSha1";
        }
        if (vl3Var == vl3.f13414c) {
            return "HmacSha224";
        }
        if (vl3Var == vl3.f13415d) {
            return "HmacSha256";
        }
        if (vl3Var == vl3.f13416e) {
            return "HmacSha384";
        }
        if (vl3Var == vl3.f13417f) {
            return "HmacSha512";
        }
        throw new GeneralSecurityException("hash unsupported for EciesAeadHkdf: ".concat(String.valueOf(vl3Var)));
    }
}
