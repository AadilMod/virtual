package p000;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class ga3 {

    /* JADX INFO: renamed from: d */
    public static final gj0 f4416d = new gj0(4);

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f4417a;

    /* JADX INFO: renamed from: b */
    public final int f4418b;

    /* JADX INFO: renamed from: c */
    public final int f4419c;

    public ga3(byte[] bArr, int i) throws GeneralSecurityException {
        if (!xk1.m8579O(2)) {
            xv2.m8669l("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        wx0.m8376O(bArr.length);
        this.f4417a = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) f4416d.get()).getBlockSize();
        this.f4419c = blockSize;
        if (i <= blockSize) {
            this.f4418b = i;
        } else {
            xv2.m8669l("invalid IV size");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3304a(byte[] bArr, int i, int i2, byte[] bArr2, int i3, byte[] bArr3, boolean z) {
        Cipher cipher = (Cipher) f4416d.get();
        byte[] bArr4 = new byte[this.f4419c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f4418b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f4417a;
        if (z) {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } else {
            cipher.init(2, secretKeySpec, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i, i2, bArr2, i3) == i2) {
            return;
        }
        xv2.m8669l("stored output's length does not match input's length");
    }
}
