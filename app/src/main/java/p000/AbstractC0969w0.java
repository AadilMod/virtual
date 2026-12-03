package p000;

import java.io.Closeable;
import java.io.OutputStream;

/* JADX INFO: renamed from: w0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0969w0 implements Closeable {
    /* JADX INFO: renamed from: A */
    public abstract int mo729A();

    /* JADX INFO: renamed from: B */
    public abstract int mo730B();

    /* JADX INFO: renamed from: C */
    public void mo1201C() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: D */
    public abstract void mo731D(int i);

    /* JADX INFO: renamed from: f */
    public final void m8116f(int i) {
        if (mo730B() < i) {
            throw new IndexOutOfBoundsException();
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean mo1208w() {
        return this instanceof i42;
    }

    /* JADX INFO: renamed from: x */
    public abstract AbstractC0969w0 mo732x(int i);

    /* JADX INFO: renamed from: y */
    public abstract void mo733y(OutputStream outputStream, int i);

    /* JADX INFO: renamed from: z */
    public abstract void mo734z(byte[] bArr, int i, int i2);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX INFO: renamed from: g */
    public void mo1207g() {
    }
}
