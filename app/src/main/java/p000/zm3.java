package p000;

import android.crypto.hpke.Hpke;
import android.crypto.hpke.Message;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPublicKeySpec;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
public final class zm3 implements cf3 {

    /* JADX INFO: renamed from: g */
    public static final byte[] f15642g = new byte[0];

    /* JADX INFO: renamed from: a */
    public final sy2 f15643a;

    /* JADX INFO: renamed from: b */
    public final sy2 f15644b;

    /* JADX INFO: renamed from: c */
    public final ii3 f15645c;

    /* JADX INFO: renamed from: d */
    public final ym3 f15646d;

    /* JADX INFO: renamed from: e */
    public final int f15647e;

    /* JADX INFO: renamed from: f */
    public final byte[] f15648f;

    public zm3(sy2 sy2Var, sy2 sy2Var2, ii3 ii3Var, ym3 ym3Var, int i, sa3 sa3Var) {
        this.f15643a = sy2Var;
        this.f15644b = sy2Var2;
        this.f15645c = ii3Var;
        this.f15646d = ym3Var;
        this.f15647e = i;
        this.f15648f = sa3Var.m7231b();
    }

    /* JADX INFO: renamed from: b */
    public static cf3 m9229b(em3 em3Var) throws GeneralSecurityException {
        int i;
        String str;
        fm3 fm3Var = em3Var.f3574i;
        sa3 sa3Var = (sa3) em3Var.f3575j.f15249a;
        dm3 dm3Var = fm3Var.f4057i;
        dm3 dm3Var2 = fm3Var.f4057i;
        cm3 cm3Var = dm3Var2.f3045a;
        cm3 cm3Var2 = cm3.f1760h;
        if (cm3Var != cm3Var2) {
            sy2 sy2VarM4245Q = iw2.m4245Q(cm3Var);
            ii3 ii3VarM4243O = iw2.m4243O(dm3Var2.f3046b);
            ym3 ym3VarM4240L = iw2.m4240L(dm3Var2.f3047c);
            cm3 cm3Var3 = cm3.f1759g;
            boolean zEquals = cm3Var.equals(cm3Var3);
            cm3 cm3Var4 = cm3.f1758f;
            cm3 cm3Var5 = cm3.f1757e;
            cm3 cm3Var6 = cm3.f1756d;
            if (zEquals) {
                i = 32;
            } else if (cm3Var == cm3Var6) {
                i = 65;
            } else if (cm3Var == cm3Var5) {
                i = 97;
            } else {
                if (cm3Var != cm3Var4) {
                    xv2.m8669l("Unrecognized or not NIST HPKE KEM identifier");
                    return null;
                }
                i = 133;
            }
            cm3 cm3Var7 = dm3Var.f3045a;
            if (!cm3Var7.equals(cm3Var3) && cm3Var7 != cm3Var6 && cm3Var7 != cm3Var5 && cm3Var7 != cm3Var4) {
                xv2.m8669l("Unrecognized or not NIST HPKE KEM identifier");
                return null;
            }
            return new zm3(new sy2(24, sa3.m7230a(sa3Var.m7231b()), fm3Var.f4058j), sy2VarM4245Q, ii3VarM4243O, ym3VarM4240L, i, fm3Var.f4059k);
        }
        byte[] bArr = mn3.f7934e;
        if (!nn3.m5656b()) {
            xv2.m8669l("Can't use X-Wing, as we might be in FIPS mode, Conscrypt is not available, or platform does not support X-Wing.");
            return null;
        }
        Provider providerM8829H = ye3.m8829H();
        if (providerM8829H == null) {
            xv2.m8669l("Can't use X-Wing as Conscrypt is not available");
            return null;
        }
        cm3 cm3Var8 = dm3Var.f3045a;
        am3 am3Var = dm3Var.f3047c;
        bm3 bm3Var = dm3Var.f3046b;
        if (cm3Var8 != cm3Var2) {
            throw new GeneralSecurityException("Currently unsupported KEM: ".concat(String.valueOf(cm3Var8)));
        }
        if (bm3Var != bm3.f1347d) {
            throw new GeneralSecurityException("Currently unsupported KDF: ".concat(String.valueOf(bm3Var)));
        }
        if (am3Var == am3.f333d) {
            str = "XWING/HKDF_SHA256/AES_128_GCM";
        } else if (am3Var == am3.f334e) {
            str = "XWING/HKDF_SHA256/AES_256_GCM";
        } else {
            if (am3Var != am3.f335f) {
                throw new GeneralSecurityException("Unknown AEAD ID: ".concat(String.valueOf(am3Var)));
            }
            str = "XWING/HKDF_SHA256/CHACHA20POLY1305";
        }
        mn3 mn3Var = new mn3(KeyFactory.getInstance("XWING", providerM8829H).generatePrivate(new ln3(sa3Var.m7231b(), 0)), str, dn3.m2288a(cm3Var8), fm3Var.f4059k.m7231b());
        nn3 nn3VarM5655a = nn3.m5655a(fm3Var);
        byte[] bArr2 = mn3.f7935f;
        byte[] bArr3 = mn3.f7936g;
        Message messageSeal = Hpke.getInstance(nn3VarM5655a.f8596b).seal(nn3VarM5655a.f8595a, bArr3, bArr2, nn3.f8594e);
        byte[] encapsulated = messageSeal.getEncapsulated();
        if (encapsulated.length != nn3VarM5655a.f8597c) {
            C0933v1.m7860g("Encapsulated key has wrong length");
            return null;
        }
        if (Arrays.equals(mn3Var.mo1386a(AbstractC0694on.m6255w(nn3VarM5655a.f8598d, encapsulated, messageSeal.getCiphertext()), bArr3), bArr2)) {
            return mn3Var;
        }
        xv2.m8669l("Public key and private key do not match, cannot create HybridDecrypt instance");
        return null;
    }

    @Override // p000.cf3
    /* JADX INFO: renamed from: a */
    public final byte[] mo1386a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrM4109b;
        byte[] bArrM6256x;
        int length = bArr.length;
        byte[] bArr3 = this.f15648f;
        int length2 = bArr3.length;
        int i = length2 + this.f15647e;
        if (length < i) {
            xv2.m8669l("Ciphertext is too short.");
            return null;
        }
        if (!jp3.m4563b(bArr3, bArr)) {
            xv2.m8669l("Invalid ciphertext (output prefix mismatch)");
            return null;
        }
        byte[] bArr4 = new byte[0];
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i);
        sy2 sy2Var = this.f15643a;
        sy2 sy2Var2 = this.f15644b;
        ii3 ii3Var = this.f15645c;
        ym3 ym3Var = this.f15646d;
        switch (sy2Var2.f12163a) {
            case 25:
                byte[] bArrM7231b = ((sa3) sy2Var.f12164b).m7231b();
                ma3 ma3Var = (ma3) sy2Var2.f12164b;
                ECPrivateKey eCPrivateKeyM2550i0 = e20.m2550i0(ma3Var, bArrM7231b);
                na3 na3Var = na3.f8341a;
                ECParameterSpec eCParameterSpecM2556l0 = e20.m2556l0(ma3Var);
                ECPublicKeySpec eCPublicKeySpec = new ECPublicKeySpec(e20.m2558m0(eCParameterSpecM2556l0.getCurve(), na3Var, bArrCopyOfRange), eCParameterSpecM2556l0);
                ja2 ja2Var = ja2.f6095r;
                List list = Collections.EMPTY_LIST;
                byte[] bArrM2560n0 = e20.m2560n0(eCPrivateKeyM2550i0, (ECPublicKey) ((KeyFactory) ja2Var.m4424E("EC")).generatePublic(eCPublicKeySpec));
                byte[] bArrM6255w = AbstractC0694on.m6255w(bArrCopyOfRange, ((sa3) sy2Var.f12165c).m7231b());
                byte[] bArrM6255w2 = AbstractC0694on.m6255w(dn3.f3078m, sy2Var2.m7398z());
                ii3 ii3Var2 = (ii3) sy2Var2.f12165c;
                int macLength = Mac.getInstance(ii3Var2.f5603b).getMacLength();
                byte[] bArr5 = dn3.f3080o;
                Charset charset = jp3.f6313a;
                bArrM4109b = ii3Var2.m4109b(macLength, ii3Var2.m4110c(AbstractC0694on.m6255w(bArr5, bArrM6255w2, "eae_prk".getBytes(charset), bArrM2560n0), null), AbstractC0694on.m6255w(dn3.m2290c(2, macLength), bArr5, bArrM6255w2, "shared_secret".getBytes(charset), bArrM6255w));
                break;
            default:
                byte[] bArrMo3796a = ((hn3) sy2Var2.f12165c).mo3796a(((sa3) sy2Var.f12164b).m7231b(), bArrCopyOfRange);
                byte[] bArrM6255w3 = AbstractC0694on.m6255w(bArrCopyOfRange, ((sa3) sy2Var.f12165c).m7231b());
                byte[] bArrM6255w4 = AbstractC0694on.m6255w(dn3.f3078m, dn3.f3067b);
                ii3 ii3Var3 = (ii3) sy2Var2.f12164b;
                int macLength2 = Mac.getInstance(ii3Var3.f5603b).getMacLength();
                byte[] bArr6 = dn3.f3080o;
                Charset charset2 = jp3.f6313a;
                bArrM4109b = ii3Var3.m4109b(macLength2, ii3Var3.m4110c(AbstractC0694on.m6255w(bArr6, bArrM6255w4, "eae_prk".getBytes(charset2), bArrMo3796a), null), AbstractC0694on.m6255w(dn3.m2290c(2, macLength2), bArr6, bArrM6255w4, "shared_secret".getBytes(charset2), bArrM6255w3));
                break;
        }
        byte[] bArr7 = dn3.f3066a;
        byte[] bArrM6255w5 = AbstractC0694on.m6255w(dn3.f3079n, sy2Var2.m7398z(), ii3Var.m4108a(), ym3Var.zzb());
        byte[] bArr8 = dn3.f3077l;
        byte[] bArr9 = o51.f8857n;
        byte[] bArr10 = dn3.f3080o;
        Charset charset3 = jp3.f6313a;
        byte[] bArrM6255w6 = AbstractC0694on.m6255w(bArr7, ii3Var.m4110c(AbstractC0694on.m6255w(bArr10, bArrM6255w5, "psk_id_hash".getBytes(charset3), bArr9), bArr8), ii3Var.m4110c(AbstractC0694on.m6255w(bArr10, bArrM6255w5, "info_hash".getBytes(charset3), bArr4), bArr8));
        byte[] bArrM4110c = ii3Var.m4110c(AbstractC0694on.m6255w(bArr10, bArrM6255w5, "secret".getBytes(charset3), bArr9), bArrM4109b);
        int iZza = ym3Var.zza();
        byte[] bArrM4109b2 = ii3Var.m4109b(iZza, bArrM4110c, AbstractC0694on.m6255w(dn3.m2290c(2, iZza), bArr10, bArrM6255w5, "key".getBytes(charset3), bArrM6255w6));
        byte[] bArrM4109b3 = ii3Var.m4109b(12, bArrM4110c, AbstractC0694on.m6255w(dn3.m2290c(2, 12), bArr10, bArrM6255w5, "base_nonce".getBytes(charset3), bArrM6255w6));
        BigInteger bigInteger = BigInteger.ONE;
        o51 o51Var = new o51(bArrM4109b2, bArrM4109b3, bigInteger.shiftLeft(96).subtract(bigInteger), ym3Var);
        byte[] bArr11 = f15642g;
        ym3 ym3Var2 = (ym3) o51Var.f8859b;
        synchronized (o51Var) {
            bArrM6256x = AbstractC0694on.m6256x(bArrM4109b3, AbstractC0694on.m6254v((BigInteger) o51Var.f8861d, 12));
            if (((BigInteger) o51Var.f8861d).compareTo((BigInteger) o51Var.f8860c) >= 0) {
                throw new GeneralSecurityException("message limit reached");
            }
            o51Var.f8861d = ((BigInteger) o51Var.f8861d).add(bigInteger);
        }
        return ym3Var2.mo2402e(bArrM4109b2, bArrM6256x, bArr, i, bArr11);
    }
}
