package p000;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class qb1 extends OutputStream {

    /* JADX INFO: renamed from: a */
    public long f10830a;

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.f10830a += (long) i2;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f10830a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.f10830a++;
    }
}
