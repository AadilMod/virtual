package p000;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class m42 implements InterfaceC1099zj {

    /* JADX INFO: renamed from: a */
    public final oi2 f7629a;

    /* JADX INFO: renamed from: b */
    public final C0802rj f7630b;

    /* JADX INFO: renamed from: c */
    public boolean f7631c;

    public m42(oi2 oi2Var) {
        oi2Var.getClass();
        this.f7629a = oi2Var;
        this.f7630b = new C0802rj();
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: a */
    public final yq2 mo1094a() {
        return this.f7629a.mo1094a();
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: b */
    public final long mo1095b(long j, C0802rj c0802rj) {
        c0802rj.getClass();
        if (j < 0) {
            C0933v1.m7864k(ky2.m4902c("byteCount < 0: ", j));
            return 0L;
        }
        if (this.f7631c) {
            C0933v1.m7860g("closed");
            return 0L;
        }
        C0802rj c0802rj2 = this.f7630b;
        if (c0802rj2.f11564b == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.f7629a.mo1095b(8192L, c0802rj2) == -1) {
                return -1L;
            }
        }
        return c0802rj2.mo1095b(Math.min(j, c0802rj2.f11564b), c0802rj);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.f7631c) {
            return;
        }
        this.f7631c = true;
        this.f7629a.close();
        this.f7630b.m7030f();
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: d */
    public final boolean mo5216d(long j) {
        C0802rj c0802rj;
        if (j < 0) {
            C0933v1.m7864k(ky2.m4902c("byteCount < 0: ", j));
            return false;
        }
        if (this.f7631c) {
            C0933v1.m7860g("closed");
            return false;
        }
        do {
            c0802rj = this.f7630b;
            if (c0802rj.f11564b >= j) {
                return true;
            }
        } while (this.f7629a.mo1095b(8192L, c0802rj) != -1);
        return false;
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: e */
    public final C0110cl mo5217e(long j) {
        mo5226q(j);
        return this.f7630b.mo5217e(j);
    }

    /* JADX INFO: renamed from: f */
    public final long m5218f(byte b, long j, long j2) {
        if (this.f7631c) {
            C0933v1.m7860g("closed");
            return 0L;
        }
        if (0 > j2) {
            C0933v1.m7864k(ky2.m4902c("fromIndex=0 toIndex=", j2));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            C0802rj c0802rj = this.f7630b;
            byte b2 = b;
            long j3 = j2;
            long jM7034y = c0802rj.m7034y(b2, jMax, j3);
            if (jM7034y != -1) {
                return jM7034y;
            }
            long j4 = c0802rj.f11564b;
            if (j4 >= j3 || this.f7629a.mo1095b(8192L, c0802rj) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: g */
    public final int m5219g() {
        mo5226q(4L);
        return do0.m2292C(this.f7630b.readInt());
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: h */
    public final String mo5220h() {
        return mo5225n(Long.MAX_VALUE);
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: i */
    public final C0802rj mo5221i() {
        return this.f7630b;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f7631c;
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: j */
    public final boolean mo5222j() {
        if (this.f7631c) {
            C0933v1.m7860g("closed");
            return false;
        }
        C0802rj c0802rj = this.f7630b;
        return c0802rj.mo5222j() && this.f7629a.mo1095b(8192L, c0802rj) == -1;
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: k */
    public final byte[] mo5223k(long j) {
        mo5226q(j);
        return this.f7630b.mo5223k(j);
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: l */
    public final int mo5224l(wu1 wu1Var) {
        C0802rj c0802rj;
        wu1Var.getClass();
        if (this.f7631c) {
            C0933v1.m7860g("closed");
            return 0;
        }
        do {
            c0802rj = this.f7630b;
            int iM808c = AbstractC0052b.m808c(c0802rj, wu1Var, true);
            if (iM808c != -2) {
                if (iM808c == -1) {
                    break;
                }
                c0802rj.skip(wu1Var.f14097a[iM808c].mo1437q());
                return iM808c;
            }
        } while (this.f7629a.mo1095b(8192L, c0802rj) != -1);
        return -1;
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: n */
    public final String mo5225n(long j) throws EOFException {
        if (j < 0) {
            C0933v1.m7864k(ky2.m4902c("limit < 0: ", j));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jM5218f = m5218f((byte) 10, 0L, j2);
        C0802rj c0802rj = this.f7630b;
        if (jM5218f != -1) {
            return AbstractC0052b.m807b(jM5218f, c0802rj);
        }
        if (j2 < Long.MAX_VALUE && mo5216d(j2) && c0802rj.m7033x(j2 - 1) == 13 && mo5216d(j2 + 1) && c0802rj.m7033x(j2) == 10) {
            return AbstractC0052b.m807b(j2, c0802rj);
        }
        C0802rj c0802rj2 = new C0802rj();
        c0802rj.m7032w(c0802rj2, 0L, Math.min(32L, c0802rj.f11564b));
        throw new EOFException("\\n not found: limit=" + Math.min(c0802rj.f11564b, j) + " content=" + c0802rj2.mo5217e(c0802rj2.f11564b).mo1438s() + (char) 8230);
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: q */
    public final void mo5226q(long j) {
        if (!mo5216d(j)) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        C0802rj c0802rj = this.f7630b;
        if (c0802rj.f11564b == 0 && this.f7629a.mo1095b(8192L, c0802rj) == -1) {
            return -1;
        }
        return c0802rj.read(byteBuffer);
    }

    @Override // p000.InterfaceC1099zj
    public final byte readByte() {
        mo5226q(1L);
        return this.f7630b.readByte();
    }

    @Override // p000.InterfaceC1099zj
    public final int readInt() {
        mo5226q(4L);
        return this.f7630b.readInt();
    }

    @Override // p000.InterfaceC1099zj
    public final short readShort() {
        mo5226q(2L);
        return this.f7630b.readShort();
    }

    @Override // p000.InterfaceC1099zj
    public final void skip(long j) {
        if (this.f7631c) {
            C0933v1.m7860g("closed");
            return;
        }
        while (j > 0) {
            C0802rj c0802rj = this.f7630b;
            if (c0802rj.f11564b == 0 && this.f7629a.mo1095b(8192L, c0802rj) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, c0802rj.f11564b);
            c0802rj.skip(jMin);
            j -= jMin;
        }
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: t */
    public final long mo5227t() {
        C0802rj c0802rj;
        mo5226q(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zMo5216d = mo5216d(i2);
            c0802rj = this.f7630b;
            if (!zMo5216d) {
                break;
            }
            byte bM7033x = c0802rj.m7033x(i);
            if ((bM7033x < 48 || bM7033x > 57) && ((bM7033x < 97 || bM7033x > 102) && (bM7033x < 65 || bM7033x > 70))) {
                if (i != 0) {
                    break;
                }
                lt2.m5164i(16);
                String string = Integer.toString(bM7033x, 16);
                string.getClass();
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i = i2;
        }
        return c0802rj.mo5227t();
    }

    public final String toString() {
        return "buffer(" + this.f7629a + ')';
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: u */
    public final String mo5228u(Charset charset) {
        charset.getClass();
        oi2 oi2Var = this.f7629a;
        C0802rj c0802rj = this.f7630b;
        c0802rj.m7020I(oi2Var);
        return c0802rj.m7014C(c0802rj.f11564b, charset);
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: v */
    public final InputStream mo5229v() {
        return new C0765qj(this, 1);
    }

    /* JADX INFO: renamed from: w */
    public final long m5230w() throws EOFException {
        char c;
        char c2;
        long j;
        mo5226q(8L);
        C0802rj c0802rj = this.f7630b;
        if (c0802rj.f11564b < 8) {
            throw new EOFException();
        }
        de2 de2Var = c0802rj.f11563a;
        de2Var.getClass();
        int i = de2Var.f2965b;
        int i2 = de2Var.f2966c;
        if (i2 - i < 8) {
            j = ((((long) c0802rj.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) c0802rj.readInt()));
            c = 24;
            c2 = '(';
        } else {
            byte[] bArr = de2Var.f2964a;
            c = 24;
            c2 = '(';
            int i3 = i + 7;
            long j2 = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
            int i4 = i + 8;
            long j3 = j2 | (((long) bArr[i3]) & 255);
            c0802rj.f11564b -= 8;
            if (i4 == i2) {
                c0802rj.f11563a = de2Var.m2233a();
                fe2.m3052a(de2Var);
            } else {
                de2Var.f2965b = i4;
            }
            j = j3;
        }
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> c2) | ((280375465082880L & j) >>> c) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << c) | ((65280 & j) << c2);
    }

    /* JADX INFO: renamed from: x */
    public final short m5231x() {
        mo5226q(2L);
        return this.f7630b.m7013B();
    }

    /* JADX INFO: renamed from: y */
    public final String m5232y(long j) {
        mo5226q(j);
        return this.f7630b.m7014C(j, AbstractC0077bo.f1357a);
    }
}
