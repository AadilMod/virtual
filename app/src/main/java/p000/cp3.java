package p000;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class cp3 implements rg3 {

    /* JADX INFO: renamed from: a */
    public final Map f2526a;

    /* JADX INFO: renamed from: b */
    public final Map f2527b;

    /* JADX INFO: renamed from: c */
    public final Map f2528c;

    /* JADX INFO: renamed from: d */
    public final Map f2529d;

    public cp3(HashMap map, HashMap map2, HashMap map3, HashMap map4) {
        this.f2526a = li2.m5076q(map);
        this.f2527b = li2.m5076q(map2);
        this.f2528c = li2.m5076q(map3);
        this.f2529d = li2.m5076q(map4);
    }

    @Override // p000.rg3
    /* JADX INFO: renamed from: f */
    public final ye3 mo1790f(ry0 ry0Var) throws GeneralSecurityException {
        String str = (String) ry0Var.f11742b;
        lh3 lh3Var = (lh3) this.f2528c.get(str);
        if (lh3Var == null) {
            throw new GeneralSecurityException(hl0.m3742g("No Key Parser for requested key type ", str, " available"));
        }
        switch (lh3Var.f7273a) {
            case 0:
                return dy0.m2445D(ry0Var);
            case 1:
                return mb1.m5292J(ry0Var);
            case 2:
                return gf2.m3348O(ry0Var);
            case 3:
                return v41.m7878D(ry0Var);
            case 4:
                return xk1.m8581Q(ry0Var);
            case 5:
                return cy0.m2069K(ry0Var);
            case 6:
                return k61.m4654B(ry0Var);
            case 7:
                return tm3.m7570c(ry0Var);
            case 8:
                return tm3.m7571d(ry0Var);
            case 9:
                return on3.m6264d(ry0Var);
            default:
                return on3.m6265e(ry0Var);
        }
    }

    @Override // p000.rg3
    /* JADX INFO: renamed from: g */
    public final ry0 mo1791g(ye3 ye3Var) throws GeneralSecurityException {
        Class<?> cls = ye3Var.getClass();
        hh3 hh3Var = (hh3) this.f2526a.get(cls);
        if (hh3Var == null) {
            throw new GeneralSecurityException(hl0.m3742g("No Key serializer for ", String.valueOf(cls), " available"));
        }
        switch (hh3Var.f4989a) {
            case 0:
                return dy0.m2473z((ni3) ye3Var);
            case 1:
                return mb1.m5287E((dj3) ye3Var);
            case 2:
                return gf2.m3345L((mk3) ye3Var);
            case 3:
                return xk1.m8577M((ik3) ye3Var);
            case 4:
                return cy0.m2065G((fi3) ye3Var);
            case 5:
                return v41.m7900y((qi3) ye3Var);
            case 6:
                return k61.m4685x((ti3) ye3Var);
            case 7:
                return tm3.m7568a((yl3) ye3Var);
            case 8:
                zl3 zl3Var = (zl3) ye3Var;
                return ry0.m7144j("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", tm3.m7576i(zl3Var).m1022d(), mg3.f7775f, tm3.m7573f(zl3Var.f15601i.f14493d), zl3Var.f15605m);
            case 9:
                return on3.m6261a((em3) ye3Var);
            default:
                fm3 fm3Var = (fm3) ye3Var;
                return ry0.m7144j("type.googleapis.com/google.crypto.tink.HpkePublicKey", on3.m6269i(fm3Var).m1022d(), mg3.f7775f, on3.m6266f(fm3Var.f4057i.f3048d), fm3Var.f4060l);
        }
    }

    @Override // p000.rg3
    /* JADX INFO: renamed from: h */
    public final za3 mo1792h(hg3 hg3Var) throws GeneralSecurityException {
        Class<?> cls = hg3Var.getClass();
        jh3 jh3Var = (jh3) this.f2527b.get(cls);
        if (jh3Var == null) {
            throw new GeneralSecurityException(hl0.m3742g("No Key Format serializer for ", String.valueOf(cls), " available"));
        }
        switch (jh3Var.f6187a) {
            case 0:
                return dy0.m2443B((pi3) hg3Var);
            case 1:
                return v41.m7876B((si3) hg3Var);
            case 2:
                return za3.m9098b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", tr3.m7589u().m1022d(), mb1.m5295M(((hj3) hg3Var).f5013a));
            case 3:
                return gf2.m3346M((pk3) hg3Var);
            case 4:
                return xk1.m8580P((lk3) hg3Var);
            case 5:
                return cy0.m2068J((ki3) hg3Var);
            case 6:
                return k61.m4653A((cj3) hg3Var);
            case 7:
                xl3 xl3Var = (xl3) hg3Var;
                za3 za3Var = tm3.f12446a;
                pg3 pg3VarM7573f = tm3.m7573f(xl3Var.f14493d);
                xr3 xr3VarM8936u = yr3.m8936u();
                as3 as3VarM7575h = tm3.m7575h(xl3Var);
                xr3VarM8936u.m5854c();
                yr3.m8938x((yr3) xr3VarM8936u.f8956b, as3VarM7575h);
                return za3.m9098b("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", ((yr3) xr3VarM8936u.m5853b()).m1022d(), pg3VarM7573f);
            case 8:
                return on3.m6262b((dm3) hg3Var);
            case 9:
                return gf2.m3346M((pk3) hg3Var);
            case 10:
                return pl3.m6503a((ml3) hg3Var);
            case 11:
                return v41.m7876B((si3) hg3Var);
            default:
                return cy0.m2068J((ki3) hg3Var);
        }
    }

    @Override // p000.rg3
    /* JADX INFO: renamed from: i */
    public final hg3 mo1793i(za3 za3Var) throws GeneralSecurityException {
        String str = (String) za3Var.f15363c;
        mh3 mh3Var = (mh3) this.f2529d.get(str);
        if (mh3Var == null) {
            throw new GeneralSecurityException(hl0.m3742g("No Parameters Parser for requested key type ", str, " available"));
        }
        switch (mh3Var.f7812a) {
            case 0:
                return dy0.m2447F(za3Var);
            case 1:
                return mb1.m5294L(za3Var);
            case 2:
                return gf2.m3349P(za3Var);
            case 3:
                return xk1.m8582R(za3Var);
            case 4:
                return cy0.m2070L(za3Var);
            case 5:
                return v41.m7880F(za3Var);
            case 6:
                return k61.m4656D(za3Var);
            case 7:
                return on3.m6263c(za3Var);
            case 8:
                return tm3.m7569b(za3Var);
            case 9:
                return gf2.m3349P(za3Var);
            case 10:
                return pl3.m6504b(za3Var);
            case 11:
                return v41.m7880F(za3Var);
            default:
                return cy0.m2070L(za3Var);
        }
    }
}
