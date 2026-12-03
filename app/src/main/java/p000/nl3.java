package p000;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class nl3 {
    static {
        int i = w93.zza;
        try {
            m5646a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5646a() throws GeneralSecurityException {
        no3 no3Var = no3.f8608b;
        no3Var.m5664c(ei3.f3509d);
        no3Var.m5663b(ei3.f3510e);
        if (il3.m4154a()) {
            return;
        }
        xo3 xo3Var = ll3.f7336a;
        mg3 mg3Var = mg3.f7788y;
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Registering AES SIV is not supported in FIPS mode");
            return;
        }
        so3 so3Var = pl3.f10374a;
        oo3 oo3Var = oo3.f9890b;
        oo3Var.m6279e(pl3.f10374a);
        oo3Var.m6278d(pl3.f10375b);
        oo3Var.m6277c(pl3.f10376c);
        oo3Var.m6276b(pl3.f10377d);
        no3Var.m5663b(ll3.f7336a);
        mo3 mo3Var = mo3.f7958b;
        HashMap map = new HashMap();
        map.put("AES256_SIV", ol3.f9847a);
        map.put("AES256_SIV_RAW", new ml3(64, mg3Var));
        mo3Var.m5394b(Collections.unmodifiableMap(map));
        lo3.f7379b.m5114a(ll3.f7338c, ml3.class);
        ko3.f6873b.m4844b(ml3.class, ll3.f7339d);
        xn3.f14524d.m8618b(ll3.f7337b, true);
    }
}
