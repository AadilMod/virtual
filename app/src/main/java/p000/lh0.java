package p000;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class lh0 extends InputStream {

    /* JADX INFO: renamed from: c */
    public static final ArrayDeque f7241c = new ArrayDeque(0);

    /* JADX INFO: renamed from: a */
    public p42 f7242a;

    /* JADX INFO: renamed from: b */
    public IOException f7243b;

    @Override // java.io.InputStream
    public final int available() {
        return this.f7242a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f7242a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.f7242a.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f7242a.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f7242a.read();
        } catch (IOException e) {
            this.f7243b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f7242a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        try {
            return this.f7242a.skip(j);
        } catch (IOException e) {
            this.f7243b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f7242a.read(bArr);
        } catch (IOException e) {
            this.f7243b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.f7242a.read(bArr, i, i2);
        } catch (IOException e) {
            this.f7243b = e;
            throw e;
        }
    }
}
