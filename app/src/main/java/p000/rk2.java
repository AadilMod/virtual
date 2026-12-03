package p000;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class rk2 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final FileInputStream f11581a;

    /* JADX INFO: renamed from: b */
    public final Charset f11582b;

    /* JADX INFO: renamed from: c */
    public byte[] f11583c;

    /* JADX INFO: renamed from: d */
    public int f11584d;

    /* JADX INFO: renamed from: e */
    public int f11585e;

    public rk2(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(lw2.f7547a)) {
            pt1.m6581o("Unsupported encoding");
            throw null;
        }
        this.f11581a = fileInputStream;
        this.f11582b = charset;
        this.f11583c = new byte[8192];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f11581a) {
            try {
                if (this.f11583c != null) {
                    this.f11583c = null;
                    this.f11581a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX INFO: renamed from: f */
    public final String m7041f() {
        int i;
        synchronized (this.f11581a) {
            try {
                byte[] bArr = this.f11583c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f11584d >= this.f11585e) {
                    int i2 = this.f11581a.read(bArr, 0, bArr.length);
                    if (i2 == -1) {
                        throw new EOFException();
                    }
                    this.f11584d = 0;
                    this.f11585e = i2;
                }
                for (int i3 = this.f11584d; i3 != this.f11585e; i3++) {
                    byte[] bArr2 = this.f11583c;
                    if (bArr2[i3] == 10) {
                        int i4 = this.f11584d;
                        if (i3 != i4) {
                            i = i3 - 1;
                            if (bArr2[i] != 13) {
                                i = i3;
                            }
                        } else {
                            i = i3;
                        }
                        String str = new String(bArr2, i4, i - i4, this.f11582b.name());
                        this.f11584d = i3 + 1;
                        return str;
                    }
                }
                qk2 qk2Var = new qk2(this, (this.f11585e - this.f11584d) + 80);
                while (true) {
                    byte[] bArr3 = this.f11583c;
                    int i5 = this.f11584d;
                    qk2Var.write(bArr3, i5, this.f11585e - i5);
                    this.f11585e = -1;
                    FileInputStream fileInputStream = this.f11581a;
                    byte[] bArr4 = this.f11583c;
                    int i6 = fileInputStream.read(bArr4, 0, bArr4.length);
                    if (i6 == -1) {
                        throw new EOFException();
                    }
                    this.f11584d = 0;
                    this.f11585e = i6;
                    for (int i7 = 0; i7 != this.f11585e; i7++) {
                        byte[] bArr5 = this.f11583c;
                        if (bArr5[i7] == 10) {
                            int i8 = this.f11584d;
                            if (i7 != i8) {
                                qk2Var.write(bArr5, i8, i7 - i8);
                            }
                            this.f11584d = i7 + 1;
                            return qk2Var.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
