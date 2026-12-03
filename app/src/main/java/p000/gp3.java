package p000;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public abstract class gp3 {

    /* JADX INFO: renamed from: a */
    public static final gj0 f4641a = new gj0(11);

    /* JADX INFO: renamed from: a */
    public static byte[] m3459a(int i) {
        byte[] bArr = new byte[i];
        ((SecureRandom) f4641a.get()).nextBytes(bArr);
        return bArr;
    }
}
