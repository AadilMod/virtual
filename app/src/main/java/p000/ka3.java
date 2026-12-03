package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPublicKeySpec;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class ka3 implements cf3 {

    /* JADX INFO: renamed from: a */
    public final ECPrivateKey f6707a;

    /* JADX INFO: renamed from: b */
    public final wz1 f6708b;

    /* JADX INFO: renamed from: c */
    public final String f6709c;

    /* JADX INFO: renamed from: d */
    public final byte[] f6710d;

    /* JADX INFO: renamed from: e */
    public final na3 f6711e;

    /* JADX INFO: renamed from: f */
    public final sm3 f6712f;

    /* JADX INFO: renamed from: g */
    public final byte[] f6713g;

    public ka3(ECPrivateKey eCPrivateKey, byte[] bArr, String str, na3 na3Var, sm3 sm3Var, byte[] bArr2) {
        this.f6707a = eCPrivateKey;
        this.f6708b = new wz1(eCPrivateKey, 11);
        this.f6710d = bArr;
        this.f6709c = str;
        this.f6711e = na3Var;
        this.f6712f = sm3Var;
        this.f6713g = bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static ka3 m4706b(yl3 yl3Var) throws NoSuchAlgorithmException {
        p53 p53Var = la3.f7161a;
        zl3 zl3Var = yl3Var.f15023i;
        ECPrivateKey eCPrivateKeyM2550i0 = e20.m2550i0((ma3) p53Var.m6420b(zl3Var.f15601i.f14490a), AbstractC0694on.m6253u((BigInteger) yl3Var.f15024j.f11874a));
        byte[] bArrM7231b = new byte[0];
        xl3 xl3Var = zl3Var.f15601i;
        sa3 sa3Var = xl3Var.f14495f;
        if (sa3Var != null) {
            bArrM7231b = sa3Var.m7231b();
        }
        return new ka3(eCPrivateKeyM2550i0, bArrM7231b, la3.m5005b(xl3Var.f14491b), (na3) la3.f7162b.m6420b(xl3Var.f14492c), r43.m6910u(xl3Var), zl3Var.f15604l.m7231b());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0095  */
    /* JADX WARN: Code duplicated, block: B:20:0x009a  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d6 A[LOOP:0: B:23:0x00c3->B:25:0x00d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:34:0x00dd A[SYNTHETIC] */
    @Override // p000.cf3
    /* JADX INFO: renamed from: a */
    public final byte[] mo1386a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i;
        int length;
        int i2;
        sm3 sm3Var;
        int iZza;
        byte[] bArrM6255w;
        String str;
        Mac mac;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArrDoFinal;
        int i3;
        int length2;
        int i4;
        byte[] bArr5 = this.f6713g;
        if (!jp3.m4563b(bArr5, bArr)) {
            xv2.m8669l("Invalid ciphertext (output prefix mismatch)");
            return null;
        }
        int iBitLength = (sn3.m7331d(this.f6707a.getParams().getCurve()).subtract(BigInteger.ONE).bitLength() + 7) / 8;
        na3 na3Var = this.f6711e;
        int iOrdinal = na3Var.ordinal();
        int i5 = 1;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    xv2.m8669l("unknown EC point format");
                    return null;
                }
                i = iBitLength + iBitLength;
            }
            length = bArr5.length;
            i2 = i + length;
            if (bArr.length >= i2) {
                xv2.m8669l("ciphertext too short");
                return null;
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length, i2);
            sm3Var = this.f6712f;
            iZza = sm3Var.zza();
            ECPrivateKey eCPrivateKey = (ECPrivateKey) this.f6708b.f14159b;
            ECParameterSpec params = eCPrivateKey.getParams();
            ECPublicKeySpec eCPublicKeySpec = new ECPublicKeySpec(e20.m2558m0(params.getCurve(), na3Var, bArrCopyOfRange), params);
            ja2 ja2Var = ja2.f6095r;
            List list = Collections.EMPTY_LIST;
            bArrM6255w = AbstractC0694on.m6255w(bArrCopyOfRange, e20.m2560n0(eCPrivateKey, (ECPublicKey) ((KeyFactory) ja2Var.m4424E("EC")).generatePublic(eCPublicKeySpec)));
            ja2 ja2Var2 = ja2.f6092o;
            str = this.f6709c;
            mac = (Mac) ja2Var2.m4424E(str);
            if (iZza <= mac.getMacLength() * 255) {
                xv2.m8669l("size too large");
                return null;
            }
            bArr3 = this.f6710d;
            if (bArr3.length == 0) {
                mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
            } else {
                mac.init(new SecretKeySpec(bArr3, str));
            }
            byte[] bArrDoFinal2 = mac.doFinal(bArrM6255w);
            bArr4 = new byte[iZza];
            mac.init(new SecretKeySpec(bArrDoFinal2, str));
            bArrDoFinal = new byte[0];
            i3 = 0;
            while (true) {
                mac.update(bArrDoFinal);
                mac.update((byte[]) null);
                mac.update((byte) i5);
                bArrDoFinal = mac.doFinal();
                length2 = bArrDoFinal.length;
                i4 = i3 + length2;
                if (i4 < iZza) {
                    System.arraycopy(bArrDoFinal, 0, bArr4, i3, iZza - i3);
                    return sm3Var.mo2400a(i2, bArr4, bArr);
                }
                System.arraycopy(bArrDoFinal, 0, bArr4, i3, length2);
                i5++;
                i3 = i4;
            }
        } else {
            iBitLength += iBitLength;
        }
        i = iBitLength + 1;
        length = bArr5.length;
        i2 = i + length;
        if (bArr.length >= i2) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, length, i2);
        sm3Var = this.f6712f;
        iZza = sm3Var.zza();
        ECPrivateKey eCPrivateKey2 = (ECPrivateKey) this.f6708b.f14159b;
        ECParameterSpec params2 = eCPrivateKey2.getParams();
        ECPublicKeySpec eCPublicKeySpec2 = new ECPublicKeySpec(e20.m2558m0(params2.getCurve(), na3Var, bArrCopyOfRange2), params2);
        ja2 ja2Var3 = ja2.f6095r;
        List list2 = Collections.EMPTY_LIST;
        bArrM6255w = AbstractC0694on.m6255w(bArrCopyOfRange2, e20.m2560n0(eCPrivateKey2, (ECPublicKey) ((KeyFactory) ja2Var3.m4424E("EC")).generatePublic(eCPublicKeySpec2)));
        ja2 ja2Var4 = ja2.f6092o;
        str = this.f6709c;
        mac = (Mac) ja2Var4.m4424E(str);
        if (iZza <= mac.getMacLength() * 255) {
            xv2.m8669l("size too large");
            return null;
        }
        bArr3 = this.f6710d;
        if (bArr3.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr3, str));
        }
        byte[] bArrDoFinal3 = mac.doFinal(bArrM6255w);
        bArr4 = new byte[iZza];
        mac.init(new SecretKeySpec(bArrDoFinal3, str));
        bArrDoFinal = new byte[0];
        i3 = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update((byte[]) null);
            mac.update((byte) i5);
            bArrDoFinal = mac.doFinal();
            length2 = bArrDoFinal.length;
            i4 = i3 + length2;
            if (i4 < iZza) {
                System.arraycopy(bArrDoFinal, 0, bArr4, i3, iZza - i3);
                return sm3Var.mo2400a(i2, bArr4, bArr);
            }
            System.arraycopy(bArrDoFinal, 0, bArr4, i3, length2);
            i5++;
            i3 = i4;
        }
    }
}
