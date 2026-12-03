package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class tm3 {

    /* JADX INFO: renamed from: a */
    public static final za3 f12446a;

    /* JADX INFO: renamed from: b */
    public static final so3 f12447b;

    /* JADX INFO: renamed from: c */
    public static final qo3 f12448c;

    /* JADX INFO: renamed from: d */
    public static final ao3 f12449d;

    /* JADX INFO: renamed from: e */
    public static final yn3 f12450e;

    /* JADX INFO: renamed from: f */
    public static final ao3 f12451f;

    /* JADX INFO: renamed from: g */
    public static final yn3 f12452g;

    /* JADX INFO: renamed from: h */
    public static final p53 f12453h;

    /* JADX INFO: renamed from: i */
    public static final p53 f12454i;

    /* JADX INFO: renamed from: j */
    public static final p53 f12455j;

    static {
        ur2 ur2Var = new ur2();
        ur2Var.m7798f(si3.class, new jh3(11));
        ur2Var.m7797e("type.googleapis.com/google.crypto.tink.AesGcmKey", new mh3(11));
        ur2Var.m7798f(ki3.class, new jh3(12));
        ur2Var.m7797e("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new mh3(12));
        ur2Var.m7798f(pk3.class, new jh3(9));
        ur2Var.m7797e("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new mh3(9));
        ur2Var.m7798f(ml3.class, new jh3(10));
        ur2Var.m7797e("type.googleapis.com/google.crypto.tink.AesSivKey", new mh3(10));
        f12446a = ur2Var.m7793a();
        f12447b = new so3(xl3.class, new sk3(11));
        f12448c = new qo3("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new tk3(11));
        f12449d = new ao3(zl3.class, new uk3(11));
        f12450e = new yn3("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", new rk3(12));
        f12451f = new ao3(yl3.class, new sk3(12));
        f12452g = new yn3("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new tk3(12));
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ks3 ks3Var = ks3.SHA1;
        vl3 vl3Var = vl3.f13413b;
        map.put(ks3Var, vl3Var);
        map2.put(vl3Var, ks3Var);
        ks3 ks3Var2 = ks3.SHA224;
        vl3 vl3Var2 = vl3.f13414c;
        map.put(ks3Var2, vl3Var2);
        map2.put(vl3Var2, ks3Var2);
        ks3 ks3Var3 = ks3.SHA256;
        vl3 vl3Var3 = vl3.f13415d;
        map.put(ks3Var3, vl3Var3);
        map2.put(vl3Var3, ks3Var3);
        ks3 ks3Var4 = ks3.SHA384;
        vl3 vl3Var4 = vl3.f13416e;
        map.put(ks3Var4, vl3Var4);
        map2.put(vl3Var4, ks3Var4);
        ks3 ks3Var5 = ks3.SHA512;
        vl3 vl3Var5 = vl3.f13417f;
        map.put(ks3Var5, vl3Var5);
        map2.put(vl3Var5, ks3Var5);
        f12453h = new p53(Collections.unmodifiableMap(map), Collections.unmodifiableMap(map2));
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        hs3 hs3Var = hs3.NIST_P256;
        ul3 ul3Var = ul3.f12867b;
        map3.put(hs3Var, ul3Var);
        map4.put(ul3Var, hs3Var);
        hs3 hs3Var2 = hs3.NIST_P384;
        ul3 ul3Var2 = ul3.f12868c;
        map3.put(hs3Var2, ul3Var2);
        map4.put(ul3Var2, hs3Var2);
        hs3 hs3Var3 = hs3.NIST_P521;
        ul3 ul3Var3 = ul3.f12869d;
        map3.put(hs3Var3, ul3Var3);
        map4.put(ul3Var3, hs3Var3);
        hs3 hs3Var4 = hs3.CURVE25519;
        ul3 ul3Var4 = ul3.f12870e;
        map3.put(hs3Var4, ul3Var4);
        map4.put(ul3Var4, hs3Var4);
        f12454i = new p53(Collections.unmodifiableMap(map3), Collections.unmodifiableMap(map4));
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        ur3 ur3Var = ur3.UNCOMPRESSED;
        wl3 wl3Var = wl3.f13962c;
        map5.put(ur3Var, wl3Var);
        map6.put(wl3Var, ur3Var);
        ur3 ur3Var2 = ur3.COMPRESSED;
        wl3 wl3Var2 = wl3.f13961b;
        map5.put(ur3Var2, wl3Var2);
        map6.put(wl3Var2, ur3Var2);
        ur3 ur3Var3 = ur3.DO_NOT_USE_CRUNCHY_UNCOMPRESSED;
        wl3 wl3Var3 = wl3.f13963d;
        map5.put(ur3Var3, wl3Var3);
        map6.put(wl3Var3, ur3Var3);
        f12455j = new p53(Collections.unmodifiableMap(map5), Collections.unmodifiableMap(map6));
    }

    /* JADX INFO: renamed from: a */
    public static ry0 m7568a(yl3 yl3Var) throws GeneralSecurityException {
        bs3 bs3VarM1885v = cs3.m1885v();
        bs3VarM1885v.m5854c();
        ((cs3) bs3VarM1885v.f8956b).zzf = 0;
        es3 es3VarM7576i = m7576i(yl3Var.f15023i);
        bs3VarM1885v.m5854c();
        cs3.m1883A((cs3) bs3VarM1885v.f8956b, es3VarM7576i);
        zl3 zl3Var = yl3Var.f15023i;
        xl3 xl3Var = zl3Var.f15601i;
        if (xl3Var.f14490a.equals(ul3.f12870e)) {
            byte[] bArrM7231b = ((sa3) yl3Var.f15025k.f15249a).m7231b();
            gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
            bs3VarM1885v.m5854c();
            cs3.m1887z((cs3) bs3VarM1885v.f8956b, gd3VarM3685y);
        } else {
            byte[] bArrM6254v = AbstractC0694on.m6254v((BigInteger) yl3Var.f15024j.f11874a, m7572e(xl3Var.f14490a));
            gd3 gd3Var = hd3.f4940b;
            gd3 gd3VarM3685y2 = hd3.m3685y(bArrM6254v, 0, bArrM6254v.length);
            bs3VarM1885v.m5854c();
            cs3.m1887z((cs3) bs3VarM1885v.f8956b, gd3VarM3685y2);
        }
        return ry0.m7144j("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", ((cs3) bs3VarM1885v.m5853b()).m1022d(), mg3.f7774e, m7573f(xl3Var.f14493d), zl3Var.f15605m);
    }

    /* JADX INFO: renamed from: b */
    public static xl3 m7569b(za3 za3Var) throws GeneralSecurityException {
        String str = (String) za3Var.f15363c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
            pt1.m6581o("Wrong type URL in call to EciesProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) za3Var.f15362b;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            return m7574g((pg3) za3Var.f15364d, yr3.m8937v(hd3Var, md3.f7734a).m8939w());
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing EciesParameters failed: ", e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static yl3 m7570c(ry0 ry0Var) throws GeneralSecurityException {
        String str = (String) ry0Var.f11742b;
        Integer num = (Integer) ry0Var.f11746f;
        if (!str.equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
            pt1.m6581o("Wrong type URL in call to EciesProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) ry0Var.f11743c;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            cs3 cs3VarM1886w = cs3.m1886w(hd3Var, md3.f7734a);
            if (cs3VarM1886w.m1888u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            es3 es3VarM1889x = cs3VarM1886w.m1889x();
            if (es3VarM1889x.m2812u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            xl3 xl3VarM7574g = m7574g((pg3) ry0Var.f11745e, es3VarM1889x.m2813v());
            return xl3VarM7574g.f14490a.equals(ul3.f12870e) ? yl3.m8893Q(zl3.m9223P(xl3VarM7574g, sa3.m7230a(es3VarM1889x.m2814z().m3687B()), num), new z42(sa3.m7230a(cs3VarM1886w.m1890y().m3687B()))) : yl3.m8894R(zl3.m9224Q(xl3VarM7574g, new ECPoint(new BigInteger(1, es3VarM1889x.m2814z().m3687B()), new BigInteger(1, es3VarM1889x.m2811A().m3687B())), num), new s82(new BigInteger(1, cs3VarM1886w.m1890y().m3687B())));
        } catch (IllegalArgumentException | vd3 unused) {
            xv2.m8669l("Parsing EcdsaPrivateKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static zl3 m7571d(ry0 ry0Var) throws GeneralSecurityException {
        String str = (String) ry0Var.f11742b;
        Integer num = (Integer) ry0Var.f11746f;
        if (!str.equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey")) {
            pt1.m6581o("Wrong type URL in call to EciesProtoSerialization.parsePublicKey: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) ry0Var.f11743c;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            es3 es3VarM2810y = es3.m2810y(hd3Var, md3.f7734a);
            if (es3VarM2810y.m2812u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            xl3 xl3VarM7574g = m7574g((pg3) ry0Var.f11745e, es3VarM2810y.m2813v());
            if (!xl3VarM7574g.f14490a.equals(ul3.f12870e)) {
                return zl3.m9224Q(xl3VarM7574g, new ECPoint(new BigInteger(1, es3VarM2810y.m2814z().m3687B()), new BigInteger(1, es3VarM2810y.m2811A().m3687B())), num);
            }
            if (es3VarM2810y.m2811A().mo2674q() == 0) {
                return zl3.m9223P(xl3VarM7574g, sa3.m7230a(es3VarM2810y.m2814z().m3687B()), num);
            }
            throw new GeneralSecurityException("Y must be empty for X25519 points");
        } catch (IllegalArgumentException | vd3 unused) {
            xv2.m8669l("Parsing EcdsaPublicKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m7572e(ul3 ul3Var) throws GeneralSecurityException {
        if (ul3.f12867b == ul3Var) {
            return 33;
        }
        if (ul3.f12868c == ul3Var) {
            return 49;
        }
        if (ul3.f12869d == ul3Var) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType ".concat(String.valueOf(ul3Var)));
    }

    /* JADX INFO: renamed from: f */
    public static pg3 m7573f(ii3 ii3Var) {
        if (ii3Var == ii3.f5597u) {
            return pg3.f10319e;
        }
        if (ii3Var == ii3.f5595s) {
            return pg3.f10317c;
        }
        if (ii3Var == ii3.f5596t) {
            return pg3.f10320f;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(ii3Var)));
    }

    /* JADX INFO: renamed from: g */
    public static xl3 m7574g(pg3 pg3Var, as3 as3Var) throws GeneralSecurityException {
        ii3 ii3Var;
        w83 w83VarM8486u = x83.m8486u();
        w83VarM8486u.m8194d(as3Var.m664v().m8321w().m8492z());
        w83VarM8486u.m8196f(5);
        w83VarM8486u.m8195e(as3Var.m664v().m8321w().m8491y());
        x83 x83Var = (x83) w83VarM8486u.m5853b();
        Set set = xl3.f14489g;
        C0865t7 c0865t7 = new C0865t7(9);
        if (pg3Var.equals(pg3.f10319e)) {
            ii3Var = ii3.f5597u;
        } else if (pg3Var == pg3.f10317c) {
            ii3Var = ii3.f5595s;
        } else {
            if (pg3Var != pg3.f10320f && pg3Var != pg3.f10318d) {
                throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(pg3Var)));
            }
            ii3Var = ii3.f5596t;
        }
        c0865t7.f12276e = ii3Var;
        c0865t7.f12272a = (ul3) f12454i.m6421c(as3Var.m665y().m3511w());
        c0865t7.f12273b = (vl3) f12453h.m6421c(as3Var.m665y().m3512x());
        c0865t7.m7440w(xx0.m8693w(x83Var.m1023e(), f12446a));
        sa3 sa3VarM7230a = sa3.m7230a(as3Var.m665y().m3513y().m3687B());
        if (sa3VarM7230a.f11886a.length == 0) {
            sa3VarM7230a = null;
        }
        c0865t7.f12277f = sa3VarM7230a;
        if (!as3Var.m665y().m3511w().equals(hs3.CURVE25519)) {
            c0865t7.f12274c = (wl3) f12455j.m6421c(as3Var.m663u());
        } else if (!as3Var.m663u().equals(ur3.COMPRESSED)) {
            xv2.m8669l("For CURVE25519 EcPointFormat must be compressed");
            return null;
        }
        return c0865t7.m7430B();
    }

    /* JADX INFO: renamed from: h */
    public static as3 m7575h(xl3 xl3Var) {
        fs3 fs3VarM3508u = gs3.m3508u();
        hs3 hs3Var = (hs3) f12454i.m6420b(xl3Var.f14490a);
        fs3VarM3508u.m5854c();
        gs3.m3510z((gs3) fs3VarM3508u.f8956b, hs3Var);
        ks3 ks3Var = (ks3) f12453h.m6420b(xl3Var.f14491b);
        fs3VarM3508u.m5854c();
        gs3.m3506A((gs3) fs3VarM3508u.f8956b, ks3Var);
        sa3 sa3Var = xl3Var.f14495f;
        if (sa3Var != null && sa3Var.f11886a.length > 0) {
            byte[] bArrM7231b = sa3Var.m7231b();
            gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
            fs3VarM3508u.m5854c();
            gs3.m3507B((gs3) fs3VarM3508u.f8956b, gd3VarM3685y);
        }
        gs3 gs3Var = (gs3) fs3VarM3508u.m5853b();
        try {
            byte[] bArrM8696z = xx0.m8696z(xl3Var.f14494e, f12446a);
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            x83 x83VarM8489x = x83.m8489x(bArrM8696z, md3.f7734a);
            vr3 vr3VarM8318u = wr3.m8318u();
            w83 w83VarM8486u = x83.m8486u();
            w83VarM8486u.m8194d(x83VarM8489x.m8492z());
            w83VarM8486u.m8196f(3);
            w83VarM8486u.m8195e(x83VarM8489x.m8491y());
            x83 x83Var = (x83) w83VarM8486u.m5853b();
            vr3VarM8318u.m5854c();
            wr3.m8320x((wr3) vr3VarM8318u.f8956b, x83Var);
            wr3 wr3Var = (wr3) vr3VarM8318u.m5853b();
            wl3 wl3Var = xl3Var.f14492c;
            if (wl3Var == null) {
                wl3Var = wl3.f13961b;
            }
            zr3 zr3VarM660w = as3.m660w();
            zr3VarM660w.m5854c();
            as3.m659B((as3) zr3VarM660w.f8956b, gs3Var);
            zr3VarM660w.m5854c();
            as3.m662z((as3) zr3VarM660w.f8956b, wr3Var);
            ur3 ur3Var = (ur3) f12455j.m6420b(wl3Var);
            zr3VarM660w.m5854c();
            as3.m658A((as3) zr3VarM660w.f8956b, ur3Var);
            return (as3) zr3VarM660w.m5853b();
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing EciesParameters failed: ", e);
        }
    }

    /* JADX INFO: renamed from: i */
    public static es3 m7576i(zl3 zl3Var) throws GeneralSecurityException {
        xl3 xl3Var = zl3Var.f15601i;
        if (xl3Var.f14490a.equals(ul3.f12870e)) {
            ds3 ds3VarM2808w = es3.m2808w();
            ds3VarM2808w.m5854c();
            ((es3) ds3VarM2808w.f8956b).zzf = 0;
            as3 as3VarM7575h = m7575h(xl3Var);
            ds3VarM2808w.m5854c();
            es3.m2804B((es3) ds3VarM2808w.f8956b, as3VarM7575h);
            byte[] bArrM7231b = zl3Var.f15603k.m7231b();
            gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
            ds3VarM2808w.m5854c();
            es3.m2806D((es3) ds3VarM2808w.f8956b, gd3VarM3685y);
            gd3 gd3Var = hd3.f4940b;
            ds3VarM2808w.m5854c();
            es3.m2807E((es3) ds3VarM2808w.f8956b, gd3Var);
            return (es3) ds3VarM2808w.m5853b();
        }
        int iM7572e = m7572e(xl3Var.f14490a);
        ECPoint eCPoint = zl3Var.f15602j;
        if (eCPoint == null) {
            xv2.m8669l("NistCurvePoint was null for NIST curve");
            return null;
        }
        ds3 ds3VarM2808w2 = es3.m2808w();
        ds3VarM2808w2.m5854c();
        ((es3) ds3VarM2808w2.f8956b).zzf = 0;
        as3 as3VarM7575h2 = m7575h(xl3Var);
        ds3VarM2808w2.m5854c();
        es3.m2804B((es3) ds3VarM2808w2.f8956b, as3VarM7575h2);
        byte[] bArrM6254v = AbstractC0694on.m6254v(eCPoint.getAffineX(), iM7572e);
        gd3 gd3Var2 = hd3.f4940b;
        gd3 gd3VarM3685y2 = hd3.m3685y(bArrM6254v, 0, bArrM6254v.length);
        ds3VarM2808w2.m5854c();
        es3.m2806D((es3) ds3VarM2808w2.f8956b, gd3VarM3685y2);
        byte[] bArrM6254v2 = AbstractC0694on.m6254v(eCPoint.getAffineY(), iM7572e);
        gd3 gd3VarM3685y3 = hd3.m3685y(bArrM6254v2, 0, bArrM6254v2.length);
        ds3VarM2808w2.m5854c();
        es3.m2807E((es3) ds3VarM2808w2.f8956b, gd3VarM3685y3);
        return (es3) ds3VarM2808w2.m5853b();
    }
}
