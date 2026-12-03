package p000;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class oa3 implements ve3 {

    /* JADX INFO: renamed from: a */
    public final ga3 f8917a;

    /* JADX INFO: renamed from: b */
    public final ra3 f8918b;

    /* JADX INFO: renamed from: c */
    public final int f8919c;

    /* JADX INFO: renamed from: d */
    public final byte[] f8920d;

    public oa3(ga3 ga3Var, ra3 ra3Var, int i, byte[] bArr) {
        this.f8917a = ga3Var;
        this.f8918b = ra3Var;
        this.f8919c = i;
        this.f8920d = bArr;
    }

    /* JADX INFO: renamed from: c */
    public static oa3 m5830c(fi3 fi3Var) {
        byte[] bArrM7231b = ((sa3) fi3Var.f3995j.f15249a).m7231b();
        ki3 ki3Var = fi3Var.f3994i;
        ga3 ga3Var = new ga3(bArrM7231b, ki3Var.f6799c);
        String strValueOf = String.valueOf(ki3Var.f6802f);
        rn1 rn1Var = new rn1("HMAC".concat(strValueOf), new SecretKeySpec(((sa3) fi3Var.f3996k.f15249a).m7231b(), "HMAC"));
        int i = ki3Var.f6800d;
        return new oa3(ga3Var, new ra3(rn1Var, i), i, fi3Var.f3997l.m7231b());
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: a */
    public final byte[] mo2779a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f8920d;
        int length2 = bArr3.length;
        int i = this.f8919c;
        if (length < i + length2) {
            xv2.m8669l("Decryption failed (ciphertext too short).");
            return null;
        }
        if (!jp3.m4563b(bArr3, bArr)) {
            xv2.m8669l("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        int i2 = length - i;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i2);
        if (!MessageDigest.isEqual(this.f8918b.m6936a(AbstractC0694on.m6255w(bArr2 == null ? new byte[0] : bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(0L).array(), 8))), Arrays.copyOfRange(bArr, i2, length))) {
            xv2.m8669l("invalid MAC");
            return null;
        }
        int length3 = bArrCopyOfRange.length;
        ga3 ga3Var = this.f8917a;
        int i3 = ga3Var.f4418b;
        if (length3 < i3) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        byte[] bArr4 = new byte[i3];
        System.arraycopy(bArrCopyOfRange, 0, bArr4, 0, i3);
        int i4 = length3 - i3;
        byte[] bArr5 = new byte[i4];
        ga3Var.m3304a(bArrCopyOfRange, i3, i4, bArr5, 0, bArr4, false);
        return bArr5;
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: b */
    public final byte[] mo2780b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ga3 ga3Var = this.f8917a;
        int i = ga3Var.f4418b;
        int length = bArr.length;
        int i2 = Integer.MAX_VALUE - i;
        if (length > i2) {
            throw new GeneralSecurityException(hl0.m3740e(i2, "plaintext length can not exceed "));
        }
        byte[] bArr3 = new byte[i + length];
        byte[] bArrM3459a = gp3.m3459a(i);
        System.arraycopy(bArrM3459a, 0, bArr3, 0, i);
        ga3Var.m3304a(bArr, 0, length, bArr3, i, bArrM3459a, true);
        return AbstractC0694on.m6255w(this.f8920d, bArr3, this.f8918b.m6936a(AbstractC0694on.m6255w(new byte[0], bArr3, Arrays.copyOf(ByteBuffer.allocate(8).putLong(0L).array(), 8))));
    }
}
