package p000;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class em1 extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3572a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f3573b;

    public em1(FileOutputStream fileOutputStream) {
        this.f3573b = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f3572a) {
            case 1:
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        switch (this.f3572a) {
            case 1:
                ((FileOutputStream) this.f3573b).flush();
                break;
            default:
                super.flush();
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        switch (this.f3572a) {
            case 0:
                write(new byte[]{(byte) i}, 0, 1);
                break;
            default:
                ((FileOutputStream) this.f3573b).write(i);
                break;
        }
    }

    public em1(fm1 fm1Var) {
        this.f3573b = fm1Var;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        switch (this.f3572a) {
            case 1:
                bArr.getClass();
                ((FileOutputStream) this.f3573b).write(bArr);
                break;
            default:
                super.write(bArr);
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f3572a;
        Object obj = this.f3573b;
        switch (i3) {
            case 0:
                ((fm1) obj).m3102f(bArr, i, i2);
                break;
            default:
                bArr.getClass();
                ((FileOutputStream) obj).write(bArr, i, i2);
                break;
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m2782f() {
    }
}
