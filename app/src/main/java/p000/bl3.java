package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class bl3 extends AbstractC0746q1 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f1339c;

    public bl3(byte[] bArr, int i) throws GeneralSecurityException {
        this.f1339c = i;
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        this.f10621a = mo1100r(bArr, 1);
        this.f10622b = mo1100r(bArr, 0);
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: r */
    public final AbstractC0081bs mo1100r(byte[] bArr, int i) {
        switch (this.f1339c) {
            case 0:
                return new al3(bArr, i, 0);
            default:
                return new al3(bArr, i, 1);
        }
    }
}
