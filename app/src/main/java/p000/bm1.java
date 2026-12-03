package p000;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class bm1 extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final int f1342a;

    /* JADX INFO: renamed from: b */
    public final yj2 f1343b;

    /* JADX INFO: renamed from: c */
    public long f1344c;

    /* JADX INFO: renamed from: d */
    public long f1345d;

    /* JADX INFO: renamed from: e */
    public long f1346e;

    public bm1(InputStream inputStream, int i, yj2 yj2Var) {
        super(inputStream);
        this.f1346e = -1L;
        this.f1342a = i;
        this.f1343b = yj2Var;
    }

    /* JADX INFO: renamed from: f */
    public final void m1107f() {
        long j = this.f1345d;
        long j2 = this.f1344c;
        if (j > j2) {
            long j3 = j - j2;
            for (ay0 ay0Var : this.f1343b.f15005a) {
                ay0Var.mo785v(j3);
            }
            this.f1344c = this.f1345d;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1108g() {
        long j = this.f1345d;
        int i = this.f1342a;
        if (j <= i) {
            return;
        }
        throw ak2.f306k.m242h("Decompressed gRPC message exceeds maximum size " + i).m238a();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        ((FilterInputStream) this).in.mark(i);
        this.f1346e = this.f1345d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i != -1) {
            this.f1345d++;
        }
        m1108g();
        m1107f();
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.f1346e == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.f1345d = this.f1346e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j);
        this.f1345d += jSkip;
        m1108g();
        m1107f();
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (i3 != -1) {
            this.f1345d += (long) i3;
        }
        m1108g();
        m1107f();
        return i3;
    }
}
