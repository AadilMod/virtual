package p000;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class wp3 {
    static {
        int i = w93.zza;
        try {
            m8303a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m8303a() throws GeneralSecurityException {
        no3 no3Var = no3.f8608b;
        no3Var.m5664c(ei3.f3516k);
        no3Var.m5663b(ei3.f3517l);
        no3Var.m5664c(ei3.f3515j);
        int i = tp3.f12494f;
        if (!xk1.m8579O(i)) {
            xv2.m8669l("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        p53 p53Var = aq3.f936a;
        oo3 oo3Var = oo3.f9890b;
        oo3Var.m6279e(aq3.f937b);
        oo3Var.m6278d(aq3.f938c);
        oo3Var.m6277c(aq3.f939d);
        oo3Var.m6276b(aq3.f940e);
        no3Var.m5663b(tp3.f12489a);
        no3Var.m5663b(tp3.f12490b);
        mo3 mo3Var = mo3.f7958b;
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", xp3.f14557a);
        ya3 ya3Var = new ya3(10);
        ya3Var.m8781d(32);
        ya3Var.m8783f(16);
        ji3 ji3Var = ji3.f6214q;
        ya3Var.f14819e = ji3Var;
        up3 up3Var = up3.f12918d;
        ya3Var.f14818d = up3Var;
        map.put("HMAC_SHA256_128BITTAG_RAW", ya3Var.m8788k());
        ya3 ya3Var2 = new ya3(10);
        ya3Var2.m8781d(32);
        ya3Var2.m8783f(32);
        ji3 ji3Var2 = ji3.f6211n;
        ya3Var2.f14819e = ji3Var2;
        ya3Var2.f14818d = up3Var;
        map.put("HMAC_SHA256_256BITTAG", ya3Var2.m8788k());
        ya3 ya3Var3 = new ya3(10);
        ya3Var3.m8781d(32);
        ya3Var3.m8783f(32);
        ya3Var3.f14819e = ji3Var;
        ya3Var3.f14818d = up3Var;
        map.put("HMAC_SHA256_256BITTAG_RAW", ya3Var3.m8788k());
        ya3 ya3Var4 = new ya3(10);
        ya3Var4.m8781d(64);
        ya3Var4.m8783f(16);
        ya3Var4.f14819e = ji3Var2;
        up3 up3Var2 = up3.f12920f;
        ya3Var4.f14818d = up3Var2;
        map.put("HMAC_SHA512_128BITTAG", ya3Var4.m8788k());
        ya3 ya3Var5 = new ya3(10);
        ya3Var5.m8781d(64);
        ya3Var5.m8783f(16);
        ya3Var5.f14819e = ji3Var;
        ya3Var5.f14818d = up3Var2;
        map.put("HMAC_SHA512_128BITTAG_RAW", ya3Var5.m8788k());
        ya3 ya3Var6 = new ya3(10);
        ya3Var6.m8781d(64);
        ya3Var6.m8783f(32);
        ya3Var6.f14819e = ji3Var2;
        ya3Var6.f14818d = up3Var2;
        map.put("HMAC_SHA512_256BITTAG", ya3Var6.m8788k());
        ya3 ya3Var7 = new ya3(10);
        ya3Var7.m8781d(64);
        ya3Var7.m8783f(32);
        ya3Var7.f14819e = ji3Var;
        ya3Var7.f14818d = up3Var2;
        map.put("HMAC_SHA512_256BITTAG_RAW", ya3Var7.m8788k());
        map.put("HMAC_SHA512_512BITTAG", xp3.f14558b);
        ya3 ya3Var8 = new ya3(10);
        ya3Var8.m8781d(64);
        ya3Var8.m8783f(64);
        ya3Var8.f14819e = ji3Var;
        ya3Var8.f14818d = up3Var2;
        map.put("HMAC_SHA512_512BITTAG_RAW", ya3Var8.m8788k());
        mo3Var.m5394b(Collections.unmodifiableMap(map));
        ko3 ko3Var = ko3.f6873b;
        ko3Var.m4844b(vp3.class, tp3.f12493e);
        lo3.f7379b.m5114a(tp3.f12492d, vp3.class);
        xn3 xn3Var = xn3.f14524d;
        xn3Var.m8619c(tp3.f12491c, i, true);
        if (il3.m4154a()) {
            return;
        }
        eh3 eh3Var = lp3.f7404a;
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Registering AES CMAC is not supported in FIPS mode");
            return;
        }
        oo3Var.m6279e(AbstractC0694on.f9872l);
        oo3Var.m6278d(AbstractC0694on.f9873m);
        oo3Var.m6277c(AbstractC0694on.f9874n);
        oo3Var.m6276b(AbstractC0694on.f9875o);
        ko3Var.m4844b(mp3.class, lp3.f7404a);
        no3Var.m5663b(lp3.f7405b);
        no3Var.m5663b(lp3.f7406c);
        HashMap map2 = new HashMap();
        mp3 mp3Var = xp3.f14559c;
        map2.put("AES_CMAC", mp3Var);
        map2.put("AES256_CMAC", mp3Var);
        za3 za3Var = new za3(13);
        za3Var.m9099a(32);
        za3Var.m9100c(16);
        za3Var.f15364d = ii3.f5601y;
        map2.put("AES256_CMAC_RAW", za3Var.m9107k());
        mo3Var.m5394b(Collections.unmodifiableMap(map2));
        xn3Var.m8618b(lp3.f7407d, true);
    }
}
