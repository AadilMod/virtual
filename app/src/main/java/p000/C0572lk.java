package p000;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: lk */
/* JADX INFO: loaded from: classes.dex */
public final class C0572lk extends InputStream {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f7314a;

    /* JADX INFO: renamed from: b */
    public int f7315b = -1;

    public C0572lk(ByteBuffer byteBuffer) {
        this.f7314a = byteBuffer;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f7314a.remaining();
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        this.f7315b = this.f7314a.position();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        ByteBuffer byteBuffer = this.f7314a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i2, byteBuffer.remaining());
        byteBuffer.get(bArr, i, iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        int i = this.f7315b;
        if (i == -1) {
            throw new IOException("Cannot reset to unset mark position");
        }
        this.f7314a.position(i);
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        ByteBuffer byteBuffer = this.f7314a;
        if (!byteBuffer.hasRemaining()) {
            return -1L;
        }
        long jMin = Math.min(j, byteBuffer.remaining());
        byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
        return jMin;
    }

    @Override // java.io.InputStream
    public final int read() {
        ByteBuffer byteBuffer = this.f7314a;
        if (byteBuffer.hasRemaining()) {
            return byteBuffer.get() & 255;
        }
        return -1;
    }
}
