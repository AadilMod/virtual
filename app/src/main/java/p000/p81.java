package p000;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p81 extends InputStream {

    /* JADX INFO: renamed from: a */
    public Iterator f10213a;

    /* JADX INFO: renamed from: b */
    public ByteBuffer f10214b;

    /* JADX INFO: renamed from: c */
    public int f10215c;

    /* JADX INFO: renamed from: d */
    public int f10216d;

    /* JADX INFO: renamed from: e */
    public int f10217e;

    /* JADX INFO: renamed from: f */
    public boolean f10218f;

    /* JADX INFO: renamed from: m */
    public byte[] f10219m;

    /* JADX INFO: renamed from: n */
    public int f10220n;

    /* JADX INFO: renamed from: f */
    public final boolean m6424f() {
        ByteBuffer byteBuffer;
        Iterator it = this.f10213a;
        do {
            this.f10216d++;
            if (!it.hasNext()) {
                return false;
            }
            byteBuffer = (ByteBuffer) it.next();
            this.f10214b = byteBuffer;
        } while (!byteBuffer.hasRemaining());
        this.f10217e = this.f10214b.position();
        if (this.f10214b.hasArray()) {
            this.f10218f = true;
            this.f10219m = this.f10214b.array();
            this.f10220n = this.f10214b.arrayOffset();
        } else {
            this.f10218f = false;
            this.f10219m = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m6425g(int i) {
        int i2 = this.f10217e + i;
        this.f10217e = i2;
        if (i2 == this.f10214b.limit()) {
            m6424f();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (this.f10216d == this.f10215c) {
            return -1;
        }
        int iLimit = this.f10214b.limit();
        int i3 = this.f10217e;
        int i4 = iLimit - i3;
        if (i2 > i4) {
            i2 = i4;
        }
        if (this.f10218f) {
            System.arraycopy(this.f10219m, i3 + this.f10220n, bArr, i, i2);
            m6425g(i2);
            return i2;
        }
        int iPosition = this.f10214b.position();
        this.f10214b.position(this.f10217e);
        this.f10214b.get(bArr, i, i2);
        this.f10214b.position(iPosition);
        m6425g(i2);
        return i2;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f10216d == this.f10215c) {
            return -1;
        }
        if (this.f10218f) {
            int i = this.f10219m[this.f10217e + this.f10220n] & 255;
            m6425g(1);
            return i;
        }
        int i2 = this.f10214b.get(this.f10217e) & 255;
        m6425g(1);
        return i2;
    }
}
