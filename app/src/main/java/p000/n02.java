package p000;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class n02 extends InputStream implements sa1 {

    /* JADX INFO: renamed from: a */
    public kw0 f8119a;

    /* JADX INFO: renamed from: b */
    public final bw1 f8120b;

    /* JADX INFO: renamed from: c */
    public ByteArrayInputStream f8121c;

    public n02(kw0 kw0Var, bw1 bw1Var) {
        this.f8119a = kw0Var;
        this.f8120b = bw1Var;
    }

    @Override // java.io.InputStream
    public final int available() {
        kw0 kw0Var = this.f8119a;
        if (kw0Var != null) {
            return kw0Var.mo4884c(null);
        }
        ByteArrayInputStream byteArrayInputStream = this.f8121c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        kw0 kw0Var = this.f8119a;
        if (kw0Var != null) {
            int iMo4884c = kw0Var.mo4884c(null);
            if (iMo4884c == 0) {
                this.f8119a = null;
                this.f8121c = null;
                return -1;
            }
            if (i2 >= iMo4884c) {
                C0286ds c0286ds = new C0286ds(bArr, i, iMo4884c);
                this.f8119a.mo4885e(c0286ds);
                c0286ds.m5864b();
                this.f8119a = null;
                this.f8121c = null;
                return iMo4884c;
            }
            this.f8121c = new ByteArrayInputStream(this.f8119a.m6880d());
            this.f8119a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f8121c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i, i2);
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f8119a != null) {
            this.f8121c = new ByteArrayInputStream(this.f8119a.m6880d());
            this.f8119a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f8121c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }
}
