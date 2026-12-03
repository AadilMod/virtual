package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class yk3 implements ve3 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f15015d = f40.m2920a0("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");

    /* JADX INFO: renamed from: e */
    public static final byte[] f15016e = f40.m2920a0("070000004041424344454647");

    /* JADX INFO: renamed from: f */
    public static final byte[] f15017f = f40.m2920a0("a0784d7a4716f3feb4f64e7f4b39bf04");

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f15018a;

    /* JADX INFO: renamed from: b */
    public final byte[] f15019b;

    /* JADX INFO: renamed from: c */
    public final Provider f15020c;

    public yk3(byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f15018a = new SecretKeySpec(bArr, "ChaCha20");
        this.f15019b = bArr2;
        this.f15020c = provider;
    }

    /* JADX INFO: renamed from: c */
    public static Cipher m8876c() {
        ja2 ja2Var = ja2.f6091n;
        List list = Collections.EMPTY_LIST;
        Cipher cipher = (Cipher) ja2Var.m4424E("ChaCha20-Poly1305");
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f15016e);
            byte[] bArr = f15015d;
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            byte[] bArr2 = f15017f;
            if (cipher.doFinal(bArr2).length == 0) {
                cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
                if (cipher.doFinal(bArr2).length == 0) {
                    return cipher;
                }
            }
        } catch (GeneralSecurityException unused) {
        }
        xv2.m8669l("JCE does not support algorithm: ChaCha20-Poly1305");
        return null;
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: a */
    public final byte[] mo2779a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0933v1.m7865l("ciphertext is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.f15019b;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        if (!jp3.m4563b(bArr3, bArr)) {
            xv2.m8669l("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArr4 = new byte[12];
        System.arraycopy(bArr, length2, bArr4, 0, 12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f15020c);
        cipher.init(2, this.f15018a, ivParameterSpec);
        return cipher.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: b */
    public final byte[] mo2780b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0933v1.m7865l("plaintext is null");
            return null;
        }
        byte[] bArrM3459a = gp3.m3459a(12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrM3459a);
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f15020c);
        cipher.init(1, this.f15018a, ivParameterSpec);
        int length = bArr.length;
        int outputSize = cipher.getOutputSize(length);
        byte[] bArr3 = this.f15019b;
        int length2 = bArr3.length;
        if (outputSize > 2147483635 - length2) {
            xv2.m8669l("plaintext too long");
            return null;
        }
        int i = length2 + 12;
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, i + outputSize);
        System.arraycopy(bArrM3459a, 0, bArrCopyOf, length2, 12);
        if (cipher.doFinal(bArr, 0, length, bArrCopyOf, i) == outputSize) {
            return bArrCopyOf;
        }
        xv2.m8669l("not enough data written");
        return null;
    }
}
