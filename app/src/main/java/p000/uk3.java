package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uk3 implements zn3, bo3, to3, yo3, ro3, np3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12851a;

    public /* synthetic */ uk3(int i) {
        this.f12851a = i;
    }

    @Override // p000.ro3
    /* JADX INFO: renamed from: b */
    public hg3 mo2721b(za3 za3Var) throws GeneralSecurityException {
        switch (this.f12851a) {
            case 7:
                return on3.m6263c(za3Var);
            default:
                String str = (String) za3Var.f15363c;
                if (!str.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    pt1.m6581o("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
                    return null;
                }
                try {
                    hd3 hd3Var = (hd3) za3Var.f15362b;
                    md3 md3Var = md3.f7734a;
                    int i = dd3.f2952a;
                    jq3 jq3VarM4569w = jq3.m4569w(hd3Var, md3.f7734a);
                    za3 za3Var2 = new za3(13);
                    za3Var2.m9099a(jq3VarM4569w.m4572u());
                    za3Var2.m9100c(jq3VarM4569w.m4573x().m5139u());
                    za3Var2.f15364d = AbstractC0694on.m6234C((pg3) za3Var.f15364d);
                    return za3Var2.m9107k();
                } catch (vd3 e) {
                    throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e);
                }
        }
    }

    @Override // p000.bo3, p000.yo3
    /* JADX INFO: renamed from: c */
    public ry0 mo1127c(ye3 ye3Var) {
        switch (this.f12851a) {
            case 3:
                return xk1.m8577M((ik3) ye3Var);
            case 4:
                return gf2.m3345L((mk3) ye3Var);
            case 11:
                zl3 zl3Var = (zl3) ye3Var;
                return ry0.m7144j("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", tm3.m7576i(zl3Var).m1022d(), mg3.f7775f, tm3.m7573f(zl3Var.f15601i.f14493d), zl3Var.f15605m);
            default:
                op3 op3Var = (op3) ye3Var;
                ls3 ls3VarM5452v = ms3.m5452v();
                vp3 vp3Var = op3Var.f9908i;
                ps3 ps3VarM3987w = i83.m3987w();
                int i = vp3Var.f13496b;
                ps3VarM3987w.m5854c();
                ((i83) ps3VarM3987w.f8956b).zze = i;
                ks3 ks3Var = (ks3) aq3.f936a.m6420b(vp3Var.f13498d);
                ps3VarM3987w.m5854c();
                i83.m3989y((i83) ps3VarM3987w.f8956b, ks3Var);
                i83 i83Var = (i83) ps3VarM3987w.m5853b();
                ls3VarM5452v.m5854c();
                ms3.m5451B((ms3) ls3VarM5452v.f8956b, i83Var);
                byte[] bArrM7231b = ((sa3) op3Var.f9909j.f15249a).m7231b();
                gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
                ls3VarM5452v.m5854c();
                ms3.m5450A((ms3) ls3VarM5452v.f8956b, gd3VarM3685y);
                return ry0.m7144j("type.googleapis.com/google.crypto.tink.HmacKey", ((ms3) ls3VarM5452v.m5853b()).m1022d(), mg3.f7773d, aq3.m606a(op3Var.f9908i.f13497c), op3Var.f9911l);
        }
    }

    @Override // p000.zn3
    /* JADX INFO: renamed from: f */
    public ye3 mo2256f(ry0 ry0Var) {
        switch (this.f12851a) {
            case 0:
                return v41.m7878D(ry0Var);
            case 1:
                return k61.m4654B(ry0Var);
            case 2:
                return mb1.m5292J(ry0Var);
            default:
                return on3.m6264d(ry0Var);
        }
    }

    @Override // p000.to3
    /* JADX INFO: renamed from: k */
    public za3 mo2724k(hg3 hg3Var) {
        switch (this.f12851a) {
            case 5:
                return pl3.m6503a((ml3) hg3Var);
            default:
                return ((go3) hg3Var).f4615a;
        }
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public Object mo1127c(ye3 ye3Var) throws GeneralSecurityException {
        switch (this.f12851a) {
            case 6:
                return ka3.m4706b((yl3) ye3Var);
            case 7:
            case 8:
            case 11:
            default:
                rk3 rk3Var = new rk3(17);
                if (xk1.m8579O(2)) {
                    return rk3Var;
                }
                xv2.m8669l("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
                return null;
            case 9:
                return la3.m5004a((zl3) ye3Var);
            case 10:
                ry0 ry0Var = ((fo3) ye3Var).f4083i;
                if (((mg3) ry0Var.f11744d) != mg3.f7773d) {
                    mg3 mg3Var = mg3.f7774e;
                }
                f40.m2914U((pg3) ry0Var.f11745e, (Integer) ry0Var.f11746f).m7231b();
                return new an3();
            case 12:
                return zm3.m9229b((em3) ye3Var);
        }
    }
}
