package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: wr */
/* JADX INFO: loaded from: classes.dex */
public final class C0996wr extends AbstractC0081bs {

    /* JADX INFO: renamed from: d */
    public final byte[] f14021d;

    /* JADX INFO: renamed from: e */
    public int f14022e;

    /* JADX INFO: renamed from: f */
    public int f14023f;

    /* JADX INFO: renamed from: g */
    public int f14024g;

    /* JADX INFO: renamed from: h */
    public final int f14025h;

    /* JADX INFO: renamed from: i */
    public int f14026i;

    /* JADX INFO: renamed from: j */
    public int f14027j = Integer.MAX_VALUE;

    public C0996wr(byte[] bArr, int i, int i2, boolean z) {
        this.f14021d = bArr;
        this.f14022e = i2 + i;
        this.f14024g = i;
        this.f14025h = i;
    }

    /* JADX INFO: renamed from: D */
    public final int m8309D() throws g81 {
        int i = this.f14024g;
        if (this.f14022e - i < 4) {
            throw g81.m3286e();
        }
        this.f14024g = i + 4;
        byte[] bArr = this.f14021d;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: E */
    public final long m8310E() throws g81 {
        int i = this.f14024g;
        if (this.f14022e - i < 8) {
            throw g81.m3286e();
        }
        this.f14024g = i + 8;
        byte[] bArr = this.f14021d;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: F */
    public final int m8311F() {
        int i;
        int i2 = this.f14024g;
        int i3 = this.f14022e;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f14021d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f14024g = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.f14024g = i5;
                return i;
            }
        }
        return (int) m8313H();
    }

    /* JADX INFO: renamed from: G */
    public final long m8312G() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f14024g;
        int i2 = this.f14022e;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f14021d;
            byte b = bArr[i];
            if (b >= 0) {
                this.f14024g = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (((long) bArr[i8]) << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (((long) bArr[i8]) << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (((long) bArr[i4]) << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (((long) bArr[i8]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.f14024g = i4;
                return j;
            }
        }
        return m8313H();
    }

    /* JADX INFO: renamed from: H */
    public final long m8313H() throws g81 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f14024g;
            if (i2 == this.f14022e) {
                throw g81.m3286e();
            }
            this.f14024g = i2 + 1;
            byte b = this.f14021d[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw g81.m3284c();
    }

    /* JADX INFO: renamed from: I */
    public final void m8314I() {
        int i = this.f14022e + this.f14023f;
        this.f14022e = i;
        int i2 = i - this.f14025h;
        int i3 = this.f14027j;
        if (i2 <= i3) {
            this.f14023f = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f14023f = i4;
        this.f14022e = i - i4;
    }

    /* JADX INFO: renamed from: J */
    public final void m8315J(int i) throws g81 {
        if (i >= 0) {
            int i2 = this.f14022e;
            int i3 = this.f14024g;
            if (i <= i2 - i3) {
                this.f14024g = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw g81.m3286e();
        }
        throw g81.m3285d();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: a */
    public final void mo1165a(int i) throws g81 {
        if (this.f14026i != i) {
            throw new g81("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: b */
    public final int mo1166b() {
        return this.f14024g - this.f14025h;
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: c */
    public final boolean mo1167c() {
        return this.f14024g == this.f14022e;
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: d */
    public final void mo1168d(int i) {
        this.f14027j = i;
        m8314I();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: e */
    public final int mo1169e(int i) {
        if (i < 0) {
            throw g81.m3285d();
        }
        int iMo1166b = mo1166b() + i;
        if (iMo1166b < 0) {
            throw new g81("Failed to parse the message.");
        }
        int i2 = this.f14027j;
        if (iMo1166b > i2) {
            throw g81.m3286e();
        }
        this.f14027j = iMo1166b;
        m8314I();
        return i2;
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: f */
    public final boolean mo1170f() {
        return m8312G() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: g */
    public final C0022al mo1171g() throws g81 {
        byte[] bArrCopyOfRange;
        int iM8311F = m8311F();
        byte[] bArr = this.f14021d;
        if (iM8311F > 0) {
            int i = this.f14022e;
            int i2 = this.f14024g;
            if (iM8311F <= i - i2) {
                C0022al c0022alM244q = C0022al.m244q(bArr, i2, iM8311F);
                this.f14024g += iM8311F;
                return c0022alM244q;
            }
        }
        if (iM8311F == 0) {
            return C0022al.f316c;
        }
        if (iM8311F > 0) {
            int i3 = this.f14022e;
            int i4 = this.f14024g;
            if (iM8311F <= i3 - i4) {
                int i5 = iM8311F + i4;
                this.f14024g = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (iM8311F <= 0) {
                    throw g81.m3286e();
                }
                if (iM8311F == 0) {
                    throw g81.m3285d();
                }
                bArrCopyOfRange = a71.f93b;
            }
        } else {
            if (iM8311F <= 0) {
                throw g81.m3286e();
            }
            if (iM8311F == 0) {
                throw g81.m3285d();
            }
            bArrCopyOfRange = a71.f93b;
        }
        C0022al c0022al = C0022al.f316c;
        return new C0022al(bArrCopyOfRange);
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: h */
    public final double mo1172h() {
        return Double.longBitsToDouble(m8310E());
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: i */
    public final int mo1173i() {
        return m8311F();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: j */
    public final int mo1174j() {
        return m8309D();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: k */
    public final long mo1175k() {
        return m8310E();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: l */
    public final float mo1176l() {
        return Float.intBitsToFloat(m8309D());
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: m */
    public final int mo1177m() {
        return m8311F();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: n */
    public final long mo1178n() {
        return m8312G();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: o */
    public final int mo1179o() {
        return m8309D();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: p */
    public final long mo1180p() {
        return m8310E();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: q */
    public final int mo1181q() {
        int iM8311F = m8311F();
        return (-(iM8311F & 1)) ^ (iM8311F >>> 1);
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: r */
    public final long mo1182r() {
        long jM8312G = m8312G();
        return (-(jM8312G & 1)) ^ (jM8312G >>> 1);
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: s */
    public final String mo1183s() throws g81 {
        int iM8311F = m8311F();
        if (iM8311F > 0) {
            int i = this.f14022e;
            int i2 = this.f14024g;
            if (iM8311F <= i - i2) {
                String str = new String(this.f14021d, i2, iM8311F, a71.f92a);
                this.f14024g += iM8311F;
                return str;
            }
        }
        if (iM8311F == 0) {
            return "";
        }
        if (iM8311F < 0) {
            throw g81.m3285d();
        }
        throw g81.m3286e();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: t */
    public final String mo1184t() throws g81 {
        int iM8311F = m8311F();
        if (iM8311F > 0) {
            int i = this.f14022e;
            int i2 = this.f14024g;
            if (iM8311F <= i - i2) {
                String strMo1223h = gw2.f4714a.mo1223h(this.f14021d, i2, iM8311F);
                this.f14024g += iM8311F;
                return strMo1223h;
            }
        }
        if (iM8311F == 0) {
            return "";
        }
        if (iM8311F <= 0) {
            throw g81.m3285d();
        }
        throw g81.m3286e();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: u */
    public final int mo1185u() throws g81 {
        if (mo1167c()) {
            this.f14026i = 0;
            return 0;
        }
        int iM8311F = m8311F();
        this.f14026i = iM8311F;
        if ((iM8311F >>> 3) != 0) {
            return iM8311F;
        }
        throw new g81("Protocol message contained an invalid tag (zero).");
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: v */
    public final int mo1186v() {
        return m8311F();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: w */
    public final long mo1187w() {
        return m8312G();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: x */
    public final boolean mo1188x(int i) throws g81 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m8315J(8);
                return true;
            }
            if (i2 == 2) {
                m8315J(m8311F());
                return true;
            }
            if (i2 == 3) {
                m1189y();
                mo1165a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw g81.m3283b();
            }
            m8315J(4);
            return true;
        }
        int i4 = this.f14022e - this.f14024g;
        byte[] bArr = this.f14021d;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f14024g;
                this.f14024g = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw g81.m3284c();
        }
        while (i3 < 10) {
            int i6 = this.f14024g;
            if (i6 == this.f14022e) {
                throw g81.m3286e();
            }
            this.f14024g = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw g81.m3284c();
        return true;
    }
}
