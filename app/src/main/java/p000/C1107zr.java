package p000;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: renamed from: zr */
/* JADX INFO: loaded from: classes.dex */
public final class C1107zr extends AbstractC0081bs {

    /* JADX INFO: renamed from: d */
    public final FileInputStream f15708d;

    /* JADX INFO: renamed from: e */
    public final byte[] f15709e;

    /* JADX INFO: renamed from: f */
    public int f15710f;

    /* JADX INFO: renamed from: g */
    public int f15711g;

    /* JADX INFO: renamed from: h */
    public int f15712h;

    /* JADX INFO: renamed from: i */
    public int f15713i;

    /* JADX INFO: renamed from: j */
    public int f15714j;

    /* JADX INFO: renamed from: k */
    public int f15715k = Integer.MAX_VALUE;

    public C1107zr(FileInputStream fileInputStream) {
        Charset charset = a71.f92a;
        this.f15708d = fileInputStream;
        this.f15709e = new byte[4096];
        this.f15710f = 0;
        this.f15712h = 0;
        this.f15714j = 0;
    }

    /* JADX INFO: renamed from: D */
    public final byte[] m9236D(int i) throws IOException {
        byte[] bArrM9237E = m9237E(i);
        if (bArrM9237E != null) {
            return bArrM9237E;
        }
        int i2 = this.f15712h;
        int i3 = this.f15710f;
        int length = i3 - i2;
        this.f15714j += i3;
        this.f15712h = 0;
        this.f15710f = 0;
        ArrayList arrayListM9238F = m9238F(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f15709e, i2, bArr, 0, length);
        int size = arrayListM9238F.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListM9238F.get(i4);
            i4++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: E */
    public final byte[] m9237E(int i) throws IOException {
        if (i == 0) {
            return a71.f93b;
        }
        if (i < 0) {
            throw g81.m3285d();
        }
        int i2 = this.f15714j;
        int i3 = this.f15712h;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new g81("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.f15715k;
        if (i4 > i5) {
            m9246N((i5 - i2) - i3);
            throw g81.m3286e();
        }
        int i6 = this.f15710f - i3;
        int i7 = i - i6;
        FileInputStream fileInputStream = this.f15708d;
        if (i7 >= 4096) {
            try {
                if (i7 > fileInputStream.available()) {
                    return null;
                }
            } catch (g81 e) {
                e.f4393a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f15709e, this.f15712h, bArr, 0, i6);
        this.f15714j += this.f15710f;
        this.f15712h = 0;
        this.f15710f = 0;
        while (i6 < i) {
            try {
                int i8 = fileInputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw g81.m3286e();
                }
                this.f15714j += i8;
                i6 += i8;
            } catch (g81 e2) {
                e2.f4393a = true;
                throw e2;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: F */
    public final ArrayList m9238F(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.f15708d.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    throw g81.m3286e();
                }
                this.f15714j += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G */
    public final int m9239G() throws g81 {
        int i = this.f15712h;
        if (this.f15710f - i < 4) {
            m9245M(4);
            i = this.f15712h;
        }
        this.f15712h = i + 4;
        byte[] bArr = this.f15709e;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: H */
    public final long m9240H() throws g81 {
        int i = this.f15712h;
        if (this.f15710f - i < 8) {
            m9245M(8);
            i = this.f15712h;
        }
        this.f15712h = i + 8;
        byte[] bArr = this.f15709e;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: I */
    public final int m9241I() {
        int i;
        int i2 = this.f15712h;
        int i3 = this.f15710f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f15709e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f15712h = i4;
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
                this.f15712h = i5;
                return i;
            }
        }
        return (int) m9243K();
    }

    /* JADX INFO: renamed from: J */
    public final long m9242J() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f15712h;
        int i2 = this.f15710f;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f15709e;
            byte b = bArr[i];
            if (b >= 0) {
                this.f15712h = i3;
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
                this.f15712h = i4;
                return j;
            }
        }
        return m9243K();
    }

    /* JADX INFO: renamed from: K */
    public final long m9243K() throws g81 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f15712h == this.f15710f) {
                m9245M(1);
            }
            int i2 = this.f15712h;
            this.f15712h = i2 + 1;
            byte b = this.f15709e[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw g81.m3284c();
    }

    /* JADX INFO: renamed from: L */
    public final void m9244L() {
        int i = this.f15710f + this.f15711g;
        this.f15710f = i;
        int i2 = this.f15714j + i;
        int i3 = this.f15715k;
        if (i2 <= i3) {
            this.f15711g = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f15711g = i4;
        this.f15710f = i - i4;
    }

    /* JADX INFO: renamed from: M */
    public final void m9245M(int i) throws g81 {
        if (m9247O(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.f15714j) - this.f15712h) {
            throw g81.m3286e();
        }
        throw new g81("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: N */
    public final void m9246N(int i) throws g81 {
        int i2 = this.f15710f;
        int i3 = this.f15712h;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.f15712h = i3 + i;
            return;
        }
        FileInputStream fileInputStream = this.f15708d;
        if (i < 0) {
            throw g81.m3285d();
        }
        int i5 = this.f15714j;
        int i6 = i5 + i3;
        int i7 = i6 + i;
        int i8 = this.f15715k;
        if (i7 > i8) {
            m9246N((i8 - i5) - i3);
            throw g81.m3286e();
        }
        this.f15714j = i6;
        this.f15710f = 0;
        this.f15712h = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long jSkip = fileInputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (g81 e) {
                    e.f4393a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f15714j += i4;
                m9244L();
                throw th;
            }
        }
        this.f15714j += i4;
        m9244L();
        if (i4 >= i) {
            return;
        }
        int i9 = this.f15710f;
        int i10 = i9 - this.f15712h;
        this.f15712h = i9;
        m9245M(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.f15710f;
            if (i11 <= i12) {
                this.f15712h = i11;
                return;
            } else {
                i10 += i12;
                this.f15712h = i12;
                m9245M(1);
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final boolean m9247O(int i) throws IOException {
        FileInputStream fileInputStream = this.f15708d;
        int i2 = this.f15712h;
        int i3 = i2 + i;
        int i4 = this.f15710f;
        if (i3 <= i4) {
            C0933v1.m7860g(li2.m5066g("refillBuffer() called when ", i, " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.f15714j;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.f15715k) {
            byte[] bArr = this.f15709e;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.f15714j += i2;
                this.f15710f -= i2;
                this.f15712h = 0;
            }
            int i6 = this.f15710f;
            try {
                int i7 = fileInputStream.read(bArr, i6, Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.f15714j) - i6));
                if (i7 == 0 || i7 < -1 || i7 > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i7 + "\nThe InputStream implementation is buggy.");
                }
                if (i7 > 0) {
                    this.f15710f += i7;
                    m9244L();
                    if (this.f15710f >= i) {
                        return true;
                    }
                    return m9247O(i);
                }
            } catch (g81 e) {
                e.f4393a = true;
                throw e;
            }
        }
        return false;
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: a */
    public final void mo1165a(int i) throws g81 {
        if (this.f15713i != i) {
            throw new g81("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: b */
    public final int mo1166b() {
        return this.f15714j + this.f15712h;
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: c */
    public final boolean mo1167c() {
        return this.f15712h == this.f15710f && !m9247O(1);
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: d */
    public final void mo1168d(int i) {
        this.f15715k = i;
        m9244L();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: e */
    public final int mo1169e(int i) throws g81 {
        if (i < 0) {
            throw g81.m3285d();
        }
        int i2 = this.f15714j + this.f15712h + i;
        if (i2 < 0) {
            throw new g81("Failed to parse the message.");
        }
        int i3 = this.f15715k;
        if (i2 > i3) {
            throw g81.m3286e();
        }
        this.f15715k = i2;
        m9244L();
        return i3;
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: f */
    public final boolean mo1170f() {
        return m9242J() != 0;
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: g */
    public final C0022al mo1171g() throws IOException {
        int iM9241I = m9241I();
        int i = this.f15710f;
        int i2 = this.f15712h;
        int i3 = i - i2;
        byte[] bArr = this.f15709e;
        if (iM9241I <= i3 && iM9241I > 0) {
            C0022al c0022alM244q = C0022al.m244q(bArr, i2, iM9241I);
            this.f15712h += iM9241I;
            return c0022alM244q;
        }
        if (iM9241I == 0) {
            return C0022al.f316c;
        }
        if (iM9241I < 0) {
            throw g81.m3285d();
        }
        byte[] bArrM9237E = m9237E(iM9241I);
        if (bArrM9237E != null) {
            return C0022al.m244q(bArrM9237E, 0, bArrM9237E.length);
        }
        int i4 = this.f15712h;
        int i5 = this.f15710f;
        int length = i5 - i4;
        this.f15714j += i5;
        this.f15712h = 0;
        this.f15710f = 0;
        ArrayList arrayListM9238F = m9238F(iM9241I - length);
        byte[] bArr2 = new byte[iM9241I];
        System.arraycopy(bArr, i4, bArr2, 0, length);
        int size = arrayListM9238F.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayListM9238F.get(i6);
            i6++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C0022al c0022al = C0022al.f316c;
        return new C0022al(bArr2);
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: h */
    public final double mo1172h() {
        return Double.longBitsToDouble(m9240H());
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: i */
    public final int mo1173i() {
        return m9241I();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: j */
    public final int mo1174j() {
        return m9239G();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: k */
    public final long mo1175k() {
        return m9240H();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: l */
    public final float mo1176l() {
        return Float.intBitsToFloat(m9239G());
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: m */
    public final int mo1177m() {
        return m9241I();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: n */
    public final long mo1178n() {
        return m9242J();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: o */
    public final int mo1179o() {
        return m9239G();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: p */
    public final long mo1180p() {
        return m9240H();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: q */
    public final int mo1181q() {
        int iM9241I = m9241I();
        return (-(iM9241I & 1)) ^ (iM9241I >>> 1);
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: r */
    public final long mo1182r() {
        long jM9242J = m9242J();
        return (-(jM9242J & 1)) ^ (jM9242J >>> 1);
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: s */
    public final String mo1183s() throws g81 {
        int iM9241I = m9241I();
        byte[] bArr = this.f15709e;
        if (iM9241I > 0) {
            int i = this.f15710f;
            int i2 = this.f15712h;
            if (iM9241I <= i - i2) {
                String str = new String(bArr, i2, iM9241I, a71.f92a);
                this.f15712h += iM9241I;
                return str;
            }
        }
        if (iM9241I == 0) {
            return "";
        }
        if (iM9241I < 0) {
            throw g81.m3285d();
        }
        if (iM9241I > this.f15710f) {
            return new String(m9236D(iM9241I), a71.f92a);
        }
        m9245M(iM9241I);
        String str2 = new String(bArr, this.f15712h, iM9241I, a71.f92a);
        this.f15712h += iM9241I;
        return str2;
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: t */
    public final String mo1184t() throws IOException {
        int iM9241I = m9241I();
        int i = this.f15712h;
        int i2 = this.f15710f;
        int i3 = i2 - i;
        byte[] bArrM9236D = this.f15709e;
        if (iM9241I <= i3 && iM9241I > 0) {
            this.f15712h = i + iM9241I;
        } else {
            if (iM9241I == 0) {
                return "";
            }
            if (iM9241I < 0) {
                throw g81.m3285d();
            }
            i = 0;
            if (iM9241I <= i2) {
                m9245M(iM9241I);
                this.f15712h = iM9241I;
            } else {
                bArrM9236D = m9236D(iM9241I);
            }
        }
        return gw2.f4714a.mo1223h(bArrM9236D, i, iM9241I);
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: u */
    public final int mo1185u() throws g81 {
        if (mo1167c()) {
            this.f15713i = 0;
            return 0;
        }
        int iM9241I = m9241I();
        this.f15713i = iM9241I;
        if ((iM9241I >>> 3) != 0) {
            return iM9241I;
        }
        throw new g81("Protocol message contained an invalid tag (zero).");
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: v */
    public final int mo1186v() {
        return m9241I();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: w */
    public final long mo1187w() {
        return m9242J();
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: x */
    public final boolean mo1188x(int i) throws g81 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m9246N(8);
                return true;
            }
            if (i2 == 2) {
                m9246N(m9241I());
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
            m9246N(4);
            return true;
        }
        int i4 = this.f15710f - this.f15712h;
        byte[] bArr = this.f15709e;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f15712h;
                this.f15712h = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw g81.m3284c();
        }
        while (i3 < 10) {
            if (this.f15712h == this.f15710f) {
                m9245M(1);
            }
            int i6 = this.f15712h;
            this.f15712h = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw g81.m3284c();
        return true;
    }
}
