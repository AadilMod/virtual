package p000;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: fs */
/* JADX INFO: loaded from: classes.dex */
public final class C0360fs extends oe3 {

    /* JADX INFO: renamed from: b */
    public final byte[] f4186b;

    /* JADX INFO: renamed from: c */
    public final int f4187c;

    /* JADX INFO: renamed from: d */
    public int f4188d;

    /* JADX INFO: renamed from: e */
    public final OutputStream f4189e;

    public C0360fs(OutputStream outputStream, int i) {
        if (outputStream == null) {
            C0933v1.m7865l("out");
            throw null;
        }
        this.f4189e = outputStream;
        if (i < 0) {
            pt1.m6581o("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i, 20)];
        this.f4186b = bArr;
        this.f4187c = bArr.length;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: A */
    public final void mo2363A(int i, long j) {
        m3145p0(18);
        m3141l0(i, 1);
        m3140k0(j);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: B */
    public final void mo2364B(long j) {
        m3145p0(8);
        m3140k0(j);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: C */
    public final void mo2365C(int i, int i2) {
        m3145p0(20);
        m3141l0(i, 0);
        if (i2 >= 0) {
            m3142m0(i2);
        } else {
            m3143n0(i2);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: D */
    public final void mo2366D(int i) {
        if (i >= 0) {
            mo2373K(i);
        } else {
            mo2375M(i);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: E */
    public final void mo2367E(byte[] bArr, int i, int i2) throws IOException {
        m3146q0(bArr, i, i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: F */
    public final void mo2368F(AbstractC0783r0 abstractC0783r0) {
        mo2373K(((kw0) abstractC0783r0).mo4884c(null));
        abstractC0783r0.mo4885e(this);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: G */
    public final void mo2369G(int i, String str) throws IOException {
        mo2371I(i, 2);
        mo2370H(str);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: H */
    public final void mo2370H(String str) throws IOException {
        int length = str.length() * 3;
        int iM5862g = oe3.m5862g(length);
        int i = iM5862g + length;
        int i2 = this.f4187c;
        if (i > i2) {
            byte[] bArr = new byte[length];
            int iMo742p = fw2.f4243a.mo742p(str, bArr, 0, length);
            mo2373K(iMo742p);
            m3146q0(bArr, 0, iMo742p);
            return;
        }
        if (i > i2 - this.f4188d) {
            m3144o0();
        }
        int iM5862g2 = oe3.m5862g(str.length());
        int i3 = this.f4188d;
        byte[] bArr2 = this.f4186b;
        try {
            if (iM5862g2 == iM5862g) {
                int i4 = i3 + iM5862g2;
                this.f4188d = i4;
                int iMo742p2 = fw2.f4243a.mo742p(str, bArr2, i4, i2 - i4);
                this.f4188d = i3;
                m3142m0((iMo742p2 - i3) - iM5862g2);
                this.f4188d = iMo742p2;
            } else {
                e20 e20Var = fw2.f4243a;
                int iMo2055r = e20Var.mo2055r(str);
                m3142m0(iMo2055r);
                this.f4188d = e20Var.mo742p(str, bArr2, this.f4188d, iMo2055r);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C0323es(e);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: I */
    public final void mo2371I(int i, int i2) {
        mo2373K((i << 3) | i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: J */
    public final void mo2372J(int i, int i2) {
        m3145p0(20);
        m3141l0(i, 0);
        m3142m0(i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: K */
    public final void mo2373K(int i) {
        m3145p0(5);
        m3142m0(i);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: L */
    public final void mo2374L(int i, long j) {
        m3145p0(20);
        m3141l0(i, 0);
        m3143n0(j);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: M */
    public final void mo2375M(long j) {
        m3145p0(10);
        m3143n0(j);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m3139j0(int i) {
        int i2 = this.f4188d;
        byte[] bArr = this.f4186b;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.f4188d = i2 + 4;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m3140k0(long j) {
        int i = this.f4188d;
        byte[] bArr = this.f4186b;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.f4188d = i + 8;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m3141l0(int i, int i2) {
        m3142m0((i << 3) | i2);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m3142m0(int i) {
        int i2 = this.f4188d;
        int i3 = i & (-128);
        byte[] bArr = this.f4186b;
        if (i3 == 0) {
            bArr[i2] = (byte) i;
            this.f4188d = i2 + 1;
            return;
        }
        bArr[i2] = (byte) (i | 128);
        int i4 = i >>> 7;
        if ((i4 & (-128)) == 0) {
            bArr[i2 + 1] = (byte) i4;
            this.f4188d = i2 + 2;
            return;
        }
        bArr[i2 + 1] = (byte) (i4 | 128);
        int i5 = i >>> 14;
        if ((i5 & (-128)) == 0) {
            bArr[i2 + 2] = (byte) i5;
            this.f4188d = i2 + 3;
            return;
        }
        bArr[i2 + 2] = (byte) (i5 | 128);
        int i6 = i >>> 21;
        if ((i6 & (-128)) == 0) {
            bArr[i2 + 3] = (byte) i6;
            this.f4188d = i2 + 4;
        } else {
            bArr[i2 + 3] = (byte) (i6 | 128);
            bArr[i2 + 4] = (byte) (i >>> 28);
            this.f4188d = i2 + 5;
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m3143n0(long j) {
        int i = this.f4188d;
        long j2 = j & (-128);
        byte[] bArr = this.f4186b;
        if (j2 == 0) {
            bArr[i] = (byte) j;
            this.f4188d = i + 1;
            return;
        }
        bArr[i] = (byte) (((int) j) | 128);
        long j3 = j >>> 7;
        if ((j3 & (-128)) == 0) {
            bArr[i + 1] = (byte) j3;
            this.f4188d = i + 2;
            return;
        }
        bArr[i + 1] = (byte) (((int) j3) | 128);
        long j4 = j >>> 14;
        if ((j4 & (-128)) == 0) {
            bArr[i + 2] = (byte) j4;
            this.f4188d = i + 3;
            return;
        }
        bArr[i + 2] = (byte) (((int) j4) | 128);
        long j5 = j >>> 21;
        if ((j5 & (-128)) == 0) {
            bArr[i + 3] = (byte) j5;
            this.f4188d = i + 4;
            return;
        }
        bArr[i + 3] = (byte) (((int) j5) | 128);
        long j6 = j >>> 28;
        if ((j6 & (-128)) == 0) {
            bArr[i + 4] = (byte) j6;
            this.f4188d = i + 5;
            return;
        }
        bArr[i + 4] = (byte) (((int) j6) | 128);
        long j7 = j >>> 35;
        if ((j7 & (-128)) == 0) {
            bArr[i + 5] = (byte) j7;
            this.f4188d = i + 6;
            return;
        }
        bArr[i + 5] = (byte) (((int) j7) | 128);
        long j8 = j >>> 42;
        if ((j8 & (-128)) == 0) {
            bArr[i + 6] = (byte) j8;
            this.f4188d = i + 7;
            return;
        }
        bArr[i + 6] = (byte) (((int) j8) | 128);
        long j9 = j >>> 49;
        if ((j9 & (-128)) == 0) {
            bArr[i + 7] = (byte) j9;
            this.f4188d = i + 8;
            return;
        }
        bArr[i + 7] = (byte) (((int) j9) | 128);
        long j10 = j >>> 56;
        if (((-128) & j10) == 0) {
            bArr[i + 8] = (byte) j10;
            this.f4188d = i + 9;
        } else {
            bArr[i + 8] = (byte) (((int) j10) | 128);
            bArr[i + 9] = (byte) (j >>> 63);
            this.f4188d = i + 10;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m3144o0() {
        this.f4189e.write(this.f4186b, 0, this.f4188d);
        this.f4188d = 0;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m3145p0(int i) {
        if (this.f4187c - this.f4188d < i) {
            m3144o0();
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: q */
    public final int mo2377q() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    /* JADX INFO: renamed from: q0 */
    public final void m3146q0(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f4188d;
        int i4 = this.f4187c;
        int i5 = i4 - i3;
        byte[] bArr2 = this.f4186b;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f4188d += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f4188d = i4;
        m3144o0();
        if (i7 > i4) {
            this.f4189e.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f4188d = i7;
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: t */
    public final void mo2378t(byte b) {
        if (this.f4188d == this.f4187c) {
            m3144o0();
        }
        int i = this.f4188d;
        this.f4186b[i] = b;
        this.f4188d = i + 1;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: u */
    public final void mo2379u(int i, boolean z) {
        m3145p0(11);
        m3141l0(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.f4188d;
        this.f4186b[i2] = b;
        this.f4188d = i2 + 1;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: v */
    public final void mo2380v(byte[] bArr, int i) throws IOException {
        mo2373K(i);
        m3146q0(bArr, 0, i);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: w */
    public final void mo2381w(int i, AbstractC0074bl abstractC0074bl) {
        mo2371I(i, 2);
        mo2382x(abstractC0074bl);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: x */
    public final void mo2382x(AbstractC0074bl abstractC0074bl) {
        mo2373K(abstractC0074bl.size());
        abstractC0074bl.mo1088I(this);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: y */
    public final void mo2383y(int i, int i2) {
        m3145p0(14);
        m3141l0(i, 5);
        m3139j0(i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: z */
    public final void mo2384z(int i) {
        m3145p0(4);
        m3139j0(i);
    }
}
