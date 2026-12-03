package p000;

import java.util.Locale;

/* JADX INFO: renamed from: ds */
/* JADX INFO: loaded from: classes.dex */
public final class C0286ds extends oe3 {

    /* JADX INFO: renamed from: b */
    public final byte[] f3160b;

    /* JADX INFO: renamed from: c */
    public final int f3161c;

    /* JADX INFO: renamed from: d */
    public int f3162d;

    public C0286ds(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            C0933v1.m7865l("buffer");
            throw null;
        }
        int i3 = i + i2;
        if ((i | i2 | (bArr.length - i3)) >= 0) {
            this.f3160b = bArr;
            this.f3162d = i;
            this.f3161c = i3;
            return;
        }
        Locale locale = Locale.US;
        throw new IllegalArgumentException("Array range is invalid. Buffer.length=" + bArr.length + ", offset=" + i + ", length=" + i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: A */
    public final void mo2363A(int i, long j) throws C0323es {
        mo2371I(i, 1);
        mo2364B(j);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: B */
    public final void mo2364B(long j) throws C0323es {
        int i = this.f3162d;
        try {
            byte[] bArr = this.f3160b;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.f3162d = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new C0323es(i, this.f3161c, 8, e);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: C */
    public final void mo2365C(int i, int i2) throws C0323es {
        mo2371I(i, 0);
        mo2366D(i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: D */
    public final void mo2366D(int i) throws C0323es {
        if (i >= 0) {
            mo2373K(i);
            return;
        }
        long j = i;
        int i2 = this.f3162d;
        try {
            byte[] bArr = this.f3160b;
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
                        this.f3162d = i2;
                    } catch (IndexOutOfBoundsException e) {
                        int i9 = i7;
                        e = e;
                        i2 = i9;
                        throw new C0323es(i2, this.f3161c, 10, e);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                    i2 = i4;
                }
            } catch (IndexOutOfBoundsException e3) {
                e = e3;
                i2 = i3;
            }
        } catch (IndexOutOfBoundsException e4) {
            e = e4;
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: E */
    public final void mo2367E(byte[] bArr, int i, int i2) throws C0323es {
        m2376j0(bArr, i, i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: F */
    public final void mo2368F(AbstractC0783r0 abstractC0783r0) throws C0323es {
        mo2373K(((kw0) abstractC0783r0).mo4884c(null));
        abstractC0783r0.mo4885e(this);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: G */
    public final void mo2369G(int i, String str) throws C0323es {
        mo2371I(i, 2);
        mo2370H(str);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: H */
    public final void mo2370H(String str) throws C0323es {
        int i = this.f3162d;
        try {
            int iM5862g = oe3.m5862g(str.length() * 3);
            int iM5862g2 = oe3.m5862g(str.length());
            byte[] bArr = this.f3160b;
            if (iM5862g2 != iM5862g) {
                e20 e20Var = fw2.f4243a;
                mo2373K(e20Var.mo2055r(str));
                int i2 = this.f3162d;
                this.f3162d = e20Var.mo742p(str, bArr, i2, bArr.length - i2);
                return;
            }
            int i3 = i + iM5862g2;
            this.f3162d = i3;
            int iMo742p = fw2.f4243a.mo742p(str, bArr, i3, bArr.length - i3);
            this.f3162d = i;
            mo2373K((iMo742p - i) - iM5862g2);
            this.f3162d = iMo742p;
        } catch (IndexOutOfBoundsException e) {
            throw new C0323es(e);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: I */
    public final void mo2371I(int i, int i2) throws C0323es {
        mo2373K((i << 3) | i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: J */
    public final void mo2372J(int i, int i2) throws C0323es {
        mo2371I(i, 0);
        mo2373K(i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: K */
    public final void mo2373K(int i) throws C0323es {
        int i2 = this.f3162d;
        int i3 = i & (-128);
        byte[] bArr = this.f3160b;
        try {
            if (i3 == 0) {
                int i4 = i2 + 1;
                bArr[i2] = (byte) i;
                this.f3162d = i4;
                return;
            }
            int i5 = i2 + 1;
            bArr[i2] = (byte) (i | 128);
            int i6 = i >>> 7;
            try {
                if ((i6 & (-128)) == 0) {
                    int i7 = i2 + 2;
                    bArr[i5] = (byte) i6;
                    this.f3162d = i7;
                    return;
                }
                int i8 = i2 + 2;
                try {
                    bArr[i5] = (byte) (i6 | 128);
                    int i9 = i >>> 14;
                    if ((i9 & (-128)) == 0) {
                        int i10 = i2 + 3;
                        bArr[i8] = (byte) i9;
                        this.f3162d = i10;
                        return;
                    }
                    int i11 = i2 + 3;
                    try {
                        bArr[i8] = (byte) (i9 | 128);
                        int i12 = i >>> 21;
                        if ((i12 & (-128)) == 0) {
                            int i13 = i2 + 4;
                            bArr[i11] = (byte) i12;
                            this.f3162d = i13;
                            return;
                        } else {
                            i8 = i2 + 4;
                            bArr[i11] = (byte) (i12 | 128);
                            int i14 = i2 + 5;
                            bArr[i8] = (byte) (i >>> 28);
                            this.f3162d = i14;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e) {
                        e = e;
                        i3 = i11;
                    }
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                    i3 = i8;
                }
                throw new C0323es(i3, this.f3161c, 1, e);
            } catch (IndexOutOfBoundsException e3) {
                i3 = i;
                e = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            e = e4;
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: L */
    public final void mo2374L(int i, long j) throws C0323es {
        mo2371I(i, 0);
        mo2375M(j);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: M */
    public final void mo2375M(long j) throws C0323es {
        int i = this.f3162d;
        long j2 = j & (-128);
        byte[] bArr = this.f3160b;
        try {
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.f3162d = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            long j3 = j >>> 7;
            if ((j3 & (-128)) == 0) {
                bArr[i + 1] = (byte) j3;
                this.f3162d = i + 2;
                return;
            }
            bArr[i + 1] = (byte) (((int) j3) | 128);
            long j4 = j >>> 14;
            if ((j4 & (-128)) == 0) {
                bArr[i + 2] = (byte) j4;
                this.f3162d = i + 3;
                return;
            }
            bArr[i + 2] = (byte) (((int) j4) | 128);
            long j5 = j >>> 21;
            if ((j5 & (-128)) == 0) {
                bArr[i + 3] = (byte) j5;
                this.f3162d = i + 4;
                return;
            }
            bArr[i + 3] = (byte) (((int) j5) | 128);
            long j6 = j >>> 28;
            if ((j6 & (-128)) == 0) {
                bArr[i + 4] = (byte) j6;
                this.f3162d = i + 5;
                return;
            }
            bArr[i + 4] = (byte) (((int) j6) | 128);
            long j7 = j >>> 35;
            if ((j7 & (-128)) == 0) {
                bArr[i + 5] = (byte) j7;
                this.f3162d = i + 6;
                return;
            }
            bArr[i + 5] = (byte) (((int) j7) | 128);
            long j8 = j >>> 42;
            if ((j8 & (-128)) == 0) {
                bArr[i + 6] = (byte) j8;
                this.f3162d = i + 7;
                return;
            }
            bArr[i + 6] = (byte) (((int) j8) | 128);
            long j9 = j >>> 49;
            if ((j9 & (-128)) == 0) {
                bArr[i + 7] = (byte) j9;
                this.f3162d = i + 8;
                return;
            }
            bArr[i + 7] = (byte) (((int) j9) | 128);
            long j10 = j >>> 56;
            if (((-128) & j10) == 0) {
                bArr[i + 8] = (byte) j10;
                this.f3162d = i + 9;
            } else {
                bArr[i + 8] = (byte) (((int) j10) | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.f3162d = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new C0323es(i, this.f3161c, 1, e);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m2376j0(byte[] bArr, int i, int i2) throws C0323es {
        try {
            System.arraycopy(bArr, i, this.f3160b, this.f3162d, i2);
            this.f3162d += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new C0323es(this.f3162d, this.f3161c, i2, e);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: q */
    public final int mo2377q() {
        return this.f3161c - this.f3162d;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: t */
    public final void mo2378t(byte b) throws C0323es {
        int i = this.f3162d;
        try {
            int i2 = i + 1;
            try {
                this.f3160b[i] = b;
                this.f3162d = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new C0323es(i, this.f3161c, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: u */
    public final void mo2379u(int i, boolean z) throws C0323es {
        mo2371I(i, 0);
        mo2378t(z ? (byte) 1 : (byte) 0);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: v */
    public final void mo2380v(byte[] bArr, int i) throws C0323es {
        mo2373K(i);
        m2376j0(bArr, 0, i);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: w */
    public final void mo2381w(int i, AbstractC0074bl abstractC0074bl) throws C0323es {
        mo2371I(i, 2);
        mo2382x(abstractC0074bl);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: x */
    public final void mo2382x(AbstractC0074bl abstractC0074bl) throws C0323es {
        mo2373K(abstractC0074bl.size());
        abstractC0074bl.mo1088I(this);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: y */
    public final void mo2383y(int i, int i2) throws C0323es {
        mo2371I(i, 5);
        mo2384z(i2);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: z */
    public final void mo2384z(int i) throws C0323es {
        int i2 = this.f3162d;
        try {
            byte[] bArr = this.f3160b;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.f3162d = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new C0323es(i2, this.f3161c, 4, e);
        }
    }
}
