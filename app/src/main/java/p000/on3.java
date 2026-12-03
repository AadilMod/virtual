package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class on3 {

    /* JADX INFO: renamed from: a */
    public static final p53 f9883a;

    /* JADX INFO: renamed from: b */
    public static final p53 f9884b;

    /* JADX INFO: renamed from: c */
    public static final p53 f9885c;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        l83 l83Var = l83.DHKEM_P256_HKDF_SHA256;
        cm3 cm3Var = cm3.f1756d;
        map.put(l83Var, cm3Var);
        map2.put(cm3Var, l83Var);
        l83 l83Var2 = l83.DHKEM_P384_HKDF_SHA384;
        cm3 cm3Var2 = cm3.f1757e;
        map.put(l83Var2, cm3Var2);
        map2.put(cm3Var2, l83Var2);
        l83 l83Var3 = l83.DHKEM_P521_HKDF_SHA512;
        cm3 cm3Var3 = cm3.f1758f;
        map.put(l83Var3, cm3Var3);
        map2.put(cm3Var3, l83Var3);
        l83 l83Var4 = l83.DHKEM_X25519_HKDF_SHA256;
        cm3 cm3Var4 = cm3.f1759g;
        map.put(l83Var4, cm3Var4);
        map2.put(cm3Var4, l83Var4);
        l83 l83Var5 = l83.X_WING;
        cm3 cm3Var5 = cm3.f1760h;
        map.put(l83Var5, cm3Var5);
        map2.put(cm3Var5, l83Var5);
        f9883a = new p53(Collections.unmodifiableMap(map), Collections.unmodifiableMap(map2));
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        k83 k83Var = k83.HKDF_SHA256;
        bm3 bm3Var = bm3.f1347d;
        map3.put(k83Var, bm3Var);
        map4.put(bm3Var, k83Var);
        k83 k83Var2 = k83.HKDF_SHA384;
        bm3 bm3Var2 = bm3.f1348e;
        map3.put(k83Var2, bm3Var2);
        map4.put(bm3Var2, k83Var2);
        k83 k83Var3 = k83.HKDF_SHA512;
        bm3 bm3Var3 = bm3.f1349f;
        map3.put(k83Var3, bm3Var3);
        map4.put(bm3Var3, k83Var3);
        f9884b = new p53(Collections.unmodifiableMap(map3), Collections.unmodifiableMap(map4));
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        j83 j83Var = j83.AES_128_GCM;
        am3 am3Var = am3.f333d;
        map5.put(j83Var, am3Var);
        map6.put(am3Var, j83Var);
        j83 j83Var2 = j83.AES_256_GCM;
        am3 am3Var2 = am3.f334e;
        map5.put(j83Var2, am3Var2);
        map6.put(am3Var2, j83Var2);
        j83 j83Var3 = j83.CHACHA20_POLY1305;
        am3 am3Var3 = am3.f335f;
        map5.put(j83Var3, am3Var3);
        map6.put(am3Var3, j83Var3);
        f9885c = new p53(Collections.unmodifiableMap(map5), Collections.unmodifiableMap(map6));
    }

    /* JADX INFO: renamed from: a */
    public static ry0 m6261a(em3 em3Var) {
        q83 q83VarM6922v = r83.m6922v();
        q83VarM6922v.m5854c();
        ((r83) q83VarM6922v.f8956b).zzf = 0;
        t83 t83VarM6269i = m6269i(em3Var.f3574i);
        q83VarM6922v.m5854c();
        r83.m6920A((r83) q83VarM6922v.f8956b, t83VarM6269i);
        byte[] bArrM7231b = ((sa3) em3Var.f3575j.f15249a).m7231b();
        gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
        q83VarM6922v.m5854c();
        r83.m6924z((r83) q83VarM6922v.f8956b, gd3VarM3685y);
        gd3 gd3VarM1022d = ((r83) q83VarM6922v.m5853b()).m1022d();
        mg3 mg3Var = mg3.f7774e;
        fm3 fm3Var = em3Var.f3574i;
        return ry0.m7144j("type.googleapis.com/google.crypto.tink.HpkePrivateKey", gd3VarM1022d, mg3Var, m6266f(fm3Var.f4057i.f3048d), fm3Var.f4060l);
    }

    /* JADX INFO: renamed from: b */
    public static za3 m6262b(dm3 dm3Var) throws GeneralSecurityException {
        pg3 pg3VarM6266f = m6266f(dm3Var.f3048d);
        m83 m83VarM5571u = n83.m5571u();
        p83 p83VarM6268h = m6268h(dm3Var);
        m83VarM5571u.m5854c();
        n83.m5573x((n83) m83VarM5571u.f8956b, p83VarM6268h);
        return za3.m9098b("type.googleapis.com/google.crypto.tink.HpkePrivateKey", ((n83) m83VarM5571u.m5853b()).m1022d(), pg3VarM6266f);
    }

    /* JADX INFO: renamed from: c */
    public static dm3 m6263c(za3 za3Var) throws GeneralSecurityException {
        String str = (String) za3Var.f15363c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
            pt1.m6581o("Wrong type URL in call to HpkeProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) za3Var.f15362b;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            return m6267g((pg3) za3Var.f15364d, n83.m5572v(hd3Var, md3.f7734a).m5574w());
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing HpkeParameters failed: ", e);
        }
    }

    /* JADX INFO: renamed from: d */
    public static em3 m6264d(ry0 ry0Var) throws GeneralSecurityException {
        String str = (String) ry0Var.f11742b;
        if (!str.equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
            pt1.m6581o("Wrong type URL in call to HpkeProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) ry0Var.f11743c;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            r83 r83VarM6923w = r83.m6923w(hd3Var, md3.f7734a);
            if (r83VarM6923w.m6925u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            t83 t83VarM6926x = r83VarM6923w.m6926x();
            if (t83VarM6926x.m7461u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            dm3 dm3VarM6267g = m6267g((pg3) ry0Var.f11745e, t83VarM6926x.m7462v());
            cm3 cm3Var = dm3VarM6267g.f3045a;
            return em3.m2783Q(fm3.m3104P(dm3VarM6267g, m6270j(cm3Var, t83VarM6926x.m7463z().m3687B()), (Integer) ry0Var.f11746f), new z42(sa3.m7230a(AbstractC0694on.m6254v(new BigInteger(1, r83VarM6923w.m6927y().m3687B()), dn3.m2289b(cm3Var)))));
        } catch (vd3 unused) {
            xv2.m8669l("Parsing HpkePrivateKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static fm3 m6265e(ry0 ry0Var) throws GeneralSecurityException {
        String str = (String) ry0Var.f11742b;
        if (!str.equals("type.googleapis.com/google.crypto.tink.HpkePublicKey")) {
            pt1.m6581o("Wrong type URL in call to HpkeProtoSerialization.parsePublicKey: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) ry0Var.f11743c;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            t83 t83VarM7460y = t83.m7460y(hd3Var, md3.f7734a);
            if (t83VarM7460y.m7461u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            dm3 dm3VarM6267g = m6267g((pg3) ry0Var.f11745e, t83VarM7460y.m7462v());
            return fm3.m3104P(dm3VarM6267g, m6270j(dm3VarM6267g.f3045a, t83VarM7460y.m7463z().m3687B()), (Integer) ry0Var.f11746f);
        } catch (vd3 unused) {
            xv2.m8669l("Parsing HpkePublicKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static pg3 m6266f(ji3 ji3Var) throws GeneralSecurityException {
        if (ji3Var.equals(ji3.f6210m)) {
            return pg3.f10319e;
        }
        if (ji3Var == ji3.f6208k) {
            return pg3.f10317c;
        }
        if (ji3Var == ji3.f6209l) {
            return pg3.f10320f;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(ji3Var)));
    }

    /* JADX INFO: renamed from: g */
    public static dm3 m6267g(pg3 pg3Var, p83 p83Var) throws GeneralSecurityException {
        ji3 ji3Var;
        ya3 ya3VarM2283b = dm3.m2283b();
        if (pg3Var.equals(pg3.f10319e)) {
            ji3Var = ji3.f6210m;
        } else if (pg3Var == pg3.f10317c) {
            ji3Var = ji3.f6208k;
        } else {
            if (pg3Var != pg3.f10320f && pg3Var != pg3.f10318d) {
                throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(pg3Var)));
            }
            ji3Var = ji3.f6209l;
        }
        ya3VarM2283b.f14819e = ji3Var;
        ya3VarM2283b.f14817c = (cm3) f9883a.m6421c(p83Var.m6433w());
        ya3VarM2283b.f14816b = (bm3) f9884b.m6421c(p83Var.m6432v());
        ya3VarM2283b.f14818d = (am3) f9885c.m6421c(p83Var.m6431u());
        return ya3VarM2283b.m8787j();
    }

    /* JADX INFO: renamed from: h */
    public static p83 m6268h(dm3 dm3Var) {
        o83 o83VarM6428x = p83.m6428x();
        l83 l83Var = (l83) f9883a.m6420b(dm3Var.f3045a);
        o83VarM6428x.m5854c();
        p83.m6427B((p83) o83VarM6428x.f8956b, l83Var);
        k83 k83Var = (k83) f9884b.m6420b(dm3Var.f3046b);
        o83VarM6428x.m5854c();
        p83.m6426A((p83) o83VarM6428x.f8956b, k83Var);
        j83 j83Var = (j83) f9885c.m6420b(dm3Var.f3047c);
        o83VarM6428x.m5854c();
        p83.m6430z((p83) o83VarM6428x.f8956b, j83Var);
        return (p83) o83VarM6428x.m5853b();
    }

    /* JADX INFO: renamed from: i */
    public static t83 m6269i(fm3 fm3Var) {
        s83 s83VarM7458w = t83.m7458w();
        s83VarM7458w.m5854c();
        ((t83) s83VarM7458w.f8956b).zzf = 0;
        p83 p83VarM6268h = m6268h(fm3Var.f4057i);
        s83VarM7458w.m5854c();
        t83.m7455A((t83) s83VarM7458w.f8956b, p83VarM6268h);
        byte[] bArrM7231b = fm3Var.f4058j.m7231b();
        gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
        s83VarM7458w.m5854c();
        t83.m7456B((t83) s83VarM7458w.f8956b, gd3VarM3685y);
        return (t83) s83VarM7458w.m5853b();
    }

    /* JADX INFO: renamed from: j */
    public static sa3 m6270j(cm3 cm3Var, byte[] bArr) throws GeneralSecurityException {
        int i;
        BigInteger bigInteger = new BigInteger(1, bArr);
        byte[] bArr2 = dn3.f3066a;
        if (cm3Var == cm3.f1759g) {
            i = 32;
        } else if (cm3Var == cm3.f1756d) {
            i = 65;
        } else if (cm3Var == cm3.f1757e) {
            i = 97;
        } else if (cm3Var == cm3.f1758f) {
            i = 133;
        } else {
            if (cm3Var != cm3.f1760h) {
                xv2.m8669l("Unrecognized HPKE KEM identifier");
                return null;
            }
            i = 1216;
        }
        return sa3.m7230a(AbstractC0694on.m6254v(bigInteger, i));
    }
}
