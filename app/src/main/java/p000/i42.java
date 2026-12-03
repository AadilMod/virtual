package p000;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.InvalidMarkException;

/* JADX INFO: loaded from: classes.dex */
public final class i42 extends AbstractC0969w0 {

    /* JADX INFO: renamed from: a */
    public int f5377a;

    /* JADX INFO: renamed from: b */
    public final int f5378b;

    /* JADX INFO: renamed from: c */
    public final byte[] f5379c;

    /* JADX INFO: renamed from: d */
    public int f5380d = -1;

    public i42(byte[] bArr, int i, int i2) {
        wx0.m8383g("offset must be >= 0", i >= 0);
        wx0.m8383g("length must be >= 0", i2 >= 0);
        int i3 = i2 + i;
        wx0.m8383g("offset + length exceeds array boundary", i3 <= bArr.length);
        this.f5379c = bArr;
        this.f5377a = i;
        this.f5378b = i3;
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: A */
    public final int mo729A() {
        m8116f(1);
        int i = this.f5377a;
        this.f5377a = i + 1;
        return this.f5379c[i] & 255;
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: B */
    public final int mo730B() {
        return this.f5378b - this.f5377a;
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: C */
    public final void mo1201C() {
        int i = this.f5380d;
        if (i == -1) {
            throw new InvalidMarkException();
        }
        this.f5377a = i;
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: D */
    public final void mo731D(int i) {
        m8116f(i);
        this.f5377a += i;
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: g */
    public final void mo1207g() {
        this.f5380d = this.f5377a;
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: x */
    public final AbstractC0969w0 mo732x(int i) {
        m8116f(i);
        int i2 = this.f5377a;
        this.f5377a = i2 + i;
        return new i42(this.f5379c, i2, i);
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: y */
    public final void mo733y(OutputStream outputStream, int i) throws IOException {
        m8116f(i);
        outputStream.write(this.f5379c, this.f5377a, i);
        this.f5377a += i;
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: z */
    public final void mo734z(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f5379c, this.f5377a, bArr, i, i2);
        this.f5377a += i2;
    }
}
