package p000;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class hp1 {

    /* JADX INFO: renamed from: d */
    public long f5123d;

    /* JADX INFO: renamed from: e */
    public long f5124e;

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f5120a = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);

    /* JADX INFO: renamed from: b */
    public final int f5121b = 16;

    /* JADX INFO: renamed from: c */
    public final int f5122c = 16;

    /* JADX INFO: renamed from: f */
    public int f5125f = 0;

    public hp1(int i) {
        long j = i;
        this.f5123d = j;
        this.f5124e = j;
    }

    /* JADX INFO: renamed from: a */
    public final void m3818a() {
        ByteBuffer byteBuffer = this.f5120a;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= this.f5122c) {
            m3819b(byteBuffer);
        }
        byteBuffer.compact();
    }

    /* JADX INFO: renamed from: b */
    public final void m3819b(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        long j2 = byteBuffer.getLong();
        long jRotateLeft = (Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f5123d;
        this.f5123d = jRotateLeft;
        long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
        long j3 = this.f5124e;
        this.f5123d = ((jRotateLeft2 + j3) * 5) + 1390208809;
        long jRotateLeft3 = (Long.rotateLeft(j2 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j3;
        this.f5124e = jRotateLeft3;
        this.f5124e = ((Long.rotateLeft(jRotateLeft3, 31) + this.f5123d) * 5) + 944331445;
        this.f5125f += 16;
    }
}
