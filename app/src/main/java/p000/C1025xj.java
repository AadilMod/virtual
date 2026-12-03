package p000;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: xj */
/* JADX INFO: loaded from: classes.dex */
public final class C1025xj extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final FileOutputStream f14446a;

    /* JADX INFO: renamed from: b */
    public byte[] f14447b;

    /* JADX INFO: renamed from: c */
    public final cw1 f14448c;

    /* JADX INFO: renamed from: d */
    public int f14449d;

    public C1025xj(FileOutputStream fileOutputStream, cw1 cw1Var) {
        this.f14446a = fileOutputStream;
        this.f14448c = cw1Var;
        this.f14447b = (byte[]) cw1Var.m2040g(65536, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.f14446a;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.f14447b;
            if (bArr != null) {
                this.f14448c.m2053y(bArr);
                this.f14447b = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.f14449d;
        FileOutputStream fileOutputStream = this.f14446a;
        if (i > 0) {
            fileOutputStream.write(this.f14447b, 0, i);
            this.f14449d = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.f14449d;
            FileOutputStream fileOutputStream = this.f14446a;
            if (i6 == 0 && i4 >= this.f14447b.length) {
                fileOutputStream.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.f14447b.length - i6);
            System.arraycopy(bArr, i5, this.f14447b, this.f14449d, iMin);
            int i7 = this.f14449d + iMin;
            this.f14449d = i7;
            i3 += iMin;
            byte[] bArr2 = this.f14447b;
            if (i7 == bArr2.length && i7 > 0) {
                fileOutputStream.write(bArr2, 0, i7);
                this.f14449d = 0;
            }
        } while (i3 < i2);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        byte[] bArr = this.f14447b;
        int i2 = this.f14449d;
        int i3 = i2 + 1;
        this.f14449d = i3;
        bArr[i2] = (byte) i;
        if (i3 != bArr.length || i3 <= 0) {
            return;
        }
        this.f14446a.write(bArr, 0, i3);
        this.f14449d = 0;
    }
}
