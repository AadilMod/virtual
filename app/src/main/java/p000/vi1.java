package p000;

import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class vi1 extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public int f13394a;

    public vi1(lh0 lh0Var) {
        super(lh0Var);
        this.f13394a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        int i = this.f13394a;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    /* JADX INFO: renamed from: f */
    public final long m7996f(long j) {
        int i = this.f13394a;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    /* JADX INFO: renamed from: g */
    public final void m7997g(long j) {
        int i = this.f13394a;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f13394a = (int) (((long) i) - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        super.mark(i);
        this.f13394a = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (m7996f(1L) == -1) {
            return -1;
        }
        int i = super.read();
        m7997g(1L);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        super.reset();
        this.f13394a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jM7996f = m7996f(j);
        if (jM7996f == -1) {
            return 0L;
        }
        long jSkip = super.skip(jM7996f);
        m7997g(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int iM7996f = (int) m7996f(i2);
        if (iM7996f == -1) {
            return -1;
        }
        int i3 = super.read(bArr, i, iM7996f);
        m7997g(i3);
        return i3;
    }
}
