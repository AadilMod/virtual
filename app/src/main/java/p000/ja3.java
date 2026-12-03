package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ja3 implements bf3 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f6098d = new byte[16];

    /* JADX INFO: renamed from: e */
    public static final byte[] f6099e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* JADX INFO: renamed from: f */
    public static final gj0 f6100f = new gj0(6);

    /* JADX INFO: renamed from: a */
    public final eq3 f6101a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6102b;

    /* JADX INFO: renamed from: c */
    public final byte[] f6103c;

    public ja3(byte[] bArr, sa3 sa3Var) throws GeneralSecurityException {
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Can not use AES-SIV in FIPS-mode.");
            throw null;
        }
        int length = bArr.length;
        if (length != 32 && length != 64) {
            throw new InvalidKeyException(li2.m5066g("invalid key size: ", length, " bytes; key must have 32 or 64 bytes"));
        }
        int i = length >> 1;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i);
        this.f6102b = Arrays.copyOfRange(bArr, i, length);
        this.f6101a = do0.m2297K(cq3.m1800O(dq3.m2352b(bArrCopyOfRange.length), new z42(sa3.m7230a(bArrCopyOfRange))));
        this.f6103c = sa3Var.m7231b();
    }
}
