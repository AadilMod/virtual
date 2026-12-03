package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tk3 implements bo3, ro3, yo3, zn3, to3, np3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12438a;

    public /* synthetic */ tk3(int i) {
        this.f12438a = i;
    }

    /* JADX INFO: renamed from: a */
    public static tk3 m7551a(kp3 kp3Var, Provider provider) throws GeneralSecurityException {
        tk3 tk3Var = new tk3(16);
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Cannot use AES-CMAC in FIPS-mode.");
            return null;
        }
        try {
            Mac.getInstance("AESCMAC", provider);
            kp3Var.f6899k.m7231b();
            new SecretKeySpec(((sa3) kp3Var.f6898j.f15249a).m7231b(), "AES");
            return tk3Var;
        } catch (NoSuchAlgorithmException e) {
            throw new GeneralSecurityException("AES-CMAC not available.", e);
        }
    }

    @Override // p000.ro3
    /* JADX INFO: renamed from: b */
    public hg3 mo2721b(za3 za3Var) throws GeneralSecurityException {
        switch (this.f12438a) {
            case 3:
                return xk1.m8582R(za3Var);
            case 4:
                return gf2.m3349P(za3Var);
            case 11:
                return tm3.m7569b(za3Var);
            default:
                String str = (String) za3Var.f15363c;
                if (!str.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    pt1.m6581o("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
                    return null;
                }
                try {
                    hd3 hd3Var = (hd3) za3Var.f15362b;
                    md3 md3Var = md3.f7734a;
                    int i = dd3.f2952a;
                    os3 os3VarM6337y = os3.m6337y(hd3Var, md3.f7734a);
                    if (os3VarM6337y.m6339v() != 0) {
                        throw new GeneralSecurityException(hl0.m3740e(os3VarM6337y.m6339v(), "Parsing HmacParameters failed: unknown Version "));
                    }
                    ya3 ya3Var = new ya3(10);
                    ya3Var.m8781d(os3VarM6337y.m6338u());
                    ya3Var.m8783f(os3VarM6337y.m6340z().m3991u());
                    ya3Var.f14818d = (up3) aq3.f936a.m6421c(os3VarM6337y.m6340z().m3992v());
                    ya3Var.f14819e = aq3.m607b((pg3) za3Var.f15364d);
                    return ya3Var.m8788k();
                } catch (vd3 e) {
                    throw new GeneralSecurityException("Parsing HmacParameters failed: ", e);
                }
        }
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public Object mo1127c(ye3 ye3Var) throws GeneralSecurityException {
        switch (this.f12438a) {
            case 5:
                ry0 ry0Var = ((fo3) ye3Var).f4083i;
                if (((mg3) ry0Var.f11744d) != mg3.f7773d) {
                    mg3 mg3Var = mg3.f7774e;
                }
                pg3 pg3Var = (pg3) ry0Var.f11745e;
                f40.m2932h0(pg3Var);
                f40.m2914U(pg3Var, (Integer) ry0Var.f11746f).m7231b();
                return new ql3();
            case 9:
                return ka3.m4706b((yl3) ye3Var);
            case 10:
                ry0 ry0Var2 = ((fo3) ye3Var).f4083i;
                if (((mg3) ry0Var2.f11744d) != mg3.f7773d) {
                    mg3 mg3Var2 = mg3.f7774e;
                }
                return new en3((cf3) xn3.f14524d.m8617a(cf3.class, (String) ry0Var2.f11742b).m2339a((hd3) ry0Var2.f11743c), f40.m2914U((pg3) ry0Var2.f11745e, (Integer) ry0Var2.f11746f).m7231b());
            default:
                kp3 kp3Var = (kp3) ye3Var;
                if (kp3Var.f6897i.f7968a == 32) {
                    return new ra3(kp3Var);
                }
                xv2.m8669l("AesCmacKey size wrong, must be 32 bytes");
                return null;
        }
    }

    @Override // p000.zn3
    /* JADX INFO: renamed from: f */
    public ye3 mo2256f(ry0 ry0Var) throws GeneralSecurityException {
        switch (this.f12438a) {
            case 6:
                if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
                    pt1.m6581o("Wrong type URL in call to AesSivParameters.parseParameters");
                    return null;
                }
                try {
                    hd3 hd3Var = (hd3) ry0Var.f11743c;
                    md3 md3Var = md3.f7734a;
                    int i = dd3.f2952a;
                    or3 or3VarM6298w = or3.m6298w(hd3Var, md3.f7734a);
                    if (or3VarM6298w.m6300u() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    int iMo2674q = or3VarM6298w.m6301x().mo2674q();
                    if (iMo2674q != 32 && iMo2674q != 48 && iMo2674q != 64) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(iMo2674q)));
                    }
                    ml3 ml3Var = new ml3(iMo2674q, pl3.m6505c((pg3) ry0Var.f11745e));
                    za3 za3Var = new za3(10, false);
                    za3Var.f15362b = ml3Var;
                    za3Var.f15363c = new z42(sa3.m7230a(or3VarM6298w.m6301x().m3687B()));
                    za3Var.f15364d = (Integer) ry0Var.f11746f;
                    return za3Var.m9105i();
                } catch (vd3 unused) {
                    xv2.m8669l("Parsing AesSivKey failed");
                    return null;
                }
            default:
                return tm3.m7570c(ry0Var);
        }
    }

    @Override // p000.to3
    /* JADX INFO: renamed from: k */
    public za3 mo2724k(hg3 hg3Var) throws GeneralSecurityException {
        switch (this.f12438a) {
            case 7:
                return on3.m6262b((dm3) hg3Var);
            default:
                mp3 mp3Var = (mp3) hg3Var;
                pg3 pg3VarM6232A = AbstractC0694on.m6232A(mp3Var.f7970c);
                iq3 iq3VarM4568v = jq3.m4568v();
                kq3 kq3VarM5136v = lq3.m5136v();
                int i = mp3Var.f7969b;
                kq3VarM5136v.m5854c();
                ((lq3) kq3VarM5136v.f8956b).zzd = i;
                lq3 lq3Var = (lq3) kq3VarM5136v.m5853b();
                iq3VarM4568v.m5854c();
                jq3.m4571z((jq3) iq3VarM4568v.f8956b, lq3Var);
                int i2 = mp3Var.f7968a;
                iq3VarM4568v.m5854c();
                ((jq3) iq3VarM4568v.f8956b).zze = i2;
                return za3.m9098b("type.googleapis.com/google.crypto.tink.AesCmacKey", ((jq3) iq3VarM4568v.m5853b()).m1022d(), pg3VarM6232A);
        }
    }

    @Override // p000.bo3, p000.yo3
    /* JADX INFO: renamed from: c */
    public ry0 mo1127c(ye3 ye3Var) {
        switch (this.f12438a) {
            case 0:
                return v41.m7900y((qi3) ye3Var);
            case 1:
                return k61.m4685x((ti3) ye3Var);
            case 2:
                return mb1.m5287E((dj3) ye3Var);
            case 8:
                return on3.m6261a((em3) ye3Var);
            default:
                ry0 ry0Var = ((fo3) ye3Var).f4083i;
                Object obj = ry0Var.f11744d;
                return ry0Var;
        }
    }
}
