package p000;

import android.crypto.hpke.Hpke;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class mn3 implements cf3 {

    /* JADX INFO: renamed from: e */
    public static final byte[] f7934e = new byte[0];

    /* JADX INFO: renamed from: f */
    public static final byte[] f7935f;

    /* JADX INFO: renamed from: g */
    public static final byte[] f7936g;

    /* JADX INFO: renamed from: a */
    public final PrivateKey f7937a;

    /* JADX INFO: renamed from: b */
    public final String f7938b;

    /* JADX INFO: renamed from: c */
    public final int f7939c;

    /* JADX INFO: renamed from: d */
    public final byte[] f7940d;

    static {
        Charset charset = StandardCharsets.UTF_8;
        f7935f = "Workload".getBytes(charset);
        f7936g = "ContextInfo".getBytes(charset);
    }

    public /* synthetic */ mn3(PrivateKey privateKey, String str, int i, byte[] bArr) {
        this.f7937a = privateKey;
        this.f7938b = str;
        this.f7939c = i;
        this.f7940d = bArr;
    }

    @Override // p000.cf3
    /* JADX INFO: renamed from: a */
    public final byte[] mo1386a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f7940d;
        int length = bArr3.length;
        int length2 = bArr.length;
        int i = this.f7939c + length;
        if (length2 < i) {
            xv2.m8669l("Ciphertext is too short");
            return null;
        }
        if (!jp3.m4563b(bArr3, bArr)) {
            xv2.m8669l("Invalid ciphertext (output prefix mismatch)");
            return null;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length, i);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i, length2);
        return Hpke.getInstance(this.f7938b).open(this.f7937a, bArr2, AbstractC0973w4.m8133c(bArrCopyOfRange, bArrCopyOfRange2), f7934e);
    }
}
