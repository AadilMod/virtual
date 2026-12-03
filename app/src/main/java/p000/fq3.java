package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class fq3 implements eq3 {

    /* JADX INFO: renamed from: d */
    public static final gj0 f4164d = new gj0(12);

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f4165a;

    /* JADX INFO: renamed from: b */
    public final byte[] f4166b;

    /* JADX INFO: renamed from: c */
    public final byte[] f4167c;

    public fq3(byte[] bArr) throws GeneralSecurityException {
        wx0.m8376O(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f4165a = secretKeySpec;
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Can not use AES-CMAC in FIPS-mode.");
            throw null;
        }
        Cipher cipher = (Cipher) f4164d.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrM2298L = do0.m2298L(cipher.doFinal(new byte[16]));
        this.f4166b = bArrM2298L;
        this.f4167c = do0.m2298L(bArrM2298L);
    }

    @Override // p000.eq3
    /* JADX INFO: renamed from: b */
    public final byte[] mo1149b(byte[] bArr, int i) throws GeneralSecurityException {
        byte[] bArrM6256x;
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Can not use AES-CMAC in FIPS-mode.");
            return null;
        }
        Cipher cipher = (Cipher) f4164d.get();
        cipher.init(1, this.f4165a);
        int length = bArr.length;
        int i2 = length != 0 ? 1 + ((length - 1) >> 4) : 1;
        int i3 = i2 - 1;
        int i4 = i3 * 16;
        if (i2 * 16 == length) {
            bArrM6256x = AbstractC0694on.m6257y(bArr, i4, this.f4166b, 16);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, length);
            int length2 = bArrCopyOfRange.length;
            if (length2 >= 16) {
                pt1.m6581o("x must be smaller than a block.");
                return null;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[length2] = -128;
            bArrM6256x = AbstractC0694on.m6256x(bArrCopyOf, this.f4167c);
        }
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = i5 * 16;
            for (int i7 = 0; i7 < 16; i7++) {
                bArr3[i7] = (byte) (bArr2[i7] ^ bArr[i7 + i6]);
            }
            if (cipher.doFinal(bArr3, 0, 16, bArr2) != 16) {
                C0933v1.m7860g("Cipher didn't write full block");
                return null;
            }
        }
        for (int i8 = 0; i8 < 16; i8++) {
            bArr3[i8] = (byte) (bArr2[i8] ^ bArrM6256x[i8]);
        }
        if (cipher.doFinal(bArr3, 0, 16, bArr2) == 16) {
            return i == 16 ? bArr2 : Arrays.copyOf(bArr2, i);
        }
        C0933v1.m7860g("Cipher didn't write full block");
        return null;
    }
}
