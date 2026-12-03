package p000;

import android.content.Context;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rk3 implements to3, zn3, ro3, yo3, bo3, ep3, ym3, np3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11586a;

    public /* synthetic */ rk3(int i) {
        this.f11586a = i;
    }

    /* JADX INFO: renamed from: a */
    public nd0 m7042a(Context context, md0 md0Var) {
        int iMo2403f;
        nd0 nd0Var = new nd0();
        int i = 0;
        nd0Var.f8388a = 0;
        nd0Var.f8389b = 0;
        nd0Var.f8390c = 0;
        int iMo2401d = md0Var.mo2401d(context);
        nd0Var.f8388a = iMo2401d;
        if (iMo2401d != 0) {
            iMo2403f = md0Var.mo2403f(context, false);
            nd0Var.f8389b = iMo2403f;
        } else {
            iMo2403f = md0Var.mo2403f(context, true);
            nd0Var.f8389b = iMo2403f;
        }
        int i2 = nd0Var.f8388a;
        if (i2 == 0) {
            if (iMo2403f != 0) {
            }
            nd0Var.f8390c = i;
            return nd0Var;
        }
        i = i2;
        i = i >= iMo2403f ? -1 : 1;
        nd0Var.f8390c = i;
        return nd0Var;
    }

    @Override // p000.ro3
    /* JADX INFO: renamed from: b */
    public hg3 mo2721b(za3 za3Var) {
        return pl3.m6504b(za3Var);
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public ry0 mo1127c(ye3 ye3Var) {
        switch (this.f11586a) {
            case 8:
                fm3 fm3Var = (fm3) ye3Var;
                return ry0.m7144j("type.googleapis.com/google.crypto.tink.HpkePublicKey", on3.m6269i(fm3Var).m1022d(), mg3.f7775f, on3.m6266f(fm3Var.f4057i.f3048d), fm3Var.f4060l);
            default:
                kp3 kp3Var = (kp3) ye3Var;
                gq3 gq3VarM3826v = hq3.m3826v();
                mp3 mp3Var = kp3Var.f6897i;
                kq3 kq3VarM5136v = lq3.m5136v();
                int i = mp3Var.f7969b;
                kq3VarM5136v.m5854c();
                ((lq3) kq3VarM5136v.f8956b).zzd = i;
                lq3 lq3Var = (lq3) kq3VarM5136v.m5853b();
                gq3VarM3826v.m5854c();
                hq3.m3825A((hq3) gq3VarM3826v.f8956b, lq3Var);
                byte[] bArrM7231b = ((sa3) kp3Var.f6898j.f15249a).m7231b();
                gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
                gq3VarM3826v.m5854c();
                hq3.m3828z((hq3) gq3VarM3826v.f8956b, gd3VarM3685y);
                return ry0.m7144j("type.googleapis.com/google.crypto.tink.AesCmacKey", ((hq3) gq3VarM3826v.m5853b()).m1022d(), mg3.f7773d, AbstractC0694on.m6232A(kp3Var.f6897i.f7970c), kp3Var.f6900l);
        }
    }

    @Override // p000.ym3
    /* JADX INFO: renamed from: e */
    public byte[] mo2402e(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length != 32) {
            throw new InvalidAlgorithmParameterException("Unexpected key length: 32");
        }
        try {
            yk3.m8876c();
            Provider provider = yk3.m8876c().getProvider();
            if (!xk1.m8579O(1)) {
                xv2.m8669l("Can not use ChaCha20Poly1305 in FIPS-mode.");
                return null;
            }
            if (bArr.length != 32) {
                throw new InvalidKeyException("The key length in bytes must be 32.");
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "ChaCha20");
            if (bArr3 == null) {
                C0933v1.m7865l("ciphertext is null");
                return null;
            }
            if (bArr2.length != 12) {
                xv2.m8669l("nonce length must be 12 bytes.");
                return null;
            }
            int length = bArr3.length;
            if (length < i + 16) {
                xv2.m8669l("ciphertext too short");
                return null;
            }
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
            Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", provider);
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr3, i, length - i);
        } catch (GeneralSecurityException unused) {
            return new bl3(bArr, 0).m6627v(ByteBuffer.wrap(Arrays.copyOfRange(bArr3, i, bArr3.length)), bArr2, bArr4);
        }
    }

    @Override // p000.zn3
    /* JADX INFO: renamed from: f */
    public ye3 mo2256f(ry0 ry0Var) throws GeneralSecurityException {
        switch (this.f11586a) {
            case 4:
                return xk1.m8581Q(ry0Var);
            case 5:
                return gf2.m3348O(ry0Var);
            case 12:
                return tm3.m7571d(ry0Var);
            default:
                if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    pt1.m6581o("Wrong type URL in call to HmacProtoSerialization.parseKey");
                    return null;
                }
                try {
                    hd3 hd3Var = (hd3) ry0Var.f11743c;
                    md3 md3Var = md3.f7734a;
                    int i = dd3.f2952a;
                    ms3 ms3VarM5454x = ms3.m5454x(hd3Var, md3.f7734a);
                    if (ms3VarM5454x.m5455u() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    ya3 ya3Var = new ya3(10);
                    ya3Var.m8781d(ms3VarM5454x.m5457z().mo2674q());
                    ya3Var.m8783f(ms3VarM5454x.m5456y().m3991u());
                    ya3Var.f14818d = (up3) aq3.f936a.m6421c(ms3VarM5454x.m5456y().m3992v());
                    ya3Var.f14819e = aq3.m607b((pg3) ry0Var.f11745e);
                    vp3 vp3VarM8788k = ya3Var.m8788k();
                    za3 za3Var = new za3(14, false);
                    za3Var.f15362b = vp3VarM8788k;
                    za3Var.f15363c = new z42(sa3.m7230a(ms3VarM5454x.m5457z().m3687B()));
                    za3Var.f15364d = (Integer) ry0Var.f11746f;
                    return za3Var.m9108m();
                } catch (IllegalArgumentException | vd3 unused) {
                    xv2.m8669l("Parsing HmacKey failed");
                    return null;
                }
        }
    }

    @Override // p000.ep3
    /* JADX INFO: renamed from: h */
    public Object mo2787h(sy2 sy2Var, bp3 bp3Var) throws GeneralSecurityException {
        sa3 sa3VarM3116O;
        if (!jp3.m4562a(sy2Var)) {
            xv2.m8669l("keyset doesn't contain a valid primary key");
            return null;
        }
        r20 r20Var = new r20(2);
        for (int i = 0; i < ((List) sy2Var.f12165c).size(); i++) {
            mf3 mf3VarM7376B = sy2Var.m7376B(i);
            if (mf3VarM7376B.f7758b == gf3.f4473c) {
                cf3 cf3Var = (cf3) bp3Var.m1148a(mf3VarM7376B);
                ye3 ye3Var = mf3VarM7376B.f7757a;
                if (ye3Var instanceof qm3) {
                    sa3VarM3116O = ((qm3) ye3Var).mo2785P().mo3105O();
                } else {
                    if (!(ye3Var instanceof fo3)) {
                        throw new GeneralSecurityException(hl0.m3743h("Cannot get output prefix for key of class ", ye3Var.getClass().getName(), " with parameters ", String.valueOf(ye3Var.mo1801I())));
                    }
                    sa3VarM3116O = ((fo3) ye3Var).m3116O();
                }
                r20Var.m6888a(sa3VarM3116O, new fn3(cf3Var, mf3VarM7376B.f7759c));
            }
        }
        sy2Var.m7397y();
        return new gn3(r20Var.m6889b());
    }

    @Override // p000.to3
    /* JADX INFO: renamed from: k */
    public za3 mo2724k(hg3 hg3Var) throws GeneralSecurityException {
        switch (this.f11586a) {
            case 0:
                return v41.m7876B((si3) hg3Var);
            case 1:
                return k61.m4653A((cj3) hg3Var);
            default:
                return za3.m9098b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", tr3.m7589u().m1022d(), mb1.m5295M(((hj3) hg3Var).f5013a));
        }
    }

    @Override // p000.ym3, p000.sm3
    public int zza() {
        return 32;
    }

    @Override // p000.ym3
    public byte[] zzb() {
        return dn3.f3076k;
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public Object mo1127c(ye3 ye3Var) {
        switch (this.f11586a) {
            case 7:
                return la3.m5004a((zl3) ye3Var);
            case 10:
                return zm3.m9229b((em3) ye3Var);
            case 13:
                return an3.m302a((fm3) ye3Var);
            default:
                return new ra3((op3) ye3Var);
        }
    }
}
