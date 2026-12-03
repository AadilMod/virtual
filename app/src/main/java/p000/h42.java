package p000;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class h42 extends InputStream implements sa1 {

    /* JADX INFO: renamed from: a */
    public AbstractC0969w0 f4829a;

    @Override // java.io.InputStream
    public final int available() {
        return this.f4829a.mo730B();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f4829a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.f4829a.mo1207g();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f4829a.mo1208w();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        AbstractC0969w0 abstractC0969w0 = this.f4829a;
        if (abstractC0969w0.mo730B() == 0) {
            return -1;
        }
        int iMin = Math.min(abstractC0969w0.mo730B(), i2);
        abstractC0969w0.mo734z(bArr, i, iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.f4829a.mo1201C();
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        AbstractC0969w0 abstractC0969w0 = this.f4829a;
        int iMin = (int) Math.min(abstractC0969w0.mo730B(), j);
        abstractC0969w0.mo731D(iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public final int read() {
        AbstractC0969w0 abstractC0969w0 = this.f4829a;
        if (abstractC0969w0.mo730B() == 0) {
            return -1;
        }
        return abstractC0969w0.mo729A();
    }
}
