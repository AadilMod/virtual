package p000;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class en3 implements cf3 {

    /* JADX INFO: renamed from: a */
    public final cf3 f3586a;

    /* JADX INFO: renamed from: b */
    public final byte[] f3587b;

    public en3(cf3 cf3Var, byte[] bArr) {
        this.f3586a = cf3Var;
        this.f3587b = bArr;
    }

    @Override // p000.cf3
    /* JADX INFO: renamed from: a */
    public final byte[] mo1386a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f3587b;
        int length = bArr3.length;
        cf3 cf3Var = this.f3586a;
        if (length == 0) {
            return cf3Var.mo1386a(bArr, null);
        }
        if (jp3.m4563b(bArr3, bArr)) {
            return cf3Var.mo1386a(Arrays.copyOfRange(bArr, length, bArr.length), null);
        }
        xv2.m8669l("Invalid ciphertext (output prefix mismatch)");
        return null;
    }
}
