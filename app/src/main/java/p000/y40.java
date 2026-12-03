package p000;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class y40 implements a50, tu1 {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f14714a;

    public y40() {
        this.f14714a = ByteBuffer.allocate(8);
    }

    @Override // p000.tu1
    /* JADX INFO: renamed from: a */
    public void mo7229a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l = (Long) obj;
        messageDigest.update(bArr);
        synchronized (this.f14714a) {
            this.f14714a.position(0);
            messageDigest.update(this.f14714a.putLong(l.longValue()).array());
        }
    }

    @Override // p000.a50
    /* JADX INFO: renamed from: b */
    public int mo88b(byte[] bArr, int i) {
        ByteBuffer byteBuffer = this.f14714a;
        int iMin = Math.min(i, byteBuffer.remaining());
        if (iMin == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, iMin);
        return iMin;
    }

    @Override // p000.a50
    /* JADX INFO: renamed from: d */
    public short mo89d() throws z40 {
        ByteBuffer byteBuffer = this.f14714a;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new z40();
    }

    @Override // p000.a50
    /* JADX INFO: renamed from: m */
    public int mo90m() {
        return mo89d() | (mo89d() << 8);
    }

    @Override // p000.a50
    public long skip(long j) {
        ByteBuffer byteBuffer = this.f14714a;
        int iMin = (int) Math.min(byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    public y40(ByteBuffer byteBuffer) {
        this.f14714a = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
