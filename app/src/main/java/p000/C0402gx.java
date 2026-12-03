package p000;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: gx */
/* JADX INFO: loaded from: classes.dex */
public final class C0402gx extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final long f4715a;

    /* JADX INFO: renamed from: b */
    public int f4716b;

    public C0402gx(InputStream inputStream, long j) {
        super(inputStream);
        this.f4715a = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.f4715a - ((long) this.f4716b), ((FilterInputStream) this).in.available());
    }

    /* JADX INFO: renamed from: f */
    public final void m3531f(int i) throws IOException {
        int i2 = this.f4716b;
        if (i >= 0) {
            this.f4716b = i2 + i;
            return;
        }
        long j = this.f4715a;
        if (j - ((long) i2) <= 0) {
            return;
        }
        throw new IOException("Failed to read all expected data, expected: " + j + ", but read: " + this.f4716b);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i;
        i = super.read();
        m3531f(i >= 0 ? 1 : -1);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        i3 = super.read(bArr, i, i2);
        m3531f(i3);
        return i3;
    }
}
