package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eh3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3503a;

    public /* synthetic */ eh3(int i) {
        this.f3503a = i;
    }

    /* JADX INFO: renamed from: a */
    public final ye3 m2728a(hg3 hg3Var, Integer num) throws GeneralSecurityException {
        int i = 7;
        int i2 = 8;
        int i3 = 9;
        boolean z = false;
        switch (this.f3503a) {
            case 0:
                pi3 pi3Var = (pi3) hg3Var;
                za3 za3Var = zh3.f15547a;
                if (!xk1.m8579O(1)) {
                    xv2.m8669l("Cannot use AES-EAX in FIPS-mode");
                    return null;
                }
                za3 za3Var2 = new za3(i, z);
                za3Var2.f15362b = pi3Var;
                za3Var2.f15363c = z42.m9059v(pi3Var.f10349a);
                za3Var2.f15364d = num;
                return za3Var2.m9102e();
            case 1:
                ki3 ki3Var = (ki3) hg3Var;
                za3 za3Var3 = zh3.f15547a;
                if (!xk1.m8579O(2)) {
                    xv2.m8669l("Cannot use AES-CTR-HMAC in FIPS-mode");
                    return null;
                }
                ya3 ya3Var = new ya3(5);
                ya3Var.f14817c = ki3Var;
                ya3Var.f14816b = z42.m9059v(ki3Var.f6797a);
                ya3Var.f14818d = z42.m9059v(ki3Var.f6798b);
                ya3Var.f14819e = num;
                return ya3Var.m8784g();
            case 2:
                hj3 hj3Var = (hj3) hg3Var;
                za3 za3Var4 = zh3.f15547a;
                if (xk1.m8579O(1)) {
                    return dj3.m2271P(hj3Var.f5013a, z42.m9059v(32), num);
                }
                xv2.m8669l("Cannot use ChaCha20Poly1305 in FIPS-mode");
                return null;
            case 3:
                pk3 pk3Var = (pk3) hg3Var;
                za3 za3Var5 = zh3.f15547a;
                if (xk1.m8579O(1)) {
                    return mk3.m5380P(pk3Var.f10369a, z42.m9059v(32), num);
                }
                xv2.m8669l("Cannot use XChaCha20Poly1305 in FIPS-mode");
                return null;
            case 4:
                lk3 lk3Var = (lk3) hg3Var;
                za3 za3Var6 = zh3.f15547a;
                if (xk1.m8579O(1)) {
                    return ik3.m4142P(lk3Var, z42.m9059v(32), num);
                }
                xv2.m8669l("Cannot use XAesGcm in FIPS-mode");
                return null;
            case 5:
                si3 si3Var = (si3) hg3Var;
                za3 za3Var7 = zh3.f15547a;
                if (!xk1.m8579O(2)) {
                    xv2.m8669l("Cannot use AES-GCM in FIPS-mode");
                    return null;
                }
                za3 za3Var8 = new za3(i2, z);
                za3Var8.f15362b = si3Var;
                za3Var8.f15363c = z42.m9059v(si3Var.f11978a);
                za3Var8.f15364d = num;
                return za3Var8.m9103f();
            case 6:
                cj3 cj3Var = (cj3) hg3Var;
                za3 za3Var9 = zh3.f15547a;
                if (!xk1.m8579O(1)) {
                    xv2.m8669l("Cannot use AES-GCM-SIV in FIPS-mode");
                    return null;
                }
                za3 za3Var10 = new za3(i3, z);
                za3Var10.f15362b = cj3Var;
                za3Var10.f15363c = z42.m9059v(cj3Var.f1723a);
                za3Var10.f15364d = num;
                return za3Var10.m9104g();
            case 7:
                ki3 ki3Var2 = (ki3) hg3Var;
                xo3 xo3Var = hi3.f4995a;
                int i4 = ki3Var2.f6797a;
                if (i4 != 16 && i4 != 32) {
                    xv2.m8669l("AES key size must be 16 or 32 bytes");
                    return null;
                }
                ya3 ya3Var2 = new ya3(5);
                ya3Var2.f14817c = ki3Var2;
                ya3Var2.f14819e = num;
                ya3Var2.f14816b = z42.m9059v(i4);
                ya3Var2.f14818d = z42.m9059v(ki3Var2.f6798b);
                return ya3Var2.m8784g();
            case 8:
                pi3 pi3Var2 = (pi3) hg3Var;
                xo3 xo3Var2 = oi3.f9045a;
                int i5 = pi3Var2.f10349a;
                if (i5 == 24) {
                    xv2.m8669l("192 bit AES EAX Parameters are not valid");
                    return null;
                }
                za3 za3Var11 = new za3(i, z);
                za3Var11.f15362b = pi3Var2;
                za3Var11.f15364d = num;
                za3Var11.f15363c = z42.m9059v(i5);
                return za3Var11.m9102e();
            case 9:
                si3 si3Var2 = (si3) hg3Var;
                xo3 xo3Var3 = ri3.f11558a;
                int i6 = si3Var2.f11978a;
                if (i6 == 24) {
                    xv2.m8669l("192 bit AES GCM Parameters are not valid");
                    return null;
                }
                za3 za3Var12 = new za3(i2, z);
                za3Var12.f15362b = si3Var2;
                za3Var12.f15364d = num;
                za3Var12.f15363c = z42.m9059v(i6);
                return za3Var12.m9103f();
            case 10:
                cj3 cj3Var2 = (cj3) hg3Var;
                xo3 xo3Var4 = xi3.f14442a;
                za3 za3Var13 = new za3(i3, z);
                za3Var13.f15362b = cj3Var2;
                za3Var13.f15364d = num;
                za3Var13.f15363c = z42.m9059v(cj3Var2.f1723a);
                return za3Var13.m9104g();
            case 11:
                xo3 xo3Var5 = fj3.f4008a;
                return dj3.m2271P(((hj3) hg3Var).f5013a, z42.m9059v(32), num);
            case 12:
                xo3 xo3Var6 = kj3.f6809a;
                return oj3.m5883P((qj3) hg3Var, num);
            case 13:
                do3 do3Var = nj3.f8508a;
                return tj3.m7547P((vj3) hg3Var, num);
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return ik3.m4142P((lk3) hg3Var, z42.m9059v(32), num);
            case 15:
                xo3 xo3Var7 = ok3.f9116a;
                return mk3.m5380P(((pk3) hg3Var).f10369a, z42.m9059v(32), num);
            case 16:
                ml3 ml3Var = (ml3) hg3Var;
                ll3.m5102a(ml3Var);
                za3 za3Var14 = new za3(10, z);
                za3Var14.f15362b = ml3Var;
                za3Var14.f15364d = num;
                za3Var14.f15363c = z42.m9059v(ml3Var.f7903a);
                return za3Var14.m9105i();
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return r43.m6909t((xl3) hg3Var, num);
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return r43.m6909t((xl3) hg3Var, num);
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                return ho3.m3815s((dm3) hg3Var, num);
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                return ho3.m3815s((dm3) hg3Var, num);
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                ko3 ko3Var = ko3.f6873b;
                za3 za3Var15 = ((go3) hg3Var).f4615a;
                xn3 xn3Var = xn3.f14524d;
                String str = (String) za3Var15.f15363c;
                do3 do3VarM8620d = xn3Var.m8620d(str);
                if (!((Boolean) xn3Var.f14526b.get(str)).booleanValue()) {
                    xv2.m8669l("Creating new keys is not allowed.");
                    return null;
                }
                za3 za3VarM9098b = za3.m9098b(do3VarM8620d.f3101a, (hd3) za3Var15.f15362b, pg3.f10319e);
                oo3 oo3Var = oo3.f9890b;
                ye3 ye3VarM4843a = ko3.f6873b.m4843a(oo3Var.m6275a(za3VarM9098b), null);
                vg3 vg3Var = vg3.f13368m;
                ry0 ry0VarMo1791g = ((ip3) oo3Var.f9891a.get()).mo1791g(ye3VarM4843a);
                u83 u83VarM7944u = v83.m7944u();
                String str2 = (String) ry0VarMo1791g.f11742b;
                u83VarM7944u.m5854c();
                v83.m7946y((v83) u83VarM7944u.f8956b, str2);
                hd3 hd3Var = (hd3) ry0VarMo1791g.f11743c;
                u83VarM7944u.m5854c();
                v83.m7947z((v83) u83VarM7944u.f8956b, hd3Var);
                int iM2930f0 = f40.m2930f0((mg3) ry0VarMo1791g.f11744d);
                u83VarM7944u.m5854c();
                ((v83) u83VarM7944u.f8956b).zzf = iM2930f0 - 2;
                v83 v83Var = (v83) u83VarM7944u.m5853b();
                return new fo3(ry0.m7144j(v83Var.m7950x(), v83Var.m7949w(), f40.m2918Z(v83Var.m7948A()), (pg3) za3Var15.f15364d, num), vg3Var);
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                mp3 mp3Var = (mp3) hg3Var;
                int i7 = mp3Var.f7968a;
                if (i7 != 32) {
                    xv2.m8669l("AesCmacKey size wrong, must be 32 bytes");
                    return null;
                }
                za3 za3Var16 = new za3(12, z);
                za3Var16.f15362b = mp3Var;
                za3Var16.f15363c = z42.m9059v(i7);
                za3Var16.f15364d = num;
                return za3Var16.m9106j();
            default:
                vp3 vp3Var = (vp3) hg3Var;
                xo3 xo3Var8 = tp3.f12489a;
                za3 za3Var17 = new za3(14, z);
                za3Var17.f15362b = vp3Var;
                za3Var17.f15363c = z42.m9059v(vp3Var.f13495a);
                za3Var17.f15364d = num;
                return za3Var17.m9108m();
        }
    }
}
