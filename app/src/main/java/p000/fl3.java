package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class fl3 implements ve3 {

    /* JADX INFO: renamed from: a */
    public final byte[] f4029a;

    /* JADX INFO: renamed from: b */
    public final byte[] f4030b;

    /* JADX INFO: renamed from: c */
    public final Provider f4031c;

    public fl3(byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f4029a = bArr;
        this.f4030b = bArr2;
        this.f4031c = provider;
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: a */
    public final byte[] mo2779a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0933v1.m7865l("ciphertext is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.f4030b;
        int length2 = bArr3.length;
        if (length < length2 + 40) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        if (!jp3.m4563b(bArr3, bArr)) {
            xv2.m8669l("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArr4 = new byte[24];
        System.arraycopy(bArr, length2, bArr4, 0, 24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(zk3.m9220c(this.f4029a, bArr4), "ChaCha20");
        byte[] bArr5 = new byte[12];
        System.arraycopy(bArr4, 16, bArr5, 4, 8);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr5);
        byte[] bArr6 = yk3.f15015d;
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f4031c);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr, length2 + 24, (length - length2) - 24);
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: b */
    public final byte[] mo2780b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0933v1.m7865l("plaintext is null");
            return null;
        }
        byte[] bArrM3459a = gp3.m3459a(24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(zk3.m9220c(this.f4029a, bArrM3459a), "ChaCha20");
        byte[] bArr3 = new byte[12];
        System.arraycopy(bArrM3459a, 16, bArr3, 4, 8);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        byte[] bArr4 = yk3.f15015d;
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f4031c);
        cipher.init(1, secretKeySpec, ivParameterSpec);
        int length = bArr.length;
        int outputSize = cipher.getOutputSize(length);
        byte[] bArr5 = this.f4030b;
        int length2 = bArr5.length;
        if (outputSize > 2147483623 - length2) {
            xv2.m8669l("plaintext too long");
            return null;
        }
        int i = length2 + 24;
        byte[] bArrCopyOf = Arrays.copyOf(bArr5, i + outputSize);
        System.arraycopy(bArrM3459a, 0, bArrCopyOf, length2, 24);
        if (cipher.doFinal(bArr, 0, length, bArrCopyOf, i) == outputSize) {
            return bArrCopyOf;
        }
        xv2.m8669l("not enough data written");
        return null;
    }
}
