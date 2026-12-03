package p000;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class au1 extends AbstractC0969w0 {

    /* JADX INFO: renamed from: a */
    public final C0802rj f1016a;

    public au1(C0802rj c0802rj) {
        this.f1016a = c0802rj;
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: A */
    public final int mo729A() {
        try {
            return this.f1016a.readByte() & 255;
        } catch (EOFException e) {
            p41.m6406e(e.getMessage());
            return 0;
        }
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: B */
    public final int mo730B() {
        return (int) this.f1016a.f11564b;
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: D */
    public final void mo731D(int i) {
        try {
            this.f1016a.skip(i);
        } catch (EOFException e) {
            p41.m6406e(e.getMessage());
        }
    }

    @Override // p000.AbstractC0969w0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f1016a.m7030f();
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: x */
    public final AbstractC0969w0 mo732x(int i) {
        C0802rj c0802rj = new C0802rj();
        c0802rj.mo142m(i, this.f1016a);
        return new au1(c0802rj);
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: y */
    public final void mo733y(OutputStream outputStream, int i) throws IOException {
        this.f1016a.m7026O(outputStream, i);
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: z */
    public final void mo734z(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            int i3 = this.f1016a.read(bArr, i, i2);
            if (i3 == -1) {
                p41.m6406e(li2.m5066g("EOF trying to read ", i2, " bytes"));
                return;
            } else {
                i2 -= i3;
                i += i3;
            }
        }
    }
}
