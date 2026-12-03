package p000;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class za3 implements fc3, af3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15361a;

    /* JADX INFO: renamed from: b */
    public Object f15362b;

    /* JADX INFO: renamed from: c */
    public Object f15363c;

    /* JADX INFO: renamed from: d */
    public Object f15364d;

    public za3(HashMap map, HashMap map2, HashMap map3, cp3 cp3Var) {
        this.f15361a = 11;
        Collections.unmodifiableMap(new HashMap(map));
        this.f15362b = Collections.unmodifiableMap(new HashMap(map2));
        this.f15363c = li2.m5076q(map3);
        this.f15364d = cp3Var;
    }

    /* JADX INFO: renamed from: b */
    public static za3 m9098b(String str, hd3 hd3Var, pg3 pg3Var) throws GeneralSecurityException {
        Charset charset = jp3.f6313a;
        byte[] bArr = new byte[str.length()];
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new GeneralSecurityException("Not a printable ASCII character: " + cCharAt);
            }
            bArr[i] = (byte) cCharAt;
        }
        sa3.m7230a(bArr);
        return new za3(str, hd3Var, pg3Var);
    }

    /* JADX INFO: renamed from: a */
    public void m9099a(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i * 8)));
        }
        this.f15362b = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: c */
    public void m9100c(int i) throws GeneralSecurityException {
        if (i < 10 || i > 16) {
            throw new GeneralSecurityException(hl0.m3740e(i, "Invalid tag size for AesCmacParameters: "));
        }
        this.f15363c = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: d */
    public void m9101d(Object obj, String str) {
        za3 za3Var = new za3(4);
        ((za3) this.f15364d).f15364d = za3Var;
        this.f15364d = za3Var;
        za3Var.f15363c = obj;
        za3Var.f15362b = str;
    }

    /* JADX INFO: renamed from: e */
    public ni3 m9102e() throws GeneralSecurityException {
        z42 z42Var;
        sa3 sa3VarM6555b;
        pi3 pi3Var = (pi3) this.f15362b;
        if (pi3Var == null || (z42Var = (z42) this.f15363c) == null) {
            xv2.m8669l("Cannot build without parameters and/or key material");
            return null;
        }
        if (pi3Var.f10349a != ((sa3) z42Var.f15249a).f11886a.length) {
            xv2.m8669l("Key size mismatch");
            return null;
        }
        if (pi3Var.mo1412a() && ((Integer) this.f15364d) == null) {
            xv2.m8669l("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((pi3) this.f15362b).mo1412a() && ((Integer) this.f15364d) != null) {
            xv2.m8669l("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        gf3 gf3Var = ((pi3) this.f15362b).f10351c;
        if (gf3Var == gf3.f4478n) {
            sa3VarM6555b = po3.f10427a;
        } else if (gf3Var == gf3.f4477m) {
            sa3VarM6555b = po3.m6554a(((Integer) this.f15364d).intValue());
        } else {
            if (gf3Var != gf3.f4476f) {
                C0933v1.m7860g("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(gf3Var)));
                return null;
            }
            sa3VarM6555b = po3.m6555b(((Integer) this.f15364d).intValue());
        }
        return new ni3((pi3) this.f15362b, (z42) this.f15363c, sa3VarM6555b, (Integer) this.f15364d);
    }

    /* JADX INFO: renamed from: f */
    public qi3 m9103f() throws GeneralSecurityException {
        z42 z42Var;
        sa3 sa3VarM6555b;
        si3 si3Var = (si3) this.f15362b;
        if (si3Var == null || (z42Var = (z42) this.f15363c) == null) {
            xv2.m8669l("Cannot build without parameters and/or key material");
            return null;
        }
        if (si3Var.f11978a != ((sa3) z42Var.f15249a).f11886a.length) {
            xv2.m8669l("Key size mismatch");
            return null;
        }
        if (si3Var.mo1412a() && ((Integer) this.f15364d) == null) {
            xv2.m8669l("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((si3) this.f15362b).mo1412a() && ((Integer) this.f15364d) != null) {
            xv2.m8669l("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        mg3 mg3Var = ((si3) this.f15362b).f11979b;
        if (mg3Var == mg3.f7779p) {
            sa3VarM6555b = po3.f10427a;
        } else if (mg3Var == mg3.f7778o) {
            sa3VarM6555b = po3.m6554a(((Integer) this.f15364d).intValue());
        } else {
            if (mg3Var != mg3.f7777n) {
                C0933v1.m7860g("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(mg3Var)));
                return null;
            }
            sa3VarM6555b = po3.m6555b(((Integer) this.f15364d).intValue());
        }
        return new qi3((si3) this.f15362b, (z42) this.f15363c, sa3VarM6555b, (Integer) this.f15364d);
    }

    /* JADX INFO: renamed from: g */
    public ti3 m9104g() throws GeneralSecurityException {
        z42 z42Var;
        sa3 sa3VarM6555b;
        cj3 cj3Var = (cj3) this.f15362b;
        if (cj3Var == null || (z42Var = (z42) this.f15363c) == null) {
            xv2.m8669l("Cannot build without parameters and/or key material");
            return null;
        }
        if (cj3Var.f1723a != ((sa3) z42Var.f15249a).f11886a.length) {
            xv2.m8669l("Key size mismatch");
            return null;
        }
        if (cj3Var.mo1412a() && ((Integer) this.f15364d) == null) {
            xv2.m8669l("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((cj3) this.f15362b).mo1412a() && ((Integer) this.f15364d) != null) {
            xv2.m8669l("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        ii3 ii3Var = ((cj3) this.f15362b).f1724b;
        if (ii3Var == ii3.f5592p) {
            sa3VarM6555b = po3.f10427a;
        } else if (ii3Var == ii3.f5591o) {
            sa3VarM6555b = po3.m6554a(((Integer) this.f15364d).intValue());
        } else {
            if (ii3Var != ii3.f5590n) {
                C0933v1.m7860g("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(ii3Var)));
                return null;
            }
            sa3VarM6555b = po3.m6555b(((Integer) this.f15364d).intValue());
        }
        return new ti3((cj3) this.f15362b, (z42) this.f15363c, sa3VarM6555b, (Integer) this.f15364d);
    }

    @Override // p000.af3
    /* JADX INFO: renamed from: h */
    public Object mo182h(sy2 sy2Var, Class cls) throws GeneralSecurityException {
        fp3 fp3Var = (fp3) ((Map) this.f15363c).get(cls);
        if (fp3Var != null) {
            return fp3Var.f4097b.mo2787h(sy2Var, new bp3(this, fp3Var));
        }
        throw new GeneralSecurityException("No wrapper registered for primitive class: ".concat(cls.getName()));
    }

    /* JADX INFO: renamed from: i */
    public jl3 m9105i() throws GeneralSecurityException {
        z42 z42Var;
        sa3 sa3VarM6555b;
        ml3 ml3Var = (ml3) this.f15362b;
        if (ml3Var == null || (z42Var = (z42) this.f15363c) == null) {
            pt1.m6581o("Cannot build without parameters and/or key material");
            return null;
        }
        if (ml3Var.f7903a != ((sa3) z42Var.f15249a).f11886a.length) {
            xv2.m8669l("Key size mismatch");
            return null;
        }
        if (ml3Var.mo1412a() && ((Integer) this.f15364d) == null) {
            xv2.m8669l("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((ml3) this.f15362b).mo1412a() && ((Integer) this.f15364d) != null) {
            xv2.m8669l("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        mg3 mg3Var = ((ml3) this.f15362b).f7904b;
        if (mg3Var == mg3.f7788y) {
            sa3VarM6555b = po3.f10427a;
        } else if (mg3Var == mg3.f7787x) {
            sa3VarM6555b = po3.m6554a(((Integer) this.f15364d).intValue());
        } else {
            if (mg3Var != mg3.f7786w) {
                C0933v1.m7860g("Unknown AesSivParameters.Variant: ".concat(String.valueOf(mg3Var)));
                return null;
            }
            sa3VarM6555b = po3.m6555b(((Integer) this.f15364d).intValue());
        }
        return new jl3((ml3) this.f15362b, (z42) this.f15363c, sa3VarM6555b, (Integer) this.f15364d);
    }

    /* JADX INFO: renamed from: j */
    public kp3 m9106j() throws GeneralSecurityException {
        z42 z42Var;
        sa3 sa3VarM6554a;
        mp3 mp3Var = (mp3) this.f15362b;
        if (mp3Var == null || (z42Var = (z42) this.f15363c) == null) {
            xv2.m8669l("Cannot build without parameters and/or key material");
            return null;
        }
        if (mp3Var.f7968a != ((sa3) z42Var.f15249a).f11886a.length) {
            xv2.m8669l("Key size mismatch");
            return null;
        }
        if (mp3Var.mo1412a() && ((Integer) this.f15364d) == null) {
            xv2.m8669l("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((mp3) this.f15362b).mo1412a() && ((Integer) this.f15364d) != null) {
            xv2.m8669l("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        ii3 ii3Var = ((mp3) this.f15362b).f7970c;
        if (ii3Var == ii3.f5601y) {
            sa3VarM6554a = po3.f10427a;
        } else if (ii3Var == ii3.f5600x || ii3Var == ii3.f5599w) {
            sa3VarM6554a = po3.m6554a(((Integer) this.f15364d).intValue());
        } else {
            if (ii3Var != ii3.f5598v) {
                C0933v1.m7860g("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(ii3Var)));
                return null;
            }
            sa3VarM6554a = po3.m6555b(((Integer) this.f15364d).intValue());
        }
        return new kp3((mp3) this.f15362b, (z42) this.f15363c, sa3VarM6554a, (Integer) this.f15364d);
    }

    /* JADX INFO: renamed from: k */
    public mp3 m9107k() throws GeneralSecurityException {
        Integer num = (Integer) this.f15362b;
        if (num == null) {
            xv2.m8669l("key size not set");
            return null;
        }
        if (((Integer) this.f15363c) != null) {
            return new mp3(num.intValue(), ((Integer) this.f15363c).intValue(), (ii3) this.f15364d);
        }
        xv2.m8669l("tag size not set");
        return null;
    }

    @Override // p000.fc3
    /* JADX INFO: renamed from: l */
    public void mo821l(cc3 cc3Var) {
        switch (this.f15361a) {
            case 0:
                sy2 sy2Var = (sy2) this.f15362b;
                zc3 zc3Var = (zc3) cc3Var;
                if (!TextUtils.isEmpty(zc3Var.f15393e)) {
                    sy2Var.mo6938a(new Status(17025, null, null, null), new gx1(null, null, zc3Var.f15394f, zc3Var.f15393e, true));
                } else {
                    pc3 pc3Var = new pc3(zc3Var.f15390b, zc3Var.f15389a, Long.valueOf(zc3Var.f15391c));
                    za3 za3Var = (za3) this.f15364d;
                    ((z42) za3Var.f15364d).m9067r(pc3Var, null, "phone", Boolean.valueOf(zc3Var.f15392d), null, sy2Var, (za3) this.f15363c);
                }
                break;
            case 1:
                String str = ((pc3) cc3Var).f10274b;
                yc3 yc3Var = (yc3) this.f15363c;
                yc3Var.f14870e = str;
                sy2 sy2Var2 = (sy2) this.f15362b;
                C0925uu c0925uu = (C0925uu) ((z42) this.f15364d).f15249a;
                za3 za3Var2 = new za3(this, sy2Var2, this, 0);
                ac3 ac3Var = (ac3) c0925uu.f12994a;
                by0.m1234I(ac3Var.m6625t("/verifyPhoneNumber", (String) c0925uu.f12999f), yc3Var, za3Var2, new zc3(), (ya3) ac3Var.f10622b);
                break;
            case 2:
                sy2 sy2Var3 = (sy2) this.f15362b;
                z42.m9060x((z42) ((za3) this.f15364d).f15364d, (wc3) cc3Var, sy2Var3, this);
                break;
            default:
                vc3 vc3Var = (vc3) this.f15363c;
                vc3Var.f13306u = true;
                String str2 = ((pc3) cc3Var).f10274b;
                do0.m2304g(str2);
                vc3Var.f13293b = str2;
                sy2 sy2Var4 = (sy2) this.f15362b;
                C0925uu c0925uu2 = (C0925uu) ((z42) this.f15364d).f15249a;
                za3 za3Var3 = new za3(this, sy2Var4, this, 2);
                c0925uu2.getClass();
                ac3 ac3Var2 = (ac3) c0925uu2.f12994a;
                by0.m1234I(ac3Var2.m6625t("/verifyAssertion", (String) c0925uu2.f12999f), vc3Var, za3Var3, new wc3(), (ya3) ac3Var2.f10622b);
                break;
        }
    }

    /* JADX INFO: renamed from: m */
    public op3 m9108m() throws GeneralSecurityException {
        z42 z42Var;
        sa3 sa3VarM6554a;
        vp3 vp3Var = (vp3) this.f15362b;
        if (vp3Var == null || (z42Var = (z42) this.f15363c) == null) {
            xv2.m8669l("Cannot build without parameters and/or key material");
            return null;
        }
        if (vp3Var.f13495a != ((sa3) z42Var.f15249a).f11886a.length) {
            xv2.m8669l("Key size mismatch");
            return null;
        }
        if (vp3Var.mo1412a() && ((Integer) this.f15364d) == null) {
            xv2.m8669l("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((vp3) this.f15362b).mo1412a() && ((Integer) this.f15364d) != null) {
            xv2.m8669l("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        ji3 ji3Var = ((vp3) this.f15362b).f13497c;
        if (ji3Var == ji3.f6214q) {
            sa3VarM6554a = po3.f10427a;
        } else if (ji3Var == ji3.f6213p || ji3Var == ji3.f6212o) {
            sa3VarM6554a = po3.m6554a(((Integer) this.f15364d).intValue());
        } else {
            if (ji3Var != ji3.f6211n) {
                C0933v1.m7860g("Unknown HmacParameters.Variant: ".concat(String.valueOf(ji3Var)));
                return null;
            }
            sa3VarM6554a = po3.m6555b(((Integer) this.f15364d).intValue());
        }
        return new op3((vp3) this.f15362b, (z42) this.f15363c, sa3VarM6554a, (Integer) this.f15364d);
    }

    public String toString() {
        switch (this.f15361a) {
            case 5:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f15362b);
                sb.append('{');
                za3 za3Var = (za3) ((za3) this.f15363c).f15364d;
                String str = "";
                while (za3Var != null) {
                    Object obj = za3Var.f15363c;
                    sb.append(str);
                    String str2 = (String) za3Var.f15362b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    za3Var = (za3) za3Var.f15364d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // p000.fc3
    public void zza(String str) {
        switch (this.f15361a) {
            case 0:
                ((za3) this.f15363c).zza(str);
                break;
            case 1:
                ((sy2) this.f15362b).zzh(mb1.m5288F(str));
                break;
            case 2:
                ((za3) this.f15363c).zza(str);
                break;
            default:
                ((sy2) this.f15362b).zzh(mb1.m5288F(str));
                break;
        }
    }

    @Override // p000.af3
    public Object zzb(Class cls) {
        if (cls.equals(rg3.class)) {
            return cls.cast((cp3) this.f15364d);
        }
        return null;
    }

    public /* synthetic */ za3(int i, boolean z) {
        this.f15361a = i;
        this.f15362b = null;
        this.f15363c = null;
        this.f15364d = null;
    }

    public za3(String str, hd3 hd3Var, pg3 pg3Var) {
        this.f15361a = 6;
        this.f15362b = hd3Var;
        this.f15363c = str;
        this.f15364d = pg3Var;
    }

    public /* synthetic */ za3(fc3 fc3Var, sy2 sy2Var, fc3 fc3Var2, int i) {
        this.f15361a = i;
        this.f15362b = sy2Var;
        this.f15363c = fc3Var2;
        this.f15364d = fc3Var;
    }

    public za3(z42 z42Var, vc3 vc3Var, sy2 sy2Var) {
        this.f15361a = 3;
        this.f15363c = vc3Var;
        this.f15362b = sy2Var;
        Objects.requireNonNull(z42Var);
        this.f15364d = z42Var;
    }

    public za3(z42 z42Var, yc3 yc3Var, sy2 sy2Var) {
        this.f15361a = 1;
        this.f15363c = yc3Var;
        this.f15362b = sy2Var;
        Objects.requireNonNull(z42Var);
        this.f15364d = z42Var;
    }

    public za3(String str) {
        this.f15361a = 5;
        za3 za3Var = new za3(4);
        this.f15363c = za3Var;
        this.f15364d = za3Var;
        this.f15362b = str;
    }

    public /* synthetic */ za3(int i) {
        this.f15361a = i;
        switch (i) {
            case 13:
                this.f15362b = null;
                this.f15363c = null;
                this.f15364d = ii3.f5601y;
                break;
        }
    }
}
