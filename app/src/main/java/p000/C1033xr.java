package p000;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: renamed from: xr */
/* JADX INFO: loaded from: classes.dex */
public final class C1033xr extends AbstractC0044as {

    /* JADX INFO: renamed from: e */
    public final byte[] f14564e;

    /* JADX INFO: renamed from: f */
    public final int f14565f;

    /* JADX INFO: renamed from: m */
    public int f14566m;

    /* JADX INFO: renamed from: n */
    public int f14567n;

    /* JADX INFO: renamed from: o */
    public final int f14568o;

    /* JADX INFO: renamed from: p */
    public int f14569p;

    /* JADX INFO: renamed from: q */
    public int f14570q;

    public C1033xr(byte[] bArr, int i, int i2, boolean z) {
        super(0);
        this.f14570q = Integer.MAX_VALUE;
        this.f14564e = bArr;
        int i3 = i2 + i;
        this.f14565f = i3;
        this.f14566m = i3;
        this.f14567n = i;
        this.f14568o = i;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: A */
    public final int mo616A() {
        return AbstractC0044as.m612e(m8641O());
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: B */
    public final long mo617B() {
        return AbstractC0044as.m613f(m8643Q());
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: C */
    public final String mo618C() throws f81 {
        int iM8641O = m8641O();
        if (iM8641O > 0) {
            int i = this.f14566m;
            int i2 = this.f14567n;
            if (iM8641O <= i - i2) {
                String str = new String(this.f14564e, i2, iM8641O, StandardCharsets.UTF_8);
                this.f14567n += iM8641O;
                return str;
            }
        }
        if (iM8641O == 0) {
            return "";
        }
        if (iM8641O < 0) {
            throw f81.m2996e();
        }
        throw f81.m2998g();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: D */
    public final String mo619D() throws f81 {
        int iM8641O = m8641O();
        String strMo741o = "";
        if (iM8641O > 0) {
            int i = this.f14566m;
            int i2 = this.f14567n;
            if (iM8641O <= i - i2) {
                if (iM8641O == 0) {
                    e20 e20Var = fw2.f4243a;
                } else {
                    strMo741o = fw2.f4243a.mo741o(this.f14564e, i2, iM8641O);
                }
                this.f14567n += iM8641O;
                return strMo741o;
            }
        }
        if (iM8641O == 0) {
            return "";
        }
        if (iM8641O <= 0) {
            throw f81.m2996e();
        }
        throw f81.m2998g();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: E */
    public final int mo620E() throws f81 {
        if (mo634k()) {
            this.f14569p = 0;
            return 0;
        }
        int iM8641O = m8641O();
        this.f14569p = iM8641O;
        if ((iM8641O >>> 3) != 0) {
            return iM8641O;
        }
        throw f81.m2992a();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: F */
    public final int mo621F() {
        return m8641O();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: G */
    public final long mo622G() {
        return m8643Q();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: J */
    public final boolean mo625J(int i) throws f81 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m8645S(8);
                return true;
            }
            if (i2 == 2) {
                m8645S(m8641O());
                return true;
            }
            if (i2 == 3) {
                m626K();
                mo629d(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                if (this.f947b == 0) {
                    mo629d(0);
                }
                return false;
            }
            if (i2 != 5) {
                throw f81.m2994c();
            }
            m8645S(4);
            return true;
        }
        int i4 = this.f14566m - this.f14567n;
        byte[] bArr = this.f14564e;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f14567n;
                this.f14567n = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw f81.m2995d();
        }
        while (i3 < 10) {
            int i6 = this.f14567n;
            if (i6 == this.f14566m) {
                throw f81.m2998g();
            }
            this.f14567n = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw f81.m2995d();
        return true;
    }

    /* JADX INFO: renamed from: L */
    public final int m8638L() throws f81 {
        int i = this.f14567n;
        if (this.f14566m - i < 4) {
            throw f81.m2998g();
        }
        this.f14567n = i + 4;
        byte[] bArr = this.f14564e;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: M */
    public final long m8639M() throws f81 {
        int i = this.f14567n;
        if (this.f14566m - i < 8) {
            throw f81.m2998g();
        }
        this.f14567n = i + 8;
        byte[] bArr = this.f14564e;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: N */
    public final int m8640N() {
        return m8642P();
    }

    /* JADX INFO: renamed from: O */
    public final int m8641O() {
        return m8642P();
    }

    /* JADX INFO: renamed from: P */
    public final int m8642P() {
        int i;
        int i2 = this.f14567n;
        int i3 = this.f14566m;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f14564e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f14567n = i4;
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
                this.f14567n = i5;
                return i;
            }
        }
        return (int) m8644R();
    }

    /* JADX INFO: renamed from: Q */
    public final long m8643Q() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f14567n;
        int i2 = this.f14566m;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f14564e;
            byte b = bArr[i];
            if (b >= 0) {
                this.f14567n = i3;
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
                                j2 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                if (j7 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (((long) bArr[i8]) << 42);
                                    if (j6 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (((long) bArr[i4]) << 49);
                                        if (j7 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            j6 = j7 ^ (((long) bArr[i8]) << 56);
                                            if (j6 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                int i10 = i + 10;
                                                long j8 = (((long) bArr[i4]) << 63) ^ j6;
                                                if (j8 >= 0) {
                                                    j = j8 ^ (-9151873028817141888L);
                                                    i4 = i10;
                                                }
                                            }
                                        }
                                    }
                                }
                                j4 = j3 ^ j7;
                            }
                            j = j2 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.f14567n = i4;
                return j;
            }
        }
        return m8644R();
    }

    /* JADX INFO: renamed from: R */
    public final long m8644R() throws f81 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f14567n;
            if (i2 == this.f14566m) {
                throw f81.m2998g();
            }
            this.f14567n = i2 + 1;
            byte b = this.f14564e[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw f81.m2995d();
    }

    /* JADX INFO: renamed from: S */
    public final void m8645S(int i) throws f81 {
        if (i >= 0) {
            int i2 = this.f14566m;
            int i3 = this.f14567n;
            if (i <= i2 - i3) {
                this.f14567n = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw f81.m2998g();
        }
        throw f81.m2996e();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: d */
    public final void mo629d(int i) throws f81 {
        if (this.f14569p != i) {
            throw new f81("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: i */
    public final int mo632i() {
        return this.f14567n - this.f14568o;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: k */
    public final boolean mo634k() {
        return this.f14567n == this.f14566m;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: n */
    public final void mo635n(int i) {
        this.f14570q = i;
        int i2 = this.f14565f;
        if (i <= i2) {
            this.f14566m = i;
        } else {
            this.f14566m = i2;
        }
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: o */
    public final int mo636o(int i) {
        if (i < 0) {
            throw f81.m2996e();
        }
        int i2 = this.f14567n;
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
            if (i > Integer.MAX_VALUE - (i2 - this.f14568o)) {
                throw new f81("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
        }
        int i4 = this.f14570q;
        if (i3 > i4) {
            throw f81.m2998g();
        }
        this.f14570q = i3;
        int i5 = this.f14565f;
        if (i3 <= i5) {
            this.f14566m = i3;
            return i4;
        }
        this.f14566m = i5;
        return i4;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: p */
    public final boolean mo637p() {
        return m8643Q() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: q */
    public final C1100zk mo638q() throws f81 {
        byte[] bArrCopyOfRange;
        int iM8641O = m8641O();
        byte[] bArr = this.f14564e;
        if (iM8641O > 0) {
            int i = this.f14566m;
            int i2 = this.f14567n;
            if (iM8641O <= i - i2) {
                C1100zk c1100zkM1079x = AbstractC0074bl.m1079x(bArr, i2, iM8641O);
                this.f14567n += iM8641O;
                return c1100zkM1079x;
            }
        }
        if (iM8641O == 0) {
            return AbstractC0074bl.f1327b;
        }
        if (iM8641O > 0) {
            int i3 = this.f14566m;
            int i4 = this.f14567n;
            if (iM8641O <= i3 - i4) {
                int i5 = iM8641O + i4;
                this.f14567n = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (iM8641O <= 0) {
                    throw f81.m2998g();
                }
                if (iM8641O == 0) {
                    throw f81.m2996e();
                }
                bArrCopyOfRange = z61.f15270a;
            }
        } else {
            if (iM8641O <= 0) {
                throw f81.m2998g();
            }
            if (iM8641O == 0) {
                throw f81.m2996e();
            }
            bArrCopyOfRange = z61.f15270a;
        }
        C1100zk c1100zk = AbstractC0074bl.f1327b;
        return bArrCopyOfRange.length == 0 ? AbstractC0074bl.f1327b : new C1100zk(bArrCopyOfRange);
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: r */
    public final double mo639r() {
        return Double.longBitsToDouble(m8639M());
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: s */
    public final int mo640s() {
        return m8640N();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: t */
    public final int mo641t() {
        return m8638L();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: u */
    public final long mo642u() {
        return m8639M();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: v */
    public final float mo643v() {
        return Float.intBitsToFloat(m8638L());
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: w */
    public final int mo644w() {
        return m8640N();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: x */
    public final long mo645x() {
        return m8643Q();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: y */
    public final int mo646y() {
        return m8638L();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: z */
    public final long mo647z() {
        return m8639M();
    }
}
