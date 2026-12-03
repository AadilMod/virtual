package p000;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: qj */
/* JADX INFO: loaded from: classes.dex */
public final class C0765qj extends InputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10998a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC1099zj f10999b;

    public /* synthetic */ C0765qj(InterfaceC1099zj interfaceC1099zj, int i) {
        this.f10998a = i;
        this.f10999b = interfaceC1099zj;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        int i = this.f10998a;
        InterfaceC1099zj interfaceC1099zj = this.f10999b;
        switch (i) {
            case 0:
                return (int) Math.min(((C0802rj) interfaceC1099zj).f11564b, 2147483647L);
            default:
                m42 m42Var = (m42) interfaceC1099zj;
                if (!m42Var.f7631c) {
                    return (int) Math.min(m42Var.f7630b.f11564b, 2147483647L);
                }
                qm0.m6795e("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f10998a) {
            case 0:
                break;
            default:
                ((m42) this.f10999b).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.f10998a;
        InterfaceC1099zj interfaceC1099zj = this.f10999b;
        switch (i) {
            case 0:
                C0802rj c0802rj = (C0802rj) interfaceC1099zj;
                if (c0802rj.f11564b > 0) {
                    return c0802rj.readByte() & 255;
                }
                return -1;
            default:
                m42 m42Var = (m42) interfaceC1099zj;
                C0802rj c0802rj2 = m42Var.f7630b;
                if (m42Var.f7631c) {
                    qm0.m6795e("closed");
                    return 0;
                }
                if (c0802rj2.f11564b == 0 && m42Var.f7629a.mo1095b(8192L, c0802rj2) == -1) {
                    return -1;
                }
                return c0802rj2.readByte() & 255;
        }
    }

    public final String toString() {
        int i = this.f10998a;
        InterfaceC1099zj interfaceC1099zj = this.f10999b;
        switch (i) {
            case 0:
                return ((C0802rj) interfaceC1099zj) + ".inputStream()";
            default:
                return ((m42) interfaceC1099zj) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public long transferTo(OutputStream outputStream) throws IOException {
        switch (this.f10998a) {
            case 1:
                outputStream.getClass();
                m42 m42Var = (m42) this.f10999b;
                C0802rj c0802rj = m42Var.f7630b;
                if (m42Var.f7631c) {
                    qm0.m6795e("closed");
                    return 0L;
                }
                long j = 0;
                while (true) {
                    if (c0802rj.f11564b == 0 && m42Var.f7629a.mo1095b(8192L, c0802rj) == -1) {
                        return j;
                    }
                    long j2 = c0802rj.f11564b;
                    j += j2;
                    c0802rj.m7026O(outputStream, j2);
                }
                break;
            default:
                return super.transferTo(outputStream);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m6774f() {
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f10998a;
        InterfaceC1099zj interfaceC1099zj = this.f10999b;
        bArr.getClass();
        switch (i3) {
            case 0:
                return ((C0802rj) interfaceC1099zj).read(bArr, i, i2);
            default:
                m42 m42Var = (m42) interfaceC1099zj;
                C0802rj c0802rj = m42Var.f7630b;
                if (!m42Var.f7631c) {
                    do0.m2308k(bArr.length, i, i2);
                    if (c0802rj.f11564b == 0 && m42Var.f7629a.mo1095b(8192L, c0802rj) == -1) {
                        return -1;
                    }
                    return c0802rj.read(bArr, i, i2);
                }
                qm0.m6795e("closed");
                return 0;
        }
    }
}
