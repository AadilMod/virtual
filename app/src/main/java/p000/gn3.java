package p000;

import java.security.GeneralSecurityException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gn3 implements cf3 {

    /* JADX INFO: renamed from: a */
    public final wo3 f4608a;

    public gn3(wo3 wo3Var) {
        this.f4608a = wo3Var;
    }

    @Override // p000.cf3
    /* JADX INFO: renamed from: a */
    public final byte[] mo1386a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        List listM8302a = this.f4608a.m8302a(bArr);
        for (int i = 0; i < listM8302a.size(); i++) {
            try {
                return ((fn3) listM8302a.get(i)).f4076a.mo1386a(bArr, null);
            } catch (GeneralSecurityException unused) {
            }
        }
        xv2.m8669l("decryption failed");
        return null;
    }
}
