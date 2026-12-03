package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sk3 implements ro3, to3, yo3, bo3, zn3, ep3, hn3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12037a;

    public /* synthetic */ sk3(int i) {
        this.f12037a = i;
    }

    @Override // p000.hn3
    /* JADX INFO: renamed from: a */
    public byte[] mo3796a(byte[] bArr, byte[] bArr2) {
        return xx0.m8694x(bArr, bArr2);
    }

    @Override // p000.ro3
    /* JADX INFO: renamed from: b */
    public hg3 mo2721b(za3 za3Var) {
        switch (this.f12037a) {
            case 0:
                return v41.m7880F(za3Var);
            case 1:
                return k61.m4656D(za3Var);
            default:
                return mb1.m5294L(za3Var);
        }
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public Object mo1127c(ye3 ye3Var) throws GeneralSecurityException {
        switch (this.f12037a) {
            case 5:
                jl3 jl3Var = (jl3) ye3Var;
                ll3.m5102a(jl3Var.f6252i);
                return new ja3(((sa3) jl3Var.f6253j.f15249a).m7231b(), jl3Var.f6254k);
            case 10:
                return an3.m302a((fm3) ye3Var);
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                kp3 kp3Var = (kp3) ye3Var;
                if (kp3Var.f6897i.f7968a != 32) {
                    xv2.m8669l("AesCmacKey size wrong, must be 32 bytes");
                    return null;
                }
                if (!xk1.m8579O(1)) {
                    xv2.m8669l("Cannot use AES-CMAC in FIPS-mode.");
                    return null;
                }
                Provider providerM8829H = ye3.m8829H();
                if (providerM8829H != null) {
                    try {
                        return tk3.m7551a(kp3Var, providerM8829H);
                    } catch (GeneralSecurityException unused) {
                    }
                }
                return new uk3(16);
            default:
                ry0 ry0Var = ((fo3) ye3Var).f4083i;
                if (((mg3) ry0Var.f11744d) != mg3.f7773d) {
                    mg3 mg3Var = mg3.f7774e;
                }
                pg3 pg3Var = (pg3) ry0Var.f11745e;
                f40.m2932h0(pg3Var);
                f40.m2914U(pg3Var, (Integer) ry0Var.f11746f).m7231b();
                return new bq3();
        }
    }

    /* JADX INFO: renamed from: d */
    public Object m7314d() throws GeneralSecurityException {
        Set set = xl3.f14489g;
        HashSet hashSet = new HashSet();
        ya3 ya3Var = new ya3(7);
        ya3Var.m8778a();
        ya3Var.m8781d(16);
        ya3Var.m8782e();
        mg3 mg3Var = mg3.f7779p;
        ya3Var.f14819e = mg3Var;
        hashSet.add(ya3Var.m8786i());
        ya3 ya3Var2 = new ya3(7);
        ya3Var2.m8778a();
        ya3Var2.m8781d(32);
        ya3Var2.m8782e();
        ya3Var2.f14819e = mg3Var;
        hashSet.add(ya3Var2.m8786i());
        C0865t7 c0865t7 = new C0865t7(8);
        c0865t7.m7439v(16);
        c0865t7.m7441x(32);
        c0865t7.m7443z(16);
        c0865t7.m7442y(16);
        ii3 ii3Var = ii3.f5587e;
        c0865t7.f12276e = ii3Var;
        ji3 ji3Var = ji3.f6202e;
        c0865t7.f12277f = ji3Var;
        hashSet.add(c0865t7.m7429A());
        C0865t7 c0865t8 = new C0865t7(8);
        c0865t8.m7439v(32);
        c0865t8.m7441x(32);
        c0865t8.m7443z(32);
        c0865t8.m7442y(16);
        c0865t8.f12276e = ii3Var;
        c0865t8.f12277f = ji3Var;
        hashSet.add(c0865t8.m7429A());
        hashSet.add(new pk3(gf3.f4483s));
        hashSet.add(new ml3(64, mg3.f7788y));
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // p000.zn3
    /* JADX INFO: renamed from: f */
    public ye3 mo2256f(ry0 ry0Var) throws GeneralSecurityException {
        switch (this.f12037a) {
            case 8:
                return on3.m6265e(ry0Var);
            default:
                if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    pt1.m6581o("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
                    return null;
                }
                try {
                    hd3 hd3Var = (hd3) ry0Var.f11743c;
                    md3 md3Var = md3.f7734a;
                    int i = dd3.f2952a;
                    hq3 hq3VarM3827w = hq3.m3827w(hd3Var, md3.f7734a);
                    if (hq3VarM3827w.m3829u() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    za3 za3Var = new za3(13);
                    za3Var.m9099a(hq3VarM3827w.m3831y().mo2674q());
                    za3Var.m9100c(hq3VarM3827w.m3830x().m5139u());
                    za3Var.f15364d = AbstractC0694on.m6234C((pg3) ry0Var.f11745e);
                    mp3 mp3VarM9107k = za3Var.m9107k();
                    za3 za3Var2 = new za3(12, false);
                    za3Var2.f15362b = mp3VarM9107k;
                    za3Var2.f15363c = new z42(sa3.m7230a(hq3VarM3827w.m3831y().m3687B()));
                    za3Var2.f15364d = (Integer) ry0Var.f11746f;
                    return za3Var2.m9106j();
                } catch (IllegalArgumentException | vd3 unused) {
                    xv2.m8669l("Parsing AesCmacKey failed");
                    return null;
                }
        }
    }

    @Override // p000.ep3
    /* JADX INFO: renamed from: h */
    public Object mo2787h(sy2 sy2Var, bp3 bp3Var) throws GeneralSecurityException {
        if (!jp3.m4562a(sy2Var)) {
            xv2.m8669l("keyset doesn't contain a valid primary key");
            return null;
        }
        sy2Var.m7397y();
        return new an3();
    }

    @Override // p000.to3
    /* JADX INFO: renamed from: k */
    public za3 mo2724k(hg3 hg3Var) {
        switch (this.f12037a) {
            case 3:
                return xk1.m8580P((lk3) hg3Var);
            case 4:
                return gf2.m3346M((pk3) hg3Var);
            case 11:
                xl3 xl3Var = (xl3) hg3Var;
                pg3 pg3VarM7573f = tm3.m7573f(xl3Var.f14493d);
                xr3 xr3VarM8936u = yr3.m8936u();
                as3 as3VarM7575h = tm3.m7575h(xl3Var);
                xr3VarM8936u.m5854c();
                yr3.m8938x((yr3) xr3VarM8936u.f8956b, as3VarM7575h);
                return za3.m9098b("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", ((yr3) xr3VarM8936u.m5853b()).m1022d(), pg3VarM7573f);
            default:
                vp3 vp3Var = (vp3) hg3Var;
                pg3 pg3VarM606a = aq3.m606a(vp3Var.f13497c);
                ns3 ns3VarM6335w = os3.m6335w();
                ps3 ps3VarM3987w = i83.m3987w();
                int i = vp3Var.f13496b;
                ps3VarM3987w.m5854c();
                ((i83) ps3VarM3987w.f8956b).zze = i;
                ks3 ks3Var = (ks3) aq3.f936a.m6420b(vp3Var.f13498d);
                ps3VarM3987w.m5854c();
                i83.m3989y((i83) ps3VarM3987w.f8956b, ks3Var);
                i83 i83Var = (i83) ps3VarM3987w.m5853b();
                ns3VarM6335w.m5854c();
                os3.m6334B((os3) ns3VarM6335w.f8956b, i83Var);
                int i2 = vp3Var.f13495a;
                ns3VarM6335w.m5854c();
                ((os3) ns3VarM6335w.f8956b).zzf = i2;
                return za3.m9098b("type.googleapis.com/google.crypto.tink.HmacKey", ((os3) ns3VarM6335w.m5853b()).m1022d(), pg3VarM606a);
        }
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public ry0 mo1127c(ye3 ye3Var) throws GeneralSecurityException {
        switch (this.f12037a) {
            case 6:
                jl3 jl3Var = (jl3) ye3Var;
                nr3 nr3VarM6297v = or3.m6297v();
                byte[] bArrM7231b = ((sa3) jl3Var.f6253j.f15249a).m7231b();
                gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
                nr3VarM6297v.m5854c();
                or3.m6299y((or3) nr3VarM6297v.f8956b, gd3VarM3685y);
                gd3 gd3VarM1022d = ((or3) nr3VarM6297v.m5853b()).m1022d();
                mg3 mg3Var = mg3.f7773d;
                mg3 mg3Var2 = jl3Var.f6252i.f7904b;
                Map map = pl3.f10378e;
                if (map.containsKey(mg3Var2)) {
                    return ry0.m7144j("type.googleapis.com/google.crypto.tink.AesSivKey", gd3VarM1022d, mg3Var, (pg3) map.get(mg3Var2), jl3Var.f6255l);
                }
                throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(mg3Var2)));
            default:
                return tm3.m7568a((yl3) ye3Var);
        }
    }
}
