package p000;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public abstract class k73 {

    /* JADX INFO: renamed from: a */
    public static final SecureRandom f6658a = new SecureRandom();

    /* JADX INFO: renamed from: a */
    public static String m4700a() {
        byte[] bArr = new byte[16];
        f6658a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
