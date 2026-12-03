package p000;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class jd3 extends AbstractC0370g1 {

    /* JADX INFO: renamed from: d */
    public final ByteArrayInputStream f6142d;

    /* JADX INFO: renamed from: m */
    public int f6145m;

    /* JADX INFO: renamed from: o */
    public int f6147o;

    /* JADX INFO: renamed from: q */
    public int f6149q = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e */
    public final byte[] f6143e = new byte[4096];

    /* JADX INFO: renamed from: f */
    public int f6144f = 0;

    /* JADX INFO: renamed from: n */
    public int f6146n = 0;

    /* JADX INFO: renamed from: p */
    public int f6148p = 0;

    public /* synthetic */ jd3(ByteArrayInputStream byteArrayInputStream) {
        this.f6142d = byteArrayInputStream;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m4454I(int i, int i2, int i3) {
        return i3 < i || i2 > i3 - i;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: A */
    public final String mo3225A() throws IOException {
        int iMo3238n = mo3238n();
        int i = this.f6146n;
        int i2 = this.f6144f;
        int i3 = i2 - i;
        byte[] bArrM4461K = this.f6143e;
        if (iMo3238n <= i3 && iMo3238n > 0) {
            this.f6146n = i + iMo3238n;
        } else {
            if (iMo3238n == 0) {
                return "";
            }
            if (iMo3238n < 0) {
                xv2.m8666i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return null;
            }
            i = 0;
            if (iMo3238n <= i2) {
                m4459H(iMo3238n);
                this.f6146n = iMo3238n;
            } else {
                bArrM4461K = m4461K(iMo3238n);
            }
        }
        return re3.m6984c(bArrM4461K, i, iMo3238n);
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: B */
    public final void mo3226B() throws vd3 {
        if (this.f6147o == 0) {
            return;
        }
        xv2.m8666i("Protocol message end-group tag did not match expected tag.");
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: C */
    public final void mo3227C(int i) {
        this.f6149q = i;
        m4458G();
    }

    /* JADX INFO: renamed from: D */
    public final long m4455D() throws vd3 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f6146n == this.f6144f) {
                m4459H(1);
            }
            int i2 = this.f6146n;
            this.f6146n = i2 + 1;
            byte b = this.f6143e[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        xv2.m8666i("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    /* JADX INFO: renamed from: E */
    public final void m4456E(int i) throws vd3 {
        ByteArrayInputStream byteArrayInputStream = this.f6142d;
        int i2 = this.f6144f;
        int i3 = this.f6146n;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.f6146n = i3 + i;
            return;
        }
        if (i < 0) {
            xv2.m8666i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return;
        }
        int i5 = this.f6148p + i3;
        if (m4454I(i5, i, Integer.MAX_VALUE)) {
            xv2.m8666i("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return;
        }
        int i6 = this.f6149q;
        if (m4454I(i5, i, i6)) {
            if (i6 >= i5) {
                m4456E(i6 - i5);
            }
            xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return;
        }
        this.f6148p = i5;
        this.f6144f = 0;
        this.f6146n = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long jSkip = byteArrayInputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(String.valueOf(byteArrayInputStream.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (vd3 e) {
                    e.f13326a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f6148p += i4;
                m4458G();
                throw th;
            }
        }
        this.f6148p += i4;
        m4458G();
        if (i4 >= i) {
            return;
        }
        int i7 = this.f6144f;
        int i8 = i7 - this.f6146n;
        this.f6146n = i7;
        m4459H(1);
        while (true) {
            int i9 = i - i8;
            int i10 = this.f6144f;
            if (i9 <= i10) {
                this.f6146n = i9;
                return;
            } else {
                i8 += i10;
                this.f6146n = i10;
                m4459H(1);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final ArrayList m4457F(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    int i3 = this.f6142d.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        return null;
                    }
                    this.f6148p += i3;
                    i2 += i3;
                } catch (vd3 e) {
                    e.f13326a = true;
                    throw e;
                }
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G */
    public final void m4458G() {
        int i = this.f6144f + this.f6145m;
        this.f6144f = i;
        int i2 = this.f6148p + i;
        int i3 = this.f6149q;
        if (i2 <= i3) {
            this.f6145m = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f6145m = i4;
        this.f6144f = i - i4;
    }

    /* JADX INFO: renamed from: H */
    public final void m4459H(int i) throws vd3 {
        if (m4460J(i)) {
            return;
        }
        if (m4454I(this.f6148p + this.f6146n, i, Integer.MAX_VALUE)) {
            xv2.m8666i("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        } else {
            xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: renamed from: J */
    public final boolean m4460J(int i) throws IOException {
        ByteArrayInputStream byteArrayInputStream = this.f6142d;
        int i2 = this.f6146n;
        int i3 = i2 + i;
        int i4 = this.f6144f;
        if (i3 <= i4) {
            C0933v1.m7860g(li2.m5066g("refillBuffer() called when ", i, " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.f6148p + i2;
        if (!m4454I(i5, i, Integer.MAX_VALUE) && !m4454I(i5, i, this.f6149q)) {
            byte[] bArr = this.f6143e;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.f6148p += i2;
                this.f6144f -= i2;
                this.f6146n = 0;
            }
            while (true) {
                int i6 = this.f6144f;
                if (i6 >= i) {
                    return true;
                }
                int i7 = (Integer.MAX_VALUE - this.f6148p) - i6;
                if (i7 > 0) {
                    try {
                        int i8 = byteArrayInputStream.read(bArr, this.f6144f, Math.min(4096 - i6, i7));
                        if (i8 == 0 || i8 < -1 || i8 > 4096) {
                            throw new IllegalStateException(String.valueOf(byteArrayInputStream.getClass()) + "#read(byte[]) returned invalid result: " + i8 + "\nThe InputStream implementation is buggy.");
                        }
                        if (i8 > 0) {
                            this.f6144f += i8;
                            m4458G();
                        }
                    } catch (vd3 e) {
                        e.f13326a = true;
                        throw e;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public final byte[] m4461K(int i) throws IOException {
        byte[] bArrM4462L = m4462L(i);
        if (bArrM4462L != null) {
            return bArrM4462L;
        }
        int i2 = this.f6146n;
        int i3 = this.f6144f;
        int i4 = i3 - i2;
        this.f6148p += i3;
        this.f6146n = 0;
        this.f6144f = 0;
        ArrayList arrayListM4457F = m4457F(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f6143e, i2, bArr, 0, i4);
        int size = arrayListM4457F.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayListM4457F.get(i5);
            i5++;
            byte[] bArr2 = (byte[]) obj;
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: L */
    public final byte[] m4462L(int i) throws IOException {
        if (i == 0) {
            return td3.f12354a;
        }
        int i2 = this.f6148p;
        int i3 = this.f6146n;
        int i4 = i2 + i3;
        if (m4454I(i4, i, Integer.MAX_VALUE)) {
            xv2.m8666i("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return null;
        }
        int i5 = this.f6149q;
        if (m4454I(i4, i, i5)) {
            if (i5 >= i4) {
                m4456E(i5 - i4);
            }
            xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        int i6 = this.f6144f - i3;
        int i7 = i - i6;
        ByteArrayInputStream byteArrayInputStream = this.f6142d;
        if (i7 >= 4096) {
            try {
                if (i7 > byteArrayInputStream.available()) {
                    return null;
                }
            } catch (vd3 e) {
                e.f13326a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f6143e, this.f6146n, bArr, 0, i6);
        this.f6148p += this.f6144f;
        this.f6146n = 0;
        this.f6144f = 0;
        while (i6 < i) {
            try {
                int i8 = byteArrayInputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return null;
                }
                this.f6148p += i8;
                i6 += i8;
            } catch (vd3 e2) {
                e2.f13326a = true;
                throw e2;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: M */
    public final int m4463M() throws vd3 {
        int i = this.f6146n;
        if (this.f6144f - i < 4) {
            m4459H(4);
            i = this.f6146n;
        }
        this.f6146n = i + 4;
        byte[] bArr = this.f6143e;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX INFO: renamed from: N */
    public final long m4464N() throws vd3 {
        int i = this.f6146n;
        if (this.f6144f - i < 8) {
            m4459H(8);
            i = this.f6146n;
        }
        this.f6146n = i + 8;
        byte[] bArr = this.f6143e;
        long j = bArr[i];
        long j2 = (((long) bArr[i + 1]) & 255) << 8;
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        long j5 = bArr[i + 4];
        return ((((long) bArr[i + 7]) & 255) << 56) | j2 | (j & 255) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* JADX INFO: renamed from: O */
    public final long m4465O() {
        long j;
        long j2;
        long j3;
        int i = this.f6146n;
        int i2 = this.f6144f;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f6143e;
            byte b = bArr[i];
            if (b >= 0) {
                this.f6146n = i3;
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
                            long j4 = (-2080896) ^ i9;
                            i4 = i8;
                            j = j4;
                        } else {
                            i6 = i + 5;
                            long j5 = ((long) i9) ^ (((long) bArr[i8]) << 28);
                            if (j5 >= 0) {
                                j2 = 266354560;
                            } else {
                                int i10 = i + 6;
                                long j6 = j5 ^ (((long) bArr[i6]) << 35);
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i6 = i + 7;
                                    j5 = j6 ^ (((long) bArr[i10]) << 42);
                                    if (j5 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i10 = i + 8;
                                        j6 = j5 ^ (((long) bArr[i6]) << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i6 = i + 9;
                                            j5 = j6 ^ (((long) bArr[i10]) << 56);
                                            if (j5 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                byte b2 = bArr[i6];
                                                long j7 = j5 ^ (((long) b2) << 63);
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
                                }
                                j = j6 ^ j3;
                                i4 = i10;
                            }
                            j = j5 ^ j2;
                        }
                    }
                    i4 = i6;
                }
                this.f6146n = i4;
                return j;
            }
        }
        return m4455D();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: a */
    public final boolean mo3228a() {
        return this.f6146n == this.f6144f && !m4460J(1);
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: c */
    public final boolean mo3229c() {
        return m4465O() != 0;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: e */
    public final double mo3230e() {
        return Double.longBitsToDouble(m4464N());
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: f */
    public final float mo3231f() {
        return Float.intBitsToFloat(m4463M());
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: h */
    public final int mo3232h() {
        int i = this.f6149q;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - (this.f6148p + this.f6146n);
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: i */
    public final int mo3233i() {
        return this.f6148p + this.f6146n;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: j */
    public final int mo3234j(int i) throws vd3 {
        if (i < 0) {
            xv2.m8666i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = this.f6148p + this.f6146n;
        if (i > Integer.MAX_VALUE - i2) {
            xv2.m8666i("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return 0;
        }
        int i3 = this.f6149q;
        if (m4454I(i2, i, i3)) {
            xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.f6149q = i2 + i;
        m4458G();
        return i3;
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: k */
    public final int mo3235k() {
        return mo3238n();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: l */
    public final int mo3236l() {
        return m4463M();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: m */
    public final int mo3237m() {
        return mo3238n();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: n */
    public final int mo3238n() {
        int i;
        int i2 = this.f6146n;
        int i3 = this.f6144f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f6143e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f6146n = i4;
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
                this.f6146n = i5;
                return i;
            }
        }
        return (int) m4455D();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: o */
    public final int mo3239o() {
        return m4463M();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: p */
    public final int mo3240p() {
        int iMo3238n = mo3238n();
        return (-(iMo3238n & 1)) ^ (iMo3238n >>> 1);
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: q */
    public final int mo3241q() throws vd3 {
        if (mo3228a()) {
            this.f6147o = 0;
            return 0;
        }
        int iMo3238n = mo3238n();
        this.f6147o = iMo3238n;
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
        return m4464N();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: u */
    public final long mo3244u() {
        return m4465O();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: v */
    public final long mo3245v() {
        return m4464N();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: w */
    public final long mo3246w() {
        long jM4465O = m4465O();
        return (-(jM4465O & 1)) ^ (jM4465O >>> 1);
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: x */
    public final long mo3247x() {
        return m4465O();
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: y */
    public final gd3 mo3248y() throws IOException {
        int iMo3238n = mo3238n();
        int i = this.f6144f;
        int i2 = this.f6146n;
        int i3 = i - i2;
        byte[] bArr = this.f6143e;
        if (iMo3238n <= i3 && iMo3238n > 0) {
            gd3 gd3VarM3686z = hd3.m3686z(bArr, i2, iMo3238n);
            this.f6146n += iMo3238n;
            return gd3VarM3686z;
        }
        if (iMo3238n == 0) {
            return hd3.f4940b;
        }
        if (iMo3238n < 0) {
            xv2.m8666i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        byte[] bArrM4462L = m4462L(iMo3238n);
        if (bArrM4462L != null) {
            return hd3.m3686z(bArrM4462L, 0, bArrM4462L.length);
        }
        int i4 = this.f6146n;
        int i5 = this.f6144f;
        int i6 = i5 - i4;
        this.f6148p += i5;
        this.f6146n = 0;
        this.f6144f = 0;
        ArrayList arrayListM4457F = m4457F(iMo3238n - i6);
        byte[] bArr2 = new byte[iMo3238n];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        int size = arrayListM4457F.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListM4457F.get(i7);
            i7++;
            byte[] bArr3 = (byte[]) obj;
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i6, length);
            i6 += length;
        }
        try {
            gd3 gd3Var = hd3.f4940b;
            return iMo3238n == 0 ? hd3.f4940b : new gd3(bArr2);
        } catch (vd3 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    @Override // p000.AbstractC0370g1
    /* JADX INFO: renamed from: z */
    public final String mo3249z() throws vd3 {
        int iMo3238n = mo3238n();
        byte[] bArr = this.f6143e;
        if (iMo3238n > 0) {
            int i = this.f6144f;
            int i2 = this.f6146n;
            if (iMo3238n <= i - i2) {
                String str = new String(bArr, i2, iMo3238n, StandardCharsets.UTF_8);
                this.f6146n += iMo3238n;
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
        if (iMo3238n > this.f6144f) {
            return new String(m4461K(iMo3238n), StandardCharsets.UTF_8);
        }
        m4459H(iMo3238n);
        String str2 = new String(bArr, this.f6146n, iMo3238n, StandardCharsets.UTF_8);
        this.f6146n += iMo3238n;
        return str2;
    }
}
