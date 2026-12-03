package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class xk3 implements ve3 {

    /* JADX INFO: renamed from: c */
    public static final byte[] f14474c = f40.m2920a0("7a806c");

    /* JADX INFO: renamed from: d */
    public static final byte[] f14475d = f40.m2920a0("46bb91c3c5");

    /* JADX INFO: renamed from: e */
    public static final byte[] f14476e = f40.m2920a0("36864200e0eaf5284d884a0e77d31646");

    /* JADX INFO: renamed from: f */
    public static final byte[] f14477f = f40.m2920a0("bae8e37fc83441b16034566b");

    /* JADX INFO: renamed from: g */
    public static final byte[] f14478g = f40.m2920a0("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f14479a;

    /* JADX INFO: renamed from: b */
    public final byte[] f14480b;

    public xk3(byte[] bArr, byte[] bArr2) throws InvalidAlgorithmParameterException {
        this.f14480b = bArr2;
        wx0.m8376O(bArr.length);
        this.f14479a = new SecretKeySpec(bArr, "AES");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8609c(Cipher cipher) {
        try {
            byte[] bArr = f14477f;
            cipher.init(2, new SecretKeySpec(f14476e, "AES"), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(f14475d);
            byte[] bArr2 = f14478g;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), f14474c);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: a */
    public final byte[] mo2779a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f14480b;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        if (!jp3.m4563b(bArr3, bArr)) {
            xv2.m8669l("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        Cipher cipherM3422d = gl3.m3422d();
        cipherM3422d.init(2, this.f14479a, new GCMParameterSpec(128, bArr, length2, 12));
        return cipherM3422d.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: b */
    public final byte[] mo2780b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher cipherM3422d = gl3.m3422d();
        int length = bArr.length;
        byte[] bArr3 = this.f14480b;
        int length2 = bArr3.length;
        if (length > 2147483619 - length2) {
            xv2.m8669l("plaintext too long");
            return null;
        }
        int i = length2 + 12;
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, i + length + 16);
        byte[] bArrM3459a = gp3.m3459a(12);
        System.arraycopy(bArrM3459a, 0, bArrCopyOf, length2, 12);
        cipherM3422d.init(1, this.f14479a, new GCMParameterSpec(128, bArrM3459a, 0, bArrM3459a.length));
        int iDoFinal = cipherM3422d.doFinal(bArr, 0, length, bArrCopyOf, i);
        if (iDoFinal == length + 16) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException(li2.m5066g("encryption failed; AES-GCM-SIV tag must be 16 bytes, but got only ", iDoFinal - length, " bytes"));
    }
}
