package p000;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class id3 extends AbstractC0370g1 {

    /* JADX INFO: renamed from: d */
    public final byte[] f5483d;

    /* JADX INFO: renamed from: e */
    public final int f5484e;

    /* JADX INFO: renamed from: f */
    public int f5485f;

    /* JADX INFO: renamed from: m */
    public int f5486m;

    /* JADX INFO: renamed from: n */
    public final int f5487n;

    /* JADX INFO: renamed from: o */
    public int f5488o;

    /* JADX INFO: renamed from: p */
    public int f5489p = Integer.MAX_VALUE;

    public /* synthetic */ id3(byte[] bArr, int i, int i2) {
        this.f5483d = bArr;
        int i3 = i2 + i;
        this.f5484e = i3;
        this.f5485f = i3;
        this.f5486m = i;
        this.f5487n = i;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: A */
    public final String mo3225A() throws vd3 {
        int iMo3238n = mo3238n();
        if (iMo3238n > 0) {
            int i = this.f5485f;
            int i2 = this.f5486m;
            if (iMo3238n <= i - i2) {
                String strM6984c = re3.m6984c(this.f5483d, i2, iMo3238n);
                this.f5486m += iMo3238n;
                return strM6984c;
            }
        }
        if (iMo3238n == 0) {
            return "";
        }
        if (iMo3238n <= 0) {
            xv2.m8666i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: B */
    public final void mo3226B() {
        if (this.f5488o == 0) {
            return;
        }
        xv2.m8666i("Protocol message end-group tag did not match expected tag.");
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: C */
    public final void mo3227C(int i) {
        this.f5489p = i;
        int i2 = this.f5484e;
        if (i > i2) {
            i = i2;
        }
        this.f5485f = i;
    }

    /* JADX INFO: renamed from: D */
    public final int m4009D() throws vd3 {
        int i = this.f5486m;
        if (this.f5485f - i < 4) {
            xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.f5486m = i + 4;
        byte[] bArr = this.f5483d;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX INFO: renamed from: E */
    public final long m4010E() throws vd3 {
        int i = this.f5486m;
        if (this.f5485f - i < 8) {
            xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0L;
        }
        this.f5486m = i + 8;
        byte[] bArr = this.f5483d;
        long j = bArr[i];
        long j2 = (((long) bArr[i + 1]) & 255) << 8;
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        long j5 = bArr[i + 4];
        return ((((long) bArr[i + 7]) & 255) << 56) | j2 | (j & 255) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* JADX INFO: renamed from: F */
    public final long m4011F() throws vd3 {
        long j;
        long j2;
        long j3;
        int i = this.f5486m;
        int i2 = this.f5485f;
        byte[] bArr = this.f5483d;
        if (i2 != i) {
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.f5486m = i3;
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
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j = (-2080896) ^ i9;
                            i4 = i8;
                        } else {
                            i6 = i + 5;
                            long j4 = (((long) bArr[i8]) << 28) ^ ((long) i9);
                            if (j4 >= 0) {
                                j = j4 ^ 266354560;
                            } else {
                                i4 = i + 6;
                                long j5 = (((long) bArr[i6]) << 35) ^ j4;
                                if (j5 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    int i10 = i + 7;
                                    long j6 = j5 ^ (((long) bArr[i4]) << 42);
                                    if (j6 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i4 = i + 8;
                                        j5 = j6 ^ (((long) bArr[i10]) << 49);
                                        if (j5 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i10 = i + 9;
                                            j6 = j5 ^ (((long) bArr[i4]) << 56);
                                            if (j6 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                byte b2 = bArr[i10];
                                                long j7 = j6 ^ (((long) b2) << 63);
                                                if (j7 >= 0) {
                                                    int i11 = i + 10;
                                                    if (b2 >= 0) {
                                                        j = j7 ^ (-9151873028817141888L);
                                                        i4 = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    j = j6 ^ j2;
                                    i4 = i10;
                                }
                                j = j3 ^ j5;
                            }
                        }
                    }
                    i4 = i6;
                }
                this.f5486m = i4;
                return j;
            }
        }
        long j8 = 0;
        for (int i12 = 0; i12 < 64; i12 += 7) {
            int i13 = this.f5486m;
            if (i13 == this.f5485f) {
                xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0L;
            }
            this.f5486m = i13 + 1;
            byte b3 = bArr[i13];
            j8 |= ((long) (b3 & 127)) << i12;
            if ((b3 & 128) == 0) {
                return j8;
            }
        }
        xv2.m8666i("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: a */
    public final boolean mo3228a() {
        return this.f5486m == this.f5485f;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: c */
    public final boolean mo3229c() {
        return m4011F() != 0;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: e */
    public final double mo3230e() {
        return Double.longBitsToDouble(m4010E());
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: f */
    public final float mo3231f() {
        return Float.intBitsToFloat(m4009D());
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: h */
    public final int mo3232h() {
        int i = this.f5489p;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.f5486m;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: i */
    public final int mo3233i() {
        return this.f5486m - this.f5487n;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: j */
    public final int mo3234j(int i) throws vd3 {
        if (i < 0) {
            xv2.m8666i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = this.f5486m;
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
            if (i > Integer.MAX_VALUE - (i2 - this.f5487n)) {
                xv2.m8666i("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
                return 0;
            }
        }
        int i4 = this.f5489p;
        if (i3 > i4) {
            xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.f5489p = i3;
        int i5 = this.f5484e;
        if (i3 > i5) {
            i3 = i5;
        }
        this.f5485f = i3;
        return i4;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: k */
    public final int mo3235k() {
        return mo3238n();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: l */
    public final int mo3236l() {
        return m4009D();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: m */
    public final int mo3237m() {
        return mo3238n();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0072 A[PHI: r5
      0x0072: PHI (r5v5 int) = (r5v4 int), (r5v9 int), (r5v11 int) binds: [B:17:0x0045, B:21:0x0051, B:25:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: n */
    public final int mo3238n() throws vd3 {
        try {
            int i = this.f5486m;
            byte[] bArr = this.f5483d;
            int i2 = i + 1;
            int i3 = bArr[i];
            if (i3 < 0) {
                int i4 = i + 2;
                int i5 = (bArr[i2] << 7) ^ i3;
                if (i5 < 0) {
                    i3 = (i5 == true ? 1 : 0) ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (i5 == true ? 1 : 0) ^ (bArr[i4] << 14);
                    if (i7 >= 0) {
                        int i8 = i7 ^ 16256;
                        i2 = i6;
                        i3 = i8;
                    } else {
                        i4 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            i3 = i9 ^ (-2080896);
                        } else {
                            int i10 = i + 5;
                            int i11 = bArr[i4];
                            int i12 = (i9 ^ (i11 << 28)) ^ 266354560;
                            if (i11 < 0) {
                                i4 = i + 6;
                                if (bArr[i10] < 0) {
                                    i10 = i + 7;
                                    if (bArr[i4] < 0) {
                                        i4 = i + 8;
                                        if (bArr[i10] < 0) {
                                            i10 = i + 9;
                                            if (bArr[i4] < 0) {
                                                int i13 = i + 10;
                                                if (bArr[i10] < 0) {
                                                    throw new vd3("CodedInputStream encountered a malformed varint.");
                                                }
                                                i3 = i12;
                                                i2 = i13;
                                            } else {
                                                int i14 = i10;
                                                i3 = i12;
                                                i2 = i14;
                                            }
                                        }
                                    } else {
                                        int i15 = i10;
                                        i3 = i12;
                                        i2 = i15;
                                    }
                                }
                                i3 = i12;
                            } else {
                                int i16 = i10;
                                i3 = i12;
                                i2 = i16;
                            }
                        }
                    }
                }
                i2 = i4;
            }
            this.f5486m = i2;
            if (i2 <= this.f5485f) {
                return i3;
            }
            throw new vd3("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (IndexOutOfBoundsException unused) {
            xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        } catch (vd3 e) {
            if (this.f5486m <= this.f5485f) {
                throw e;
            }
            xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: o */
    public final int mo3239o() {
        return m4009D();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: p */
    public final int mo3240p() throws vd3 {
        int iMo3238n = mo3238n();
        return (-(iMo3238n & 1)) ^ (iMo3238n >>> 1);
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: q */
    public final int mo3241q() throws vd3 {
        if (mo3228a()) {
            this.f5488o = 0;
            return 0;
        }
        int iMo3238n = mo3238n();
        this.f5488o = iMo3238n;
        if ((iMo3238n >>> 3) != 0) {
            return iMo3238n;
        }
        xv2.m8666i("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: r */
    public final int mo3242r() {
        return mo3238n();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: s */
    public final long mo3243s() {
        return m4010E();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: u */
    public final long mo3244u() {
        return m4011F();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: v */
    public final long mo3245v() {
        return m4010E();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: w */
    public final long mo3246w() throws vd3 {
        long jM4011F = m4011F();
        return (-(jM4011F & 1)) ^ (jM4011F >>> 1);
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: x */
    public final long mo3247x() {
        return m4011F();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: y */
    public final gd3 mo3248y() throws vd3 {
        int iMo3238n = mo3238n();
        byte[] bArr = this.f5483d;
        if (iMo3238n > 0) {
            int i = this.f5485f;
            int i2 = this.f5486m;
            if (iMo3238n <= i - i2) {
                gd3 gd3VarM3686z = hd3.m3686z(bArr, i2, iMo3238n);
                this.f5486m += iMo3238n;
                return gd3VarM3686z;
            }
        }
        if (iMo3238n == 0) {
            return hd3.f4940b;
        }
        if (iMo3238n > 0) {
            int i3 = this.f5485f;
            int i4 = this.f5486m;
            if (iMo3238n <= i3 - i4) {
                int i5 = iMo3238n + i4;
                this.f5486m = i5;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
                gd3 gd3Var = hd3.f4940b;
                return bArrCopyOfRange.length == 0 ? hd3.f4940b : new gd3(bArrCopyOfRange);
            }
        }
        if (iMo3238n <= 0) {
            xv2.m8666i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: z */
    public final String mo3249z() throws vd3 {
        int iMo3238n = mo3238n();
        if (iMo3238n > 0) {
            int i = this.f5485f;
            int i2 = this.f5486m;
            if (iMo3238n <= i - i2) {
                String str = new String(this.f5483d, i2, iMo3238n, StandardCharsets.UTF_8);
                this.f5486m += iMo3238n;
                return str;
            }
        }
        if (iMo3238n == 0) {
            return "";
        }
        if (iMo3238n < 0) {
            xv2.m8666i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }
}
