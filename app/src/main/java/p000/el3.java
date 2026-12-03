package p000;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class el3 implements ve3 {

    /* JADX INFO: renamed from: a */
    public final byte[] f3569a;

    /* JADX INFO: renamed from: b */
    public final int f3570b;

    /* JADX INFO: renamed from: c */
    public final eq3 f3571c;

    public el3(byte[] bArr, sa3 sa3Var, int i) {
        this.f3571c = do0.m2297K(cq3.m1800O(dq3.m2352b(bArr.length), new z42(sa3.m7230a(bArr))));
        this.f3569a = sa3Var.m7231b();
        this.f3570b = i;
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: a */
    public final byte[] mo2779a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0933v1.m7865l("ciphertext is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.f3569a;
        int length2 = bArr3.length;
        int i = this.f3570b + length2;
        if (length < i + 28) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        if (!jp3.m4563b(bArr3, bArr)) {
            xv2.m8669l("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArrM2781c = m2781c(Arrays.copyOfRange(bArr, length2, i));
        if (!xk1.m8579O(2)) {
            xv2.m8669l("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return null;
        }
        int i2 = i + 12;
        return k61.m4686y(Arrays.copyOfRange(bArr, i, i2), bArr, i2, qk3.m6780b(bArrM2781c));
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: b */
    public final byte[] mo2780b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0933v1.m7865l("plaintext is null");
            return null;
        }
        int i = this.f3570b;
        int i2 = i + 12;
        byte[] bArrM3459a = gp3.m3459a(i2);
        byte[] bArrCopyOf = Arrays.copyOf(bArrM3459a, i);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM3459a, i, i2);
        byte[] bArrM2781c = m2781c(bArrCopyOf);
        if (!xk1.m8579O(2)) {
            xv2.m8669l("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return null;
        }
        SecretKeySpec secretKeySpecM6780b = qk3.m6780b(bArrM2781c);
        byte[] bArr3 = this.f3569a;
        int length = bArr3.length;
        int length2 = bArrCopyOfRange.length;
        int i3 = i + length + length2;
        if (length2 != 12) {
            xv2.m8669l("iv is wrong size");
            return null;
        }
        GCMParameterSpec gCMParameterSpecM6779a = qk3.m6779a(bArrCopyOfRange, 0, 12);
        Cipher cipher = (Cipher) qk3.f11035a.get();
        cipher.init(1, secretKeySpecM6780b, gCMParameterSpecM6779a);
        int length3 = bArr.length;
        int outputSize = cipher.getOutputSize(length3);
        if (outputSize > Integer.MAX_VALUE - i3) {
            xv2.m8669l("plaintext too long");
            return null;
        }
        byte[] bArr4 = new byte[i3 + outputSize];
        if (cipher.doFinal(bArr, 0, length3, bArr4, i3) != outputSize) {
            xv2.m8669l("not enough data written");
            return null;
        }
        System.arraycopy(bArr3, 0, bArr4, 0, length);
        System.arraycopy(bArrM3459a, 0, bArr4, length, bArrM3459a.length);
        return bArr4;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m2781c(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr3 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int length = bArr.length;
        if (length > 12 || length < 8) {
            xv2.m8669l("invalid salt size");
            return null;
        }
        System.arraycopy(bArr, 0, bArr2, 4, length);
        System.arraycopy(bArr, 0, bArr3, 4, length);
        byte[] bArr4 = new byte[32];
        eq3 eq3Var = this.f3571c;
        System.arraycopy(eq3Var.mo1149b(bArr2, 16), 0, bArr4, 0, 16);
        System.arraycopy(eq3Var.mo1149b(bArr3, 16), 0, bArr4, 16, 16);
        return bArr4;
    }
}
