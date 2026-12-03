package p000;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class z61 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f15270a;

    /* JADX INFO: renamed from: b */
    public static final ByteBuffer f15271b;

    static {
        byte[] bArr = new byte[0];
        f15270a = bArr;
        f15271b = ByteBuffer.wrap(bArr);
        AbstractC0044as.m614l(bArr, 0, 0, false);
    }

    /* JADX INFO: renamed from: a */
    public static int m9077a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* JADX INFO: renamed from: b */
    public static int m9078b(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    /* JADX INFO: renamed from: c */
    public static void m9079c() {
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
