package p000;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class kd3 extends oe3 {

    /* JADX INFO: renamed from: b */
    public final byte[] f6743b;

    /* JADX INFO: renamed from: c */
    public final int f6744c;

    /* JADX INFO: renamed from: d */
    public int f6745d;

    public kd3(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            Locale locale = Locale.US;
            pt1.m6581o(li2.m5065f("Array range is invalid. Buffer.length=", length, i, ", offset=0, length="));
            throw null;
        }
        this.f6743b = bArr;
        this.f6745d = 0;
        this.f6744c = i;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: O */
    public final void mo4720O(byte[] bArr, int i, int i2) throws C0323es {
        try {
            System.arraycopy(bArr, i, this.f6743b, this.f6745d, i2);
            this.f6745d += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new C0323es(this.f6745d, this.f6744c, i2, e);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: R */
    public final void mo4721R(byte b) throws C0323es {
        int i = this.f6745d;
        try {
            int i2 = i + 1;
            try {
                this.f6743b[i] = b;
                this.f6745d = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new C0323es(i, this.f6744c, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: U */
    public final void mo4722U(int i, boolean z) throws C0323es {
        mo4733g0(i << 3);
        mo4721R(z ? (byte) 1 : (byte) 0);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: W */
    public final void mo4723W(int i, hd3 hd3Var) throws C0323es {
        mo4733g0((i << 3) | 2);
        mo4733g0(hd3Var.mo2674q());
        hd3Var.mo2678v(this);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: X */
    public final void mo4724X(int i, int i2) throws C0323es {
        mo4733g0((i << 3) | 5);
        mo4725Y(i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: Y */
    public final void mo4725Y(int i) throws C0323es {
        int i2 = this.f6745d;
        try {
            byte[] bArr = this.f6743b;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.f6745d = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new C0323es(i2, this.f6744c, 4, e);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: Z */
    public final void mo4726Z(int i, long j) throws C0323es {
        mo4733g0((i << 3) | 1);
        mo4727a0(j);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: a0 */
    public final void mo4727a0(long j) throws C0323es {
        int i = this.f6745d;
        try {
            byte[] bArr = this.f6743b;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.f6745d = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new C0323es(i, this.f6744c, 8, e);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: b0 */
    public final void mo4728b0(int i, int i2) throws C0323es {
        mo4733g0(i << 3);
        mo4729c0(i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: c0 */
    public final void mo4729c0(int i) throws C0323es {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i >= 0) {
            mo4733g0(i);
            return;
        }
        int i2 = this.f6745d;
        try {
            byte[] bArr = this.f6743b;
            long j = i;
            int i3 = i2 + 1;
            try {
                bArr[i2] = (byte) (((int) j) | 128);
                int i4 = i2 + 2;
                try {
                    bArr[i3] = (byte) (((int) (j >>> 7)) | 128);
                    int i5 = i2 + 3;
                    bArr[i4] = (byte) (((int) (j >>> 14)) | 128);
                    i4 = i2 + 4;
                    bArr[i5] = (byte) (((int) (j >>> 21)) | 128);
                    int i6 = i2 + 5;
                    bArr[i4] = (byte) (((int) (j >>> 28)) | 128);
                    int i7 = i2 + 6;
                    try {
                        bArr[i6] = -1;
                        int i8 = i2 + 7;
                        bArr[i7] = -1;
                        i7 = i2 + 8;
                        bArr[i8] = -1;
                        i3 = i2 + 9;
                        bArr[i7] = -1;
                        i2 += 10;
                        bArr[i3] = 1;
                        this.f6745d = i2;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i7;
                        throw new C0323es(i2, this.f6744c, 10, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i2 = i4;
                }
            } catch (IndexOutOfBoundsException e3) {
                i2 = i3;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: d0 */
    public final void mo4730d0(int i, String str) throws C0323es {
        mo4733g0((i << 3) | 2);
        int i2 = re3.f11492a;
        int i3 = this.f6745d;
        try {
            int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(str.length()) * 9)) >>> 6;
            int i4 = i3 + iNumberOfLeadingZeros;
            this.f6745d = i4;
            byte[] bArr = this.f6743b;
            int iM6982a = (re3.m6982a(str, bArr, i4, bArr.length - i4) - i3) - iNumberOfLeadingZeros;
            int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(iM6982a) * 9)) >>> 6;
            if (iNumberOfLeadingZeros2 != iNumberOfLeadingZeros) {
                System.arraycopy(bArr, i4, bArr, i3 + iNumberOfLeadingZeros2, iM6982a);
            }
            this.f6745d = i3;
            mo4733g0(iM6982a);
            this.f6745d = i3 + iNumberOfLeadingZeros2 + iM6982a;
        } catch (IndexOutOfBoundsException e) {
            throw new C0323es(e);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: e0 */
    public final void mo4731e0(int i, int i2) throws C0323es {
        mo4733g0((i << 3) | i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: f0 */
    public final void mo4732f0(int i, int i2) throws C0323es {
        mo4733g0(i << 3);
        mo4733g0(i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: g0 */
    public final void mo4733g0(int i) throws C0323es {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2 = this.f6745d;
        int i3 = i & (-128);
        byte[] bArr = this.f6743b;
        try {
            if (i3 == 0) {
                int i4 = i2 + 1;
                bArr[i2] = (byte) i;
                this.f6745d = i4;
                return;
            }
            int i5 = i2 + 1;
            bArr[i2] = (byte) (i | 128);
            int i6 = i >>> 7;
            try {
                if ((i6 & (-128)) == 0) {
                    int i7 = i2 + 2;
                    bArr[i5] = (byte) i6;
                    this.f6745d = i7;
                    return;
                }
                int i8 = i2 + 2;
                try {
                    bArr[i5] = (byte) (i6 | 128);
                    int i9 = i >>> 14;
                    if ((i9 & (-128)) == 0) {
                        int i10 = i2 + 3;
                        bArr[i8] = (byte) i9;
                        this.f6745d = i10;
                        return;
                    }
                    int i11 = i2 + 3;
                    try {
                        bArr[i8] = (byte) (i9 | 128);
                        int i12 = i >>> 21;
                        if ((i12 & (-128)) == 0) {
                            int i13 = i2 + 4;
                            bArr[i11] = (byte) i12;
                            this.f6745d = i13;
                            return;
                        } else {
                            i8 = i2 + 4;
                            bArr[i11] = (byte) (i12 | 128);
                            int i14 = i2 + 5;
                            bArr[i8] = (byte) (i >>> 28);
                            this.f6745d = i14;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i3 = i11;
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i3 = i8;
                }
                throw new C0323es(i3, this.f6744c, 1, indexOutOfBoundsException);
            } catch (IndexOutOfBoundsException e3) {
                i3 = i;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: h0 */
    public final void mo4734h0(int i, long j) throws C0323es {
        mo4733g0(i << 3);
        mo4735i0(j);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: i0 */
    public final void mo4735i0(long j) throws C0323es {
        long j2 = j & (-128);
        int i = this.f6745d;
        byte[] bArr = this.f6743b;
        try {
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.f6745d = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            int i2 = i + 1;
            long j3 = j >>> 7;
            long j4 = j3 & (-128);
            int i3 = (int) j3;
            if (j4 == 0) {
                bArr[i2] = (byte) i3;
                this.f6745d = i + 2;
                return;
            }
            bArr[i2] = (byte) (i3 | 128);
            int i4 = i + 2;
            long j5 = j >>> 14;
            long j6 = j5 & (-128);
            int i5 = (int) j5;
            if (j6 == 0) {
                bArr[i4] = (byte) i5;
                this.f6745d = i + 3;
                return;
            }
            bArr[i4] = (byte) (i5 | 128);
            int i6 = i + 3;
            long j7 = j >>> 21;
            long j8 = j7 & (-128);
            int i7 = (int) j7;
            if (j8 == 0) {
                bArr[i6] = (byte) i7;
                this.f6745d = i + 4;
                return;
            }
            bArr[i6] = (byte) (i7 | 128);
            int i8 = i + 4;
            long j9 = j >>> 28;
            long j10 = j9 & (-128);
            int i9 = (int) j9;
            if (j10 == 0) {
                bArr[i8] = (byte) i9;
                this.f6745d = i + 5;
                return;
            }
            bArr[i8] = (byte) (i9 | 128);
            int i10 = i + 5;
            long j11 = j >>> 35;
            long j12 = j11 & (-128);
            int i11 = (int) j11;
            if (j12 == 0) {
                bArr[i10] = (byte) i11;
                this.f6745d = i + 6;
                return;
            }
            bArr[i10] = (byte) (i11 | 128);
            int i12 = i + 6;
            long j13 = j >>> 42;
            long j14 = j13 & (-128);
            int i13 = (int) j13;
            if (j14 == 0) {
                bArr[i12] = (byte) i13;
                this.f6745d = i + 7;
                return;
            }
            bArr[i12] = (byte) (i13 | 128);
            int i14 = i + 7;
            long j15 = j >>> 49;
            long j16 = j15 & (-128);
            int i15 = (int) j15;
            if (j16 == 0) {
                bArr[i14] = (byte) i15;
                this.f6745d = i + 8;
                return;
            }
            bArr[i14] = (byte) (i15 | 128);
            int i16 = i + 8;
            long j17 = j >>> 56;
            int i17 = (int) j17;
            if (((-128) & j17) == 0) {
                bArr[i16] = (byte) i17;
                this.f6745d = i + 9;
            } else {
                bArr[i16] = (byte) (i17 | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.f6745d = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new C0323es(i, this.f6744c, 1, e);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final int m4736j0() {
        return this.f6744c - this.f6745d;
    }
}
