package p000;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ai3 {
    static {
        int i = w93.zza;
        try {
            m230a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m230a() throws GeneralSecurityException {
        no3 no3Var = no3.f8608b;
        no3Var.m5664c(ei3.f3507b);
        no3Var.m5663b(ei3.f3508c);
        wp3.m8303a();
        int i = hi3.f4999e;
        if (!xk1.m8579O(i)) {
            xv2.m8669l("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        oo3 oo3Var = oo3.f9890b;
        oo3Var.m6279e(cy0.f2774w);
        oo3Var.m6278d(cy0.f2775x);
        oo3Var.m6277c(cy0.f2776y);
        oo3Var.m6276b(cy0.f2777z);
        no3Var.m5663b(hi3.f4995a);
        mo3 mo3Var = mo3.f7958b;
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", hk3.f5024e);
        C0865t7 c0865t7 = new C0865t7(8);
        c0865t7.m7439v(16);
        c0865t7.m7441x(32);
        c0865t7.m7443z(16);
        c0865t7.m7442y(16);
        ii3 ii3Var = ii3.f5587e;
        c0865t7.f12276e = ii3Var;
        ji3 ji3Var = ji3.f6202e;
        c0865t7.f12277f = ji3Var;
        map.put("AES128_CTR_HMAC_SHA256_RAW", c0865t7.m7429A());
        map.put("AES256_CTR_HMAC_SHA256", hk3.f5025f);
        C0865t7 c0865t8 = new C0865t7(8);
        c0865t8.m7439v(32);
        c0865t8.m7441x(32);
        c0865t8.m7443z(32);
        c0865t8.m7442y(16);
        c0865t8.f12276e = ii3Var;
        c0865t8.f12277f = ji3Var;
        map.put("AES256_CTR_HMAC_SHA256_RAW", c0865t8.m7429A());
        mo3Var.m5394b(Collections.unmodifiableMap(map));
        lo3 lo3Var = lo3.f7379b;
        lo3Var.m5114a(hi3.f4997c, ki3.class);
        ko3 ko3Var = ko3.f6873b;
        ko3Var.m4844b(ki3.class, hi3.f4998d);
        xn3 xn3Var = xn3.f14524d;
        xn3Var.m8619c(hi3.f4996b, i, true);
        int i2 = ri3.f11562e;
        if (!xk1.m8579O(i2)) {
            xv2.m8669l("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        oo3Var.m6279e(v41.f13150m);
        oo3Var.m6278d(v41.f13151n);
        oo3Var.m6277c(v41.f13152o);
        oo3Var.m6276b(v41.f13153p);
        no3Var.m5663b(ri3.f11558a);
        HashMap map2 = new HashMap();
        map2.put("AES128_GCM", hk3.f5020a);
        ya3 ya3Var = new ya3(7);
        ya3Var.m8778a();
        ya3Var.m8781d(16);
        ya3Var.m8782e();
        mg3 mg3Var = mg3.f7779p;
        ya3Var.f14819e = mg3Var;
        map2.put("AES128_GCM_RAW", ya3Var.m8786i());
        map2.put("AES256_GCM", hk3.f5021b);
        ya3 ya3Var2 = new ya3(7);
        ya3Var2.m8778a();
        ya3Var2.m8781d(32);
        ya3Var2.m8782e();
        ya3Var2.f14819e = mg3Var;
        map2.put("AES256_GCM_RAW", ya3Var2.m8786i());
        mo3Var.m5394b(Collections.unmodifiableMap(map2));
        lo3Var.m5114a(ri3.f11560c, si3.class);
        ko3Var.m4844b(si3.class, ri3.f11561d);
        xn3Var.m8619c(ri3.f11559b, i2, true);
        if (il3.m4154a()) {
            return;
        }
        xo3 xo3Var = oi3.f9045a;
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Registering AES EAX is not supported in FIPS mode");
            return;
        }
        oo3Var.m6279e(dy0.f3242k);
        oo3Var.m6278d(dy0.f3243l);
        oo3Var.m6277c(dy0.f3244m);
        oo3Var.m6276b(dy0.f3245n);
        no3Var.m5663b(oi3.f9045a);
        HashMap map3 = new HashMap();
        map3.put("AES128_EAX", hk3.f5022c);
        ya3 ya3Var3 = new ya3(6);
        ya3Var3.m8779b(16);
        ya3Var3.m8781d(16);
        ya3Var3.m8782e();
        gf3 gf3Var = gf3.f4478n;
        ya3Var3.f14819e = gf3Var;
        map3.put("AES128_EAX_RAW", ya3Var3.m8785h());
        map3.put("AES256_EAX", hk3.f5023d);
        ya3 ya3Var4 = new ya3(6);
        ya3Var4.m8779b(16);
        ya3Var4.m8781d(32);
        ya3Var4.m8782e();
        ya3Var4.f14819e = gf3Var;
        map3.put("AES256_EAX_RAW", ya3Var4.m8785h());
        mo3Var.m5394b(Collections.unmodifiableMap(map3));
        ko3Var.m4844b(pi3.class, oi3.f9047c);
        xn3Var.m8618b(oi3.f9046b, true);
        xo3 xo3Var2 = xi3.f14442a;
        ii3 ii3Var2 = ii3.f5592p;
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Registering AES GCM SIV is not supported in FIPS mode");
            return;
        }
        oo3Var.m6279e(k61.f6631w);
        oo3Var.m6278d(k61.f6632x);
        oo3Var.m6277c(k61.f6633y);
        oo3Var.m6276b(k61.f6634z);
        HashMap map4 = new HashMap();
        ii3 ii3Var3 = ii3.f5590n;
        map4.put("AES128_GCM_SIV", new cj3(16, ii3Var3));
        map4.put("AES128_GCM_SIV_RAW", new cj3(16, ii3Var2));
        map4.put("AES256_GCM_SIV", new cj3(32, ii3Var3));
        map4.put("AES256_GCM_SIV_RAW", new cj3(32, ii3Var2));
        mo3Var.m5394b(Collections.unmodifiableMap(map4));
        lo3Var.m5114a(xi3.f14444c, cj3.class);
        ko3Var.m4844b(cj3.class, xi3.f14443b);
        no3Var.m5663b(xi3.f14442a);
        xn3Var.m8618b(xi3.f14445d, true);
        xo3 xo3Var3 = fj3.f4008a;
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Registering ChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        oo3Var.m6279e(mb1.f7701f);
        oo3Var.m6278d(mb1.f7702g);
        oo3Var.m6277c(mb1.f7703h);
        oo3Var.m6276b(mb1.f7704i);
        no3Var.m5663b(fj3.f4008a);
        ko3Var.m4844b(hj3.class, fj3.f4009b);
        HashMap map5 = new HashMap();
        map5.put("CHACHA20_POLY1305", new hj3(ji3.f6203f));
        map5.put("CHACHA20_POLY1305_RAW", new hj3(ji3.f6205h));
        mo3Var.m5394b(Collections.unmodifiableMap(map5));
        xn3Var.m8618b(fj3.f4010c, true);
        xo3 xo3Var4 = kj3.f6809a;
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Registering KMS AEAD is not supported in FIPS mode");
            return;
        }
        oo3Var.m6279e(yx0.f15148f);
        oo3Var.m6278d(yx0.f15149g);
        oo3Var.m6277c(yx0.f15150h);
        oo3Var.m6276b(yx0.f15151i);
        no3Var.m5663b(kj3.f6809a);
        ko3Var.m4844b(qj3.class, kj3.f6811c);
        xn3Var.m8618b(kj3.f6810b, true);
        do3 do3Var = nj3.f8508a;
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Registering KMS Envelope AEAD is not supported in FIPS mode");
            return;
        }
        oo3Var.m6279e(zx0.f15763f);
        oo3Var.m6278d(zx0.f15764g);
        oo3Var.m6277c(zx0.f15765h);
        oo3Var.m6276b(zx0.f15766i);
        ko3Var.m4844b(vj3.class, nj3.f8509b);
        no3Var.m5663b(nj3.f8510c);
        xn3Var.m8618b(nj3.f8508a, true);
        xo3 xo3Var5 = ok3.f9116a;
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Registering XChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        oo3Var.m6279e(gf2.f4469m);
        oo3Var.m6278d(gf2.f4470n);
        oo3Var.m6277c(gf2.f4471o);
        oo3Var.m6276b(gf2.f4472p);
        no3Var.m5663b(ok3.f9116a);
        HashMap map6 = new HashMap();
        map6.put("XCHACHA20_POLY1305", new pk3(gf3.f4481q));
        map6.put("XCHACHA20_POLY1305_RAW", new pk3(gf3.f4483s));
        mo3Var.m5394b(Collections.unmodifiableMap(map6));
        ko3Var.m4844b(pk3.class, ok3.f9119d);
        lo3Var.m5114a(ok3.f9118c, pk3.class);
        xn3Var.m8618b(ok3.f9117b, true);
        oo3Var.m6279e(xk1.f14469e);
        oo3Var.m6278d(xk1.f14470f);
        oo3Var.m6277c(xk1.f14471g);
        oo3Var.m6276b(xk1.f14472h);
        HashMap map7 = new HashMap();
        map7.put("XAES_256_GCM_192_BIT_NONCE", hk3.f5026g);
        map7.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", hk3.f5027h);
        map7.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", hk3.f5028i);
        map7.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", hk3.f5029j);
        mo3Var.m5394b(Collections.unmodifiableMap(map7));
        no3Var.m5663b(ay0.f1045f);
        ko3Var.m4844b(lk3.class, ay0.f1044e);
    }
}
