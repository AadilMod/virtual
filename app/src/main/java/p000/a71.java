package p000;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class a71 {

    /* JADX INFO: renamed from: a */
    public static final Charset f92a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f93b;

    static {
        Charset.forName("US-ASCII");
        f92a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f93b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C0996wr(bArr, 0, 0, false).mo1169e(0);
        } catch (g81 e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m104a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0933v1.m7865l(str);
    }

    /* JADX INFO: renamed from: b */
    public static int m105b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
