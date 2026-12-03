package p000;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: renamed from: yr */
/* JADX INFO: loaded from: classes.dex */
public final class C1070yr extends AbstractC0044as {

    /* JADX INFO: renamed from: e */
    public final InputStream f15091e;

    /* JADX INFO: renamed from: f */
    public final byte[] f15092f;

    /* JADX INFO: renamed from: m */
    public int f15093m;

    /* JADX INFO: renamed from: n */
    public int f15094n;

    /* JADX INFO: renamed from: o */
    public int f15095o;

    /* JADX INFO: renamed from: p */
    public int f15096p;

    /* JADX INFO: renamed from: q */
    public int f15097q;

    /* JADX INFO: renamed from: r */
    public int f15098r;

    public C1070yr(InputStream inputStream) {
        super(0);
        this.f15098r = Integer.MAX_VALUE;
        byte[] bArr = z61.f15270a;
        if (inputStream == null) {
            C0933v1.m7865l("input");
            throw null;
        }
        this.f15091e = inputStream;
        this.f15092f = new byte[4096];
        this.f15093m = 0;
        this.f15095o = 0;
        this.f15097q = 0;
    }

    /* JADX INFO: renamed from: L */
    public static boolean m8909L(int i, int i2, int i3) {
        return i3 < i || i2 > i3 - i;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: A */
    public final int mo616A() {
        return AbstractC0044as.m612e(m8915R());
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: B */
    public final long mo617B() {
        return AbstractC0044as.m613f(m8916S());
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: C */
    public final String mo618C() throws f81 {
        int iM8915R = m8915R();
        byte[] bArr = this.f15092f;
        if (iM8915R > 0) {
            int i = this.f15093m;
            int i2 = this.f15095o;
            if (iM8915R <= i - i2) {
                String str = new String(bArr, i2, iM8915R, StandardCharsets.UTF_8);
                this.f15095o += iM8915R;
                return str;
            }
        }
        if (iM8915R == 0) {
            return "";
        }
        if (iM8915R < 0) {
            throw f81.m2996e();
        }
        if (iM8915R > this.f15093m) {
            return new String(m8910M(iM8915R), StandardCharsets.UTF_8);
        }
        m8919V(iM8915R);
        String str2 = new String(bArr, this.f15095o, iM8915R, StandardCharsets.UTF_8);
        this.f15095o += iM8915R;
        return str2;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: D */
    public final String mo619D() throws IOException {
        int iM8915R = m8915R();
        int i = this.f15095o;
        int i2 = this.f15093m;
        int i3 = i2 - i;
        byte[] bArrM8910M = this.f15092f;
        if (iM8915R <= i3 && iM8915R > 0) {
            this.f15095o = i + iM8915R;
        } else {
            if (iM8915R == 0) {
                return "";
            }
            if (iM8915R < 0) {
                throw f81.m2996e();
            }
            i = 0;
            if (iM8915R <= i2) {
                m8919V(iM8915R);
                this.f15095o = iM8915R;
            } else {
                bArrM8910M = m8910M(iM8915R);
            }
        }
        if (iM8915R != 0) {
            return fw2.f4243a.mo741o(bArrM8910M, i, iM8915R);
        }
        e20 e20Var = fw2.f4243a;
        return "";
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: E */
    public final int mo620E() throws f81 {
        if (mo634k()) {
            this.f15096p = 0;
            return 0;
        }
        int iM8915R = m8915R();
        this.f15096p = iM8915R;
        if ((iM8915R >>> 3) != 0) {
            return iM8915R;
        }
        throw f81.m2992a();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: F */
    public final int mo621F() {
        return m8915R();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: G */
    public final long mo622G() {
        return m8916S();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: J */
    public final boolean mo625J(int i) throws f81 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m8920W(8);
                return true;
            }
            if (i2 == 2) {
                m8920W(m8915R());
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
            m8920W(4);
            return true;
        }
        int i4 = this.f15093m - this.f15095o;
        byte[] bArr = this.f15092f;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f15095o;
                this.f15095o = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw f81.m2995d();
        }
        while (i3 < 10) {
            if (this.f15095o == this.f15093m) {
                m8919V(1);
            }
            int i6 = this.f15095o;
            this.f15095o = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw f81.m2995d();
        return true;
    }

    /* JADX INFO: renamed from: M */
    public final byte[] m8910M(int i) throws IOException {
        byte[] bArrM8911N = m8911N(i);
        if (bArrM8911N != null) {
            return bArrM8911N;
        }
        int i2 = this.f15095o;
        int i3 = this.f15093m;
        int length = i3 - i2;
        this.f15097q += i3;
        this.f15095o = 0;
        this.f15093m = 0;
        ArrayList arrayListM8912O = m8912O(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f15092f, i2, bArr, 0, length);
        int size = arrayListM8912O.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListM8912O.get(i4);
            i4++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: N */
    public final byte[] m8911N(int i) throws IOException {
        if (i == 0) {
            return z61.f15270a;
        }
        if (i < 0) {
            throw f81.m2996e();
        }
        int i2 = this.f15097q + this.f15095o;
        if (m8909L(i2, i, Integer.MAX_VALUE)) {
            throw new f81("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (m8909L(i2, i, this.f15098r)) {
            int i3 = this.f15098r;
            if (i3 >= i2) {
                m8920W(i3 - i2);
            }
            throw f81.m2998g();
        }
        int i4 = this.f15093m - this.f15095o;
        int i5 = i - i4;
        InputStream inputStream = this.f15091e;
        if (i5 >= 4096) {
            try {
                if (i5 > inputStream.available()) {
                    return null;
                }
            } catch (f81 e) {
                e.f3823a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f15092f, this.f15095o, bArr, 0, i4);
        this.f15097q += this.f15093m;
        this.f15095o = 0;
        this.f15093m = 0;
        while (i4 < i) {
            try {
                int i6 = inputStream.read(bArr, i4, i - i4);
                if (i6 == -1) {
                    throw f81.m2998g();
                }
                this.f15097q += i6;
                i4 += i6;
            } catch (f81 e2) {
                e2.f3823a = true;
                throw e2;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: O */
    public final ArrayList m8912O(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    int i3 = this.f15091e.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw f81.m2998g();
                    }
                    this.f15097q += i3;
                    i2 += i3;
                } catch (f81 e) {
                    e.f3823a = true;
                    throw e;
                }
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    public final int m8913P() throws f81 {
        int i = this.f15095o;
        if (this.f15093m - i < 4) {
            m8919V(4);
            i = this.f15095o;
        }
        this.f15095o = i + 4;
        byte[] bArr = this.f15092f;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: Q */
    public final long m8914Q() throws f81 {
        int i = this.f15095o;
        if (this.f15093m - i < 8) {
            m8919V(8);
            i = this.f15095o;
        }
        this.f15095o = i + 8;
        byte[] bArr = this.f15092f;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: R */
    public final int m8915R() {
        int i;
        int i2 = this.f15095o;
        int i3 = this.f15093m;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f15092f;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f15095o = i4;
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
                this.f15095o = i5;
                return i;
            }
        }
        return (int) m8917T();
    }

    /* JADX INFO: renamed from: S */
    public final long m8916S() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f15095o;
        int i2 = this.f15093m;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f15092f;
            byte b = bArr[i];
            if (b >= 0) {
                this.f15095o = i3;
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
                this.f15095o = i4;
                return j;
            }
        }
        return m8917T();
    }

    /* JADX INFO: renamed from: T */
    public final long m8917T() throws f81 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f15095o == this.f15093m) {
                m8919V(1);
            }
            int i2 = this.f15095o;
            this.f15095o = i2 + 1;
            byte b = this.f15092f[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw f81.m2995d();
    }

    /* JADX INFO: renamed from: U */
    public final void m8918U() {
        int i = this.f15093m + this.f15094n;
        this.f15093m = i;
        int i2 = this.f15097q + i;
        int i3 = this.f15098r;
        if (i2 <= i3) {
            this.f15094n = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f15094n = i4;
        this.f15093m = i - i4;
    }

    /* JADX INFO: renamed from: V */
    public final void m8919V(int i) throws f81 {
        if (m8921X(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.f15097q) - this.f15095o) {
            throw f81.m2998g();
        }
        throw new f81("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    /* JADX INFO: renamed from: W */
    public final void m8920W(int i) throws f81 {
        int i2 = this.f15093m;
        int i3 = this.f15095o;
        if (i <= i2 - i3 && i >= 0) {
            this.f15095o = i3 + i;
            return;
        }
        InputStream inputStream = this.f15091e;
        if (i < 0) {
            throw f81.m2996e();
        }
        int i4 = this.f15097q + i3;
        if (m8909L(i4, i, Integer.MAX_VALUE)) {
            throw new f81("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (m8909L(i4, i, this.f15098r)) {
            int i5 = this.f15098r;
            if (i5 >= i4) {
                m8920W(i5 - i4);
            }
            throw f81.m2998g();
        }
        int i6 = this.f15097q;
        int i7 = this.f15095o;
        this.f15097q = i6 + i7;
        int i8 = this.f15093m - i7;
        this.f15093m = 0;
        this.f15095o = 0;
        while (i8 < i) {
            long j = i - i8;
            try {
                try {
                    long jSkip = inputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i8 += (int) jSkip;
                    }
                } catch (f81 e) {
                    e.f3823a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f15097q += i8;
                m8918U();
                throw th;
            }
        }
        this.f15097q += i8;
        m8918U();
        if (i8 >= i) {
            return;
        }
        int i9 = this.f15093m;
        int i10 = i9 - this.f15095o;
        this.f15095o = i9;
        m8919V(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.f15093m;
            if (i11 <= i12) {
                this.f15095o = i11;
                return;
            } else {
                i10 += i12;
                this.f15095o = i12;
                m8919V(1);
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final boolean m8921X(int i) throws IOException {
        InputStream inputStream = this.f15091e;
        int i2 = this.f15095o;
        if (i2 + i <= this.f15093m) {
            C0933v1.m7860g(li2.m5066g("refillBuffer() called when ", i, " bytes were already available in buffer"));
            return false;
        }
        int i3 = this.f15097q + i2;
        if (!m8909L(i3, i, Integer.MAX_VALUE) && !m8909L(i3, i, this.f15098r)) {
            int i4 = this.f15095o;
            byte[] bArr = this.f15092f;
            if (i4 > 0) {
                int i5 = this.f15093m;
                if (i5 > i4) {
                    System.arraycopy(bArr, i4, bArr, 0, i5 - i4);
                }
                this.f15097q += i4;
                this.f15093m -= i4;
                this.f15095o = 0;
            }
            int i6 = this.f15093m;
            try {
                int i7 = inputStream.read(bArr, i6, Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.f15097q) - i6));
                if (i7 == 0 || i7 < -1 || i7 > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i7 + "\nThe InputStream implementation is buggy.");
                }
                if (i7 > 0) {
                    this.f15093m += i7;
                    m8918U();
                    if (this.f15093m >= i || m8921X(i)) {
                        return true;
                    }
                }
            } catch (f81 e) {
                e.f3823a = true;
                throw e;
            }
        }
        return false;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: d */
    public final void mo629d(int i) throws f81 {
        if (this.f15096p != i) {
            throw new f81("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: i */
    public final int mo632i() {
        return this.f15097q + this.f15095o;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: k */
    public final boolean mo634k() {
        return this.f15095o == this.f15093m && !m8921X(1);
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: n */
    public final void mo635n(int i) {
        this.f15098r = i;
        m8918U();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: o */
    public final int mo636o(int i) throws f81 {
        if (i < 0) {
            throw f81.m2996e();
        }
        int i2 = this.f15097q + this.f15095o;
        if (i > Integer.MAX_VALUE - i2) {
            throw new f81("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (m8909L(i2, i, this.f15098r)) {
            throw f81.m2998g();
        }
        int i3 = this.f15098r;
        this.f15098r = i2 + i;
        m8918U();
        return i3;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: p */
    public final boolean mo637p() {
        return m8916S() != 0;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: q */
    public final C1100zk mo638q() throws IOException {
        int iM8915R = m8915R();
        int i = this.f15093m;
        int i2 = this.f15095o;
        int i3 = i - i2;
        byte[] bArr = this.f15092f;
        if (iM8915R <= i3 && iM8915R > 0) {
            C1100zk c1100zkM1079x = AbstractC0074bl.m1079x(bArr, i2, iM8915R);
            this.f15095o += iM8915R;
            return c1100zkM1079x;
        }
        if (iM8915R == 0) {
            return AbstractC0074bl.f1327b;
        }
        if (iM8915R < 0) {
            throw f81.m2996e();
        }
        byte[] bArrM8911N = m8911N(iM8915R);
        if (bArrM8911N != null) {
            return AbstractC0074bl.m1079x(bArrM8911N, 0, bArrM8911N.length);
        }
        int i4 = this.f15095o;
        int i5 = this.f15093m;
        int length = i5 - i4;
        this.f15097q += i5;
        this.f15095o = 0;
        this.f15093m = 0;
        ArrayList arrayListM8912O = m8912O(iM8915R - length);
        byte[] bArr2 = new byte[iM8915R];
        System.arraycopy(bArr, i4, bArr2, 0, length);
        int size = arrayListM8912O.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayListM8912O.get(i6);
            i6++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C1100zk c1100zk = AbstractC0074bl.f1327b;
        try {
            return iM8915R == 0 ? AbstractC0074bl.f1327b : new C1100zk(bArr2);
        } catch (f81 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: r */
    public final double mo639r() {
        return Double.longBitsToDouble(m8914Q());
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: s */
    public final int mo640s() {
        return m8915R();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: t */
    public final int mo641t() {
        return m8913P();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: u */
    public final long mo642u() {
        return m8914Q();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: v */
    public final float mo643v() {
        return Float.intBitsToFloat(m8913P());
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: w */
    public final int mo644w() {
        return m8915R();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: x */
    public final long mo645x() {
        return m8916S();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: y */
    public final int mo646y() {
        return m8913P();
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: z */
    public final long mo647z() {
        return m8914Q();
    }
}
