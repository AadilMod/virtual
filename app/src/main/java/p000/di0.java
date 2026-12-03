package p000;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class di0 extends FilterInputStream {

    /* JADX INFO: renamed from: c */
    public static final byte[] f3005c = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* JADX INFO: renamed from: d */
    public static final int f3006d = 31;

    /* JADX INFO: renamed from: a */
    public final byte f3007a;

    /* JADX INFO: renamed from: b */
    public int f3008b;

    public di0(InputStream inputStream, int i) {
        super(inputStream);
        if (i < -1 || i > 8) {
            pt1.m6581o(hl0.m3740e(i, "Cannot add invalid orientation: "));
            throw null;
        }
        this.f3007a = (byte) i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4 = this.f3008b;
        int i5 = f3006d;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.f3007a;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int iMin = Math.min(i5 - i4, i2);
            System.arraycopy(f3005c, this.f3008b - 2, bArr, i, iMin);
            i3 = iMin;
        }
        if (i3 > 0) {
            this.f3008b += i3;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            this.f3008b = (int) (((long) this.f3008b) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i;
        int i2;
        int i3 = this.f3008b;
        if (i3 < 2 || i3 > (i2 = f3006d)) {
            i = super.read();
        } else if (i3 == i2) {
            i = this.f3007a;
        } else {
            i = f3005c[i3 - 2] & 255;
        }
        if (i != -1) {
            this.f3008b++;
        }
        return i;
    }
}
