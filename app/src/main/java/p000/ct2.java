package p000;

import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class ct2 {

    /* JADX INFO: renamed from: a */
    public static final Logger f2564a = Logger.getLogger(ct2.class.getName());

    /* JADX INFO: renamed from: b */
    public static final byte[] f2565b = "-bin".getBytes(StandardCharsets.US_ASCII);

    /* JADX INFO: renamed from: a */
    public static boolean m1892a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i = length; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i - length]) {
                return false;
            }
        }
        return true;
    }
}
