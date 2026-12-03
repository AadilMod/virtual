package p000;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class ld3 extends oe3 {

    /* JADX INFO: renamed from: b */
    public final byte[] f7196b;

    /* JADX INFO: renamed from: c */
    public final int f7197c;

    /* JADX INFO: renamed from: d */
    public int f7198d;

    /* JADX INFO: renamed from: e */
    public final ByteArrayOutputStream f7199e;

    public ld3(ByteArrayOutputStream byteArrayOutputStream, int i) {
        this.f7199e = byteArrayOutputStream;
        if (i < 0) {
            pt1.m6581o("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i, 20);
        this.f7196b = new byte[iMax];
        this.f7197c = iMax;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: O */
    public final void mo4720O(byte[] bArr, int i, int i2) throws IOException {
        m5029p0(bArr, i, i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: R */
    public final void mo4721R(byte b) throws IOException {
        if (this.f7198d == this.f7197c) {
            m5023j0();
        }
        int i = this.f7198d;
        this.f7196b[i] = b;
        this.f7198d = i + 1;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: U */
    public final void mo4722U(int i, boolean z) throws IOException {
        m5024k0(11);
        m5027n0(i << 3);
        int i2 = this.f7198d;
        this.f7196b[i2] = z ? (byte) 1 : (byte) 0;
        this.f7198d = i2 + 1;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: W */
    public final void mo4723W(int i, hd3 hd3Var) throws IOException {
        mo4733g0((i << 3) | 2);
        mo4733g0(hd3Var.mo2674q());
        hd3Var.mo2678v(this);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: X */
    public final void mo4724X(int i, int i2) throws IOException {
        m5024k0(14);
        m5027n0((i << 3) | 5);
        m5025l0(i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: Y */
    public final void mo4725Y(int i) throws IOException {
        m5024k0(4);
        m5025l0(i);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: Z */
    public final void mo4726Z(int i, long j) throws IOException {
        m5024k0(18);
        m5027n0((i << 3) | 1);
        m5026m0(j);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: a0 */
    public final void mo4727a0(long j) throws IOException {
        m5024k0(8);
        m5026m0(j);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: b0 */
    public final void mo4728b0(int i, int i2) throws IOException {
        m5024k0(20);
        m5027n0(i << 3);
        if (i2 >= 0) {
            m5027n0(i2);
        } else {
            m5028o0(i2);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: c0 */
    public final void mo4729c0(int i) throws IOException {
        if (i >= 0) {
            mo4733g0(i);
        } else {
            mo4735i0(i);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: d0 */
    public final void mo4730d0(int i, String str) throws IOException {
        mo4733g0((i << 3) | 2);
        int length = str.length() * 3;
        int iM5062c = li2.m5062c(length, 9, 352) >>> 6;
        int i2 = iM5062c + length;
        int i3 = this.f7197c;
        if (i2 > i3) {
            byte[] bArr = new byte[length];
            int iM6982a = re3.m6982a(str, bArr, 0, length);
            mo4733g0(iM6982a);
            m5029p0(bArr, 0, iM6982a);
            return;
        }
        if (i2 > i3 - this.f7198d) {
            m5023j0();
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(str.length()) * 9;
        int i4 = this.f7198d;
        int i5 = (352 - iNumberOfLeadingZeros) >>> 6;
        byte[] bArr2 = this.f7196b;
        try {
            if (i5 == iM5062c) {
                int i6 = i4 + i5;
                this.f7198d = i6;
                int iM6982a2 = re3.m6982a(str, bArr2, i6, i3 - i6);
                this.f7198d = i4;
                m5027n0((iM6982a2 - i4) - i5);
                this.f7198d = iM6982a2;
            } else {
                int iM6983b = re3.m6983b(str);
                m5027n0(iM6983b);
                this.f7198d = re3.m6982a(str, bArr2, this.f7198d, iM6983b);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C0323es(e);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: e0 */
    public final void mo4731e0(int i, int i2) throws IOException {
        mo4733g0((i << 3) | i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: f0 */
    public final void mo4732f0(int i, int i2) throws IOException {
        m5024k0(20);
        m5027n0(i << 3);
        m5027n0(i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: g0 */
    public final void mo4733g0(int i) throws IOException {
        m5024k0(5);
        m5027n0(i);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: h0 */
    public final void mo4734h0(int i, long j) throws IOException {
        m5024k0(20);
        m5027n0(i << 3);
        m5028o0(j);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: i0 */
    public final void mo4735i0(long j) throws IOException {
        m5024k0(10);
        m5028o0(j);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m5023j0() throws IOException {
        this.f7199e.write(this.f7196b, 0, this.f7198d);
        this.f7198d = 0;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m5024k0(int i) throws IOException {
        if (this.f7197c - this.f7198d < i) {
            m5023j0();
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m5025l0(int i) {
        int i2 = this.f7198d;
        byte[] bArr = this.f7196b;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.f7198d = i2 + 4;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m5026m0(long j) {
        int i = this.f7198d;
        byte[] bArr = this.f7196b;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.f7198d = i + 8;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m5027n0(int i) {
        int i2 = this.f7198d;
        int i3 = i2 + 1;
        int i4 = i & (-128);
        byte[] bArr = this.f7196b;
        if (i4 == 0) {
            bArr[i2] = (byte) i;
            this.f7198d = i3;
            return;
        }
        int i5 = i2 + 2;
        bArr[i2] = (byte) (i | 128);
        int i6 = i >>> 7;
        if ((i6 & (-128)) == 0) {
            bArr[i3] = (byte) i6;
            this.f7198d = i5;
            return;
        }
        int i7 = i2 + 3;
        bArr[i3] = (byte) (i6 | 128);
        int i8 = i >>> 14;
        if ((i8 & (-128)) == 0) {
            bArr[i5] = (byte) i8;
            this.f7198d = i7;
            return;
        }
        int i9 = i2 + 4;
        bArr[i5] = (byte) (i8 | 128);
        int i10 = i >>> 21;
        if ((i10 & (-128)) == 0) {
            bArr[i7] = (byte) i10;
            this.f7198d = i9;
        } else {
            bArr[i7] = (byte) (i10 | 128);
            bArr[i9] = (byte) (i >>> 28);
            this.f7198d = i2 + 5;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m5028o0(long j) {
        int i = this.f7198d;
        int i2 = i + 1;
        long j2 = j & (-128);
        int i3 = (int) j;
        byte[] bArr = this.f7196b;
        if (j2 == 0) {
            bArr[i] = (byte) i3;
            this.f7198d = i2;
            return;
        }
        int i4 = i + 2;
        bArr[i] = (byte) (i3 | 128);
        long j3 = j >>> 7;
        long j4 = j3 & (-128);
        int i5 = (int) j3;
        if (j4 == 0) {
            bArr[i2] = (byte) i5;
            this.f7198d = i4;
            return;
        }
        int i6 = i + 3;
        bArr[i2] = (byte) (i5 | 128);
        long j5 = j >>> 14;
        long j6 = j5 & (-128);
        int i7 = (int) j5;
        if (j6 == 0) {
            bArr[i4] = (byte) i7;
            this.f7198d = i6;
            return;
        }
        int i8 = i + 4;
        bArr[i4] = (byte) (i7 | 128);
        long j7 = j >>> 21;
        long j8 = j7 & (-128);
        int i9 = (int) j7;
        if (j8 == 0) {
            bArr[i6] = (byte) i9;
            this.f7198d = i8;
            return;
        }
        int i10 = i + 5;
        bArr[i6] = (byte) (i9 | 128);
        long j9 = j >>> 28;
        long j10 = j9 & (-128);
        int i11 = (int) j9;
        if (j10 == 0) {
            bArr[i8] = (byte) i11;
            this.f7198d = i10;
            return;
        }
        int i12 = i + 6;
        bArr[i8] = (byte) (i11 | 128);
        long j11 = j >>> 35;
        long j12 = j11 & (-128);
        int i13 = (int) j11;
        if (j12 == 0) {
            bArr[i10] = (byte) i13;
            this.f7198d = i12;
            return;
        }
        int i14 = i + 7;
        bArr[i10] = (byte) (i13 | 128);
        long j13 = j >>> 42;
        long j14 = j13 & (-128);
        int i15 = (int) j13;
        if (j14 == 0) {
            bArr[i12] = (byte) i15;
            this.f7198d = i14;
            return;
        }
        int i16 = i + 8;
        bArr[i12] = (byte) (i15 | 128);
        long j15 = j >>> 49;
        long j16 = j15 & (-128);
        int i17 = (int) j15;
        if (j16 == 0) {
            bArr[i14] = (byte) i17;
            this.f7198d = i16;
            return;
        }
        int i18 = i + 9;
        bArr[i14] = (byte) (i17 | 128);
        long j17 = j >>> 56;
        int i19 = (int) j17;
        if ((j17 & (-128)) == 0) {
            bArr[i16] = (byte) i19;
            this.f7198d = i18;
        } else {
            bArr[i16] = (byte) (i19 | 128);
            bArr[i18] = (byte) (j >>> 63);
            this.f7198d = i + 10;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m5029p0(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f7198d;
        int i4 = this.f7197c;
        int i5 = i4 - i3;
        byte[] bArr2 = this.f7196b;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f7198d += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        this.f7198d = i4;
        m5023j0();
        int i7 = i2 - i5;
        if (i7 > i4) {
            this.f7199e.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f7198d = i7;
        }
    }
}
