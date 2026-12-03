package p000;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class p42 extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public volatile byte[] f10139a;

    /* JADX INFO: renamed from: b */
    public int f10140b;

    /* JADX INFO: renamed from: c */
    public int f10141c;

    /* JADX INFO: renamed from: d */
    public int f10142d;

    /* JADX INFO: renamed from: e */
    public int f10143e;

    /* JADX INFO: renamed from: f */
    public final cw1 f10144f;

    public p42(InputStream inputStream, cw1 cw1Var) {
        super(inputStream);
        this.f10142d = -1;
        this.f10144f = cw1Var;
        this.f10139a = (byte[]) cw1Var.m2040g(65536, byte[].class);
    }

    /* JADX INFO: renamed from: w */
    public static void m6414w() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f10139a == null || inputStream == null) {
            m6414w();
            throw null;
        }
        return (this.f10140b - this.f10143e) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f10139a != null) {
            this.f10144f.m2053y(this.f10139a);
            this.f10139a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m6415f(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.f10142d;
        if (i != -1) {
            int i2 = this.f10143e - i;
            int i3 = this.f10141c;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f10140b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f10144f.m2040g(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f10139a = bArr2;
                    this.f10144f.m2053y(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.f10143e - this.f10142d;
                this.f10143e = i4;
                this.f10142d = 0;
                this.f10140b = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.f10143e;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.f10140b = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.f10142d = -1;
            this.f10143e = 0;
            this.f10140b = i7;
        }
        return i7;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m6416g() {
        if (this.f10139a != null) {
            this.f10144f.m2053y(this.f10139a);
            this.f10139a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        this.f10141c = Math.max(this.f10141c, i);
        this.f10142d = this.f10143e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte[] bArr2 = this.f10139a;
        if (bArr2 == null) {
            m6414w();
            throw null;
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            m6414w();
            throw null;
        }
        int i5 = this.f10143e;
        int i6 = this.f10140b;
        if (i5 < i6) {
            int i7 = i6 - i5;
            if (i7 >= i2) {
                i7 = i2;
            }
            System.arraycopy(bArr2, i5, bArr, i, i7);
            this.f10143e += i7;
            if (i7 == i2 || inputStream.available() == 0) {
                return i7;
            }
            i += i7;
            i3 = i2 - i7;
        } else {
            i3 = i2;
        }
        while (true) {
            if (this.f10142d == -1 && i3 >= bArr2.length) {
                i4 = inputStream.read(bArr, i, i3);
                if (i4 == -1) {
                    return i3 != i2 ? i2 - i3 : -1;
                }
            } else {
                if (m6415f(inputStream, bArr2) == -1) {
                    return i3 != i2 ? i2 - i3 : -1;
                }
                if (bArr2 != this.f10139a && (bArr2 = this.f10139a) == null) {
                    m6414w();
                    throw null;
                }
                int i8 = this.f10140b;
                int i9 = this.f10143e;
                i4 = i8 - i9;
                if (i4 >= i3) {
                    i4 = i3;
                }
                System.arraycopy(bArr2, i9, bArr, i, i4);
                this.f10143e += i4;
            }
            i3 -= i4;
            if (i3 == 0) {
                return i2;
            }
            if (inputStream.available() == 0) {
                return i2 - i3;
            }
            i += i4;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f10139a == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.f10142d;
        if (-1 == i) {
            throw new C0323es("Mark has been invalidated, pos: " + this.f10143e + " markLimit: " + this.f10141c);
        }
        this.f10143e = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f10139a;
        if (bArr == null) {
            m6414w();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            m6414w();
            throw null;
        }
        int i = this.f10140b;
        int i2 = this.f10143e;
        if (i - i2 >= j) {
            this.f10143e = (int) (((long) i2) + j);
            return j;
        }
        long j2 = ((long) i) - ((long) i2);
        this.f10143e = i;
        if (this.f10142d == -1 || j > this.f10141c) {
            long jSkip = inputStream.skip(j - j2);
            if (jSkip > 0) {
                this.f10142d = -1;
            }
            return j2 + jSkip;
        }
        if (m6415f(inputStream, bArr) == -1) {
            return j2;
        }
        int i3 = this.f10140b;
        int i4 = this.f10143e;
        if (i3 - i4 >= j - j2) {
            this.f10143e = (int) ((((long) i4) + j) - j2);
            return j;
        }
        long j3 = (j2 + ((long) i3)) - ((long) i4);
        this.f10143e = i3;
        return j3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.f10139a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr != null && inputStream != null) {
            if (this.f10143e >= this.f10140b && m6415f(inputStream, bArr) == -1) {
                return -1;
            }
            if (bArr != this.f10139a && (bArr = this.f10139a) == null) {
                m6414w();
                throw null;
            }
            int i = this.f10140b;
            int i2 = this.f10143e;
            if (i - i2 <= 0) {
                return -1;
            }
            this.f10143e = i2 + 1;
            return bArr[i2] & 255;
        }
        m6414w();
        throw null;
    }
}
