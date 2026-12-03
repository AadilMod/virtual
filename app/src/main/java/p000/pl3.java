package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class pl3 {

    /* JADX INFO: renamed from: a */
    public static final so3 f10374a = new so3(ml3.class, new uk3(5));

    /* JADX INFO: renamed from: b */
    public static final qo3 f10375b = new qo3("type.googleapis.com/google.crypto.tink.AesSivKey", new rk3(6));

    /* JADX INFO: renamed from: c */
    public static final ao3 f10376c = new ao3(jl3.class, new sk3(6));

    /* JADX INFO: renamed from: d */
    public static final yn3 f10377d = new yn3("type.googleapis.com/google.crypto.tink.AesSivKey", new tk3(6));

    /* JADX INFO: renamed from: e */
    public static final Map f10378e;

    static {
        HashMap map = new HashMap();
        map.put(mg3.f7788y, pg3.f10319e);
        map.put(mg3.f7786w, pg3.f10317c);
        map.put(mg3.f7787x, pg3.f10320f);
        f10378e = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    public static za3 m6503a(ml3 ml3Var) throws GeneralSecurityException {
        mg3 mg3Var = ml3Var.f7904b;
        Map map = f10378e;
        if (!map.containsKey(mg3Var)) {
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(mg3Var)));
        }
        pg3 pg3Var = (pg3) map.get(mg3Var);
        pr3 pr3VarM6834w = qr3.m6834w();
        int i = ml3Var.f7903a;
        pr3VarM6834w.m5854c();
        ((qr3) pr3VarM6834w.f8956b).zzd = i;
        return za3.m9098b("type.googleapis.com/google.crypto.tink.AesSivKey", ((qr3) pr3VarM6834w.m5853b()).m1022d(), pg3Var);
    }

    /* JADX INFO: renamed from: b */
    public static ml3 m6504b(za3 za3Var) throws GeneralSecurityException {
        String str = (String) za3Var.f15363c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            pt1.m6581o("Wrong type URL in call to AesSivParameters.parseParameters: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) za3Var.f15362b;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            qr3 qr3VarM6835x = qr3.m6835x(hd3Var, md3.f7734a);
            if (qr3VarM6835x.m6838v() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            int iM6837u = qr3VarM6835x.m6837u();
            if (iM6837u == 32 || iM6837u == 48 || iM6837u == 64) {
                return new ml3(iM6837u, m6505c((pg3) za3Var.f15364d));
            }
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(iM6837u)));
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing AesSivParameters failed: ", e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static mg3 m6505c(pg3 pg3Var) throws GeneralSecurityException {
        if (pg3Var == pg3.f10319e) {
            return mg3.f7788y;
        }
        if (pg3Var == pg3.f10317c) {
            return mg3.f7786w;
        }
        if (pg3Var == pg3.f10320f || pg3Var == pg3.f10318d) {
            return mg3.f7787x;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
    }
}
