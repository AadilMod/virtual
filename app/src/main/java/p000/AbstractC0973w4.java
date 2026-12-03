package p000;

import android.crypto.hpke.Message;
import android.net.ssl.EchConfigMismatchException;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: w4 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0973w4 {
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Message m8133c(byte[] bArr, byte[] bArr2) {
        return new Message(bArr, bArr2);
    }

    /* JADX INFO: renamed from: f */
    public static /* bridge */ /* synthetic */ EchConfigMismatchException m8136f(SSLException sSLException) {
        return (EchConfigMismatchException) sSLException;
    }

    /* JADX INFO: renamed from: i */
    public static /* bridge */ /* synthetic */ boolean m8139i(SSLException sSLException) {
        return sSLException instanceof EchConfigMismatchException;
    }
}
