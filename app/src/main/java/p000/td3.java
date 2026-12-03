package p000;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class td3 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f12354a;

    static {
        byte[] bArr = new byte[0];
        f12354a = bArr;
        ByteBuffer.wrap(bArr);
        AbstractC0370g1.m3224d(bArr, 0, 0);
    }

    /* JADX INFO: renamed from: a */
    public static int m7497a(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    /* JADX INFO: renamed from: b */
    public static void m7498b() {
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
