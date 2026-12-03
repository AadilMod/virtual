package p000;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class ha3 implements ve3 {

    /* JADX INFO: renamed from: e */
    public static final gj0 f4892e = new gj0(5);

    /* JADX INFO: renamed from: a */
    public final byte[] f4893a;

    /* JADX INFO: renamed from: b */
    public final eq3 f4894b;

    /* JADX INFO: renamed from: c */
    public final SecretKeySpec f4895c;

    /* JADX INFO: renamed from: d */
    public final int f4896d;

    public ha3(int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Can not use AES-EAX in FIPS-mode.");
            throw null;
        }
        if (i != 12 && i != 16) {
            pt1.m6581o("IV size should be either 12 or 16 bytes");
            throw null;
        }
        this.f4896d = i;
        int length = bArr.length;
        wx0.m8376O(length);
        this.f4895c = new SecretKeySpec(bArr, "AES");
        this.f4894b = do0.m2297K(cq3.m1800O(dq3.m2352b(length), new z42(sa3.m7230a(bArr))));
        this.f4893a = bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static ha3 m3671c(ni3 ni3Var) throws GeneralSecurityException {
        if (xk1.m8579O(1)) {
            return new ha3(ni3Var.f8489i.f10350b, ((sa3) ni3Var.f8490j.f15249a).m7231b(), ni3Var.f8491k.m7231b());
        }
        xv2.m8669l("Can not use AES-EAX in FIPS-mode.");
        return null;
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: a */
    public final byte[] mo2779a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f4893a;
        int length2 = bArr3.length;
        int i = this.f4896d;
        int i2 = ((length - length2) - i) - 16;
        if (i2 < 0) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        if (!jp3.m4563b(bArr3, bArr)) {
            xv2.m8669l("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArrM3672d = m3672d(0, bArr, length2, i);
        byte[] bArrM3672d2 = m3672d(1, new byte[0], 0, 0);
        byte[] bArrM3672d3 = m3672d(2, bArr, length2 + i, i2);
        int i3 = length - 16;
        byte b = 0;
        for (int i4 = 0; i4 < 16; i4++) {
            b = (byte) (b | (((bArr[i3 + i4] ^ bArrM3672d2[i4]) ^ bArrM3672d[i4]) ^ bArrM3672d3[i4]));
        }
        if (b != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher = (Cipher) f4892e.get();
        cipher.init(1, this.f4895c, new IvParameterSpec(bArrM3672d));
        return cipher.doFinal(bArr, bArr3.length + i, i2);
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: b */
    public final byte[] mo2780b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f4893a;
        int length = bArr3.length;
        int i = this.f4896d;
        int length2 = bArr.length;
        if (length2 > ((Integer.MAX_VALUE - length) - i) - 16) {
            xv2.m8669l("plaintext too long");
            return null;
        }
        int i2 = length + i;
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, i2 + length2 + 16);
        byte[] bArrM3459a = gp3.m3459a(i);
        System.arraycopy(bArrM3459a, 0, bArrCopyOf, length, i);
        byte[] bArrM3672d = m3672d(0, bArrM3459a, 0, bArrM3459a.length);
        byte[] bArrM3672d2 = m3672d(1, new byte[0], 0, 0);
        Cipher cipher = (Cipher) f4892e.get();
        cipher.init(1, this.f4895c, new IvParameterSpec(bArrM3672d));
        cipher.doFinal(bArr, 0, length2, bArrCopyOf, i2);
        byte[] bArrM3672d3 = m3672d(2, bArrCopyOf, i2, length2);
        int i3 = length + length2 + i;
        for (int i4 = 0; i4 < 16; i4++) {
            bArrCopyOf[i3 + i4] = (byte) ((bArrM3672d2[i4] ^ bArrM3672d[i4]) ^ bArrM3672d3[i4]);
        }
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m3672d(int i, byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3 + 16];
        bArr2[15] = (byte) i;
        System.arraycopy(bArr, i2, bArr2, 16, i3);
        return this.f4894b.mo1149b(bArr2, 16);
    }
}
