package p000;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: rj */
/* JADX INFO: loaded from: classes.dex */
public final class C0802rj implements InterfaceC1099zj, InterfaceC1062yj, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a */
    public de2 f11563a;

    /* JADX INFO: renamed from: b */
    public long f11564b;

    /* JADX INFO: renamed from: A */
    public final m42 m7012A() {
        return new m42(new mw1(this));
    }

    /* JADX INFO: renamed from: B */
    public final short m7013B() throws EOFException {
        short s = readShort();
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    /* JADX INFO: renamed from: C */
    public final String m7014C(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            C0933v1.m7864k(ky2.m4902c("byteCount: ", j));
            return null;
        }
        if (this.f11564b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        de2 de2Var = this.f11563a;
        de2Var.getClass();
        int i = de2Var.f2965b;
        if (((long) i) + j > de2Var.f2966c) {
            return new String(mo5223k(j), charset);
        }
        int i2 = (int) j;
        String str = new String(de2Var.f2964a, i, i2, charset);
        int i3 = de2Var.f2965b + i2;
        de2Var.f2965b = i3;
        this.f11564b -= j;
        if (i3 == de2Var.f2966c) {
            this.f11563a = de2Var.m2233a();
            fe2.m3052a(de2Var);
        }
        return str;
    }

    /* JADX INFO: renamed from: D */
    public final String m7015D() {
        return m7014C(this.f11564b, AbstractC0077bo.f1357a);
    }

    /* JADX INFO: renamed from: E */
    public final C0110cl m7016E() {
        long j = this.f11564b;
        if (j <= 2147483647L) {
            return m7017F((int) j);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f11564b).toString());
    }

    /* JADX INFO: renamed from: F */
    public final C0110cl m7017F(int i) {
        if (i == 0) {
            return C0110cl.f1730d;
        }
        do0.m2308k(this.f11564b, 0L, i);
        de2 de2Var = this.f11563a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            de2Var.getClass();
            int i5 = de2Var.f2966c;
            int i6 = de2Var.f2965b;
            if (i5 == i6) {
                C0933v1.m7857d("s.limit == s.pos");
                return null;
            }
            i3 += i5 - i6;
            i4++;
            de2Var = de2Var.f2969f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        de2 de2Var2 = this.f11563a;
        int i7 = 0;
        while (i2 < i) {
            de2Var2.getClass();
            bArr[i7] = de2Var2.f2964a;
            i2 += de2Var2.f2966c - de2Var2.f2965b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = de2Var2.f2965b;
            de2Var2.f2967d = true;
            i7++;
            de2Var2 = de2Var2.f2969f;
        }
        return new ge2(bArr, iArr);
    }

    /* JADX INFO: renamed from: G */
    public final de2 m7018G(int i) {
        if (i < 1 || i > 8192) {
            pt1.m6581o("unexpected capacity");
            return null;
        }
        de2 de2Var = this.f11563a;
        if (de2Var == null) {
            de2 de2VarM3053b = fe2.m3053b();
            this.f11563a = de2VarM3053b;
            de2VarM3053b.f2970g = de2VarM3053b;
            de2VarM3053b.f2969f = de2VarM3053b;
            return de2VarM3053b;
        }
        de2 de2Var2 = de2Var.f2970g;
        de2Var2.getClass();
        if (de2Var2.f2966c + i <= 8192 && de2Var2.f2968e) {
            return de2Var2;
        }
        de2 de2VarM3053b2 = fe2.m3053b();
        de2Var2.m2234b(de2VarM3053b2);
        return de2VarM3053b2;
    }

    /* JADX INFO: renamed from: H */
    public final void m7019H(C0110cl c0110cl) {
        c0110cl.getClass();
        c0110cl.mo1433H(this, c0110cl.mo1437q());
    }

    /* JADX INFO: renamed from: I */
    public final long m7020I(oi2 oi2Var) {
        oi2Var.getClass();
        long j = 0;
        while (true) {
            long jMo1095b = oi2Var.mo1095b(8192L, this);
            if (jMo1095b == -1) {
                return j;
            }
            j += jMo1095b;
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m7021J(int i) {
        de2 de2VarM7018G = m7018G(1);
        byte[] bArr = de2VarM7018G.f2964a;
        int i2 = de2VarM7018G.f2966c;
        de2VarM7018G.f2966c = i2 + 1;
        bArr[i2] = (byte) i;
        this.f11564b++;
    }

    /* JADX INFO: renamed from: K */
    public final void m7022K(long j) {
        boolean z;
        if (j == 0) {
            m7021J(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                m7028Q("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = AbstractC0052b.f1065a;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > AbstractC0052b.f1066b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        de2 de2VarM7018G = m7018G(i);
        byte[] bArr2 = de2VarM7018G.f2964a;
        int i2 = de2VarM7018G.f2966c + i;
        while (j != 0) {
            i2--;
            bArr2[i2] = AbstractC0052b.f1065a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr2[i2 - 1] = 45;
        }
        de2VarM7018G.f2966c += i;
        this.f11564b += (long) i;
    }

    /* JADX INFO: renamed from: L */
    public final void m7023L(long j) {
        if (j == 0) {
            m7021J(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        de2 de2VarM7018G = m7018G(i);
        byte[] bArr = de2VarM7018G.f2964a;
        int i2 = de2VarM7018G.f2966c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = AbstractC0052b.f1065a[(int) (15 & j)];
            j >>>= 4;
        }
        de2VarM7018G.f2966c += i;
        this.f11564b += (long) i;
    }

    /* JADX INFO: renamed from: M */
    public final void m7024M(int i) {
        de2 de2VarM7018G = m7018G(4);
        byte[] bArr = de2VarM7018G.f2964a;
        int i2 = de2VarM7018G.f2966c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        de2VarM7018G.f2966c = i2 + 4;
        this.f11564b += 4;
    }

    /* JADX INFO: renamed from: N */
    public final void m7025N(int i) {
        de2 de2VarM7018G = m7018G(2);
        byte[] bArr = de2VarM7018G.f2964a;
        int i2 = de2VarM7018G.f2966c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        de2VarM7018G.f2966c = i2 + 2;
        this.f11564b += 2;
    }

    /* JADX INFO: renamed from: O */
    public final void m7026O(OutputStream outputStream, long j) throws IOException {
        outputStream.getClass();
        do0.m2308k(this.f11564b, 0L, j);
        de2 de2Var = this.f11563a;
        long j2 = j;
        while (j2 > 0) {
            de2Var.getClass();
            int iMin = (int) Math.min(j2, de2Var.f2966c - de2Var.f2965b);
            outputStream.write(de2Var.f2964a, de2Var.f2965b, iMin);
            int i = de2Var.f2965b + iMin;
            de2Var.f2965b = i;
            long j3 = iMin;
            this.f11564b -= j3;
            j2 -= j3;
            if (i == de2Var.f2966c) {
                de2 de2VarM2233a = de2Var.m2233a();
                this.f11563a = de2VarM2233a;
                fe2.m3052a(de2Var);
                de2Var = de2VarM2233a;
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m7027P(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            C0933v1.m7864k(hl0.m3740e(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            C0933v1.m7864k(li2.m5065f("endIndex < beginIndex: ", i2, i, " < "));
            return;
        }
        if (i2 > str.length()) {
            StringBuilder sbM5072m = li2.m5072m("endIndex > string.length: ", i2, " > ");
            sbM5072m.append(str.length());
            throw new IllegalArgumentException(sbM5072m.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                de2 de2VarM7018G = m7018G(1);
                byte[] bArr = de2VarM7018G.f2964a;
                int i3 = de2VarM7018G.f2966c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = de2VarM7018G.f2966c;
                int i6 = (i3 + i) - i5;
                de2VarM7018G.f2966c = i5 + i6;
                this.f11564b += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    de2 de2VarM7018G2 = m7018G(2);
                    byte[] bArr2 = de2VarM7018G2.f2964a;
                    int i7 = de2VarM7018G2.f2966c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    de2VarM7018G2.f2966c = i7 + 2;
                    this.f11564b += 2;
                } else if (55296 <= cCharAt2 && cCharAt2 < 56320) {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (56320 > cCharAt3 || cCharAt3 >= 57344) {
                        m7021J(63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        de2 de2VarM7018G3 = m7018G(4);
                        byte[] bArr3 = de2VarM7018G3.f2964a;
                        int i10 = de2VarM7018G3.f2966c;
                        bArr3[i10] = (byte) ((i9 >> 18) | 240);
                        bArr3[i10 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                        bArr3[i10 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                        bArr3[i10 + 3] = (byte) ((i9 & 63) | 128);
                        de2VarM7018G3.f2966c = i10 + 4;
                        this.f11564b += 4;
                        i += 2;
                    }
                } else if (56320 > cCharAt2 || cCharAt2 >= 57344) {
                    de2 de2VarM7018G4 = m7018G(3);
                    byte[] bArr4 = de2VarM7018G4.f2964a;
                    int i11 = de2VarM7018G4.f2966c;
                    bArr4[i11] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr4[i11 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr4[i11 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    de2VarM7018G4.f2966c = i11 + 3;
                    this.f11564b += 3;
                } else {
                    m7021J(63);
                }
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m7028Q(String str) {
        str.getClass();
        m7027P(0, str.length(), str);
    }

    /* JADX INFO: renamed from: R */
    public final void m7029R(int i) {
        if (i < 128) {
            m7021J(i);
            return;
        }
        if (i < 2048) {
            de2 de2VarM7018G = m7018G(2);
            byte[] bArr = de2VarM7018G.f2964a;
            int i2 = de2VarM7018G.f2966c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            de2VarM7018G.f2966c = i2 + 2;
            this.f11564b += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            m7021J(63);
            return;
        }
        if (i < 65536) {
            de2 de2VarM7018G2 = m7018G(3);
            byte[] bArr2 = de2VarM7018G2.f2964a;
            int i3 = de2VarM7018G2.f2966c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            de2VarM7018G2.f2966c = i3 + 3;
            this.f11564b += 3;
            return;
        }
        if (i > 1114111) {
            pt1.m6581o("Unexpected code point: 0x".concat(do0.m2294G(i)));
            return;
        }
        de2 de2VarM7018G3 = m7018G(4);
        byte[] bArr3 = de2VarM7018G3.f2964a;
        int i4 = de2VarM7018G3.f2966c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        de2VarM7018G3.f2966c = i4 + 4;
        this.f11564b += 4;
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: a */
    public final yq2 mo1094a() {
        return yq2.f15087d;
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: b */
    public final long mo1095b(long j, C0802rj c0802rj) {
        c0802rj.getClass();
        if (j < 0) {
            C0933v1.m7864k(ky2.m4902c("byteCount < 0: ", j));
            return 0L;
        }
        long j2 = this.f11564b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c0802rj.mo142m(j, this);
        return j;
    }

    @Override // p000.InterfaceC1062yj
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ InterfaceC1062yj mo4955c(long j) {
        m7023L(j);
        return this;
    }

    public final Object clone() {
        C0802rj c0802rj = new C0802rj();
        if (this.f11564b == 0) {
            return c0802rj;
        }
        de2 de2Var = this.f11563a;
        de2Var.getClass();
        de2 de2VarM2235c = de2Var.m2235c();
        c0802rj.f11563a = de2VarM2235c;
        de2VarM2235c.f2970g = de2VarM2235c;
        de2VarM2235c.f2969f = de2VarM2235c;
        for (de2 de2Var2 = de2Var.f2969f; de2Var2 != de2Var; de2Var2 = de2Var2.f2969f) {
            de2 de2Var3 = de2VarM2235c.f2970g;
            de2Var3.getClass();
            de2Var2.getClass();
            de2Var3.m2234b(de2Var2.m2235c());
        }
        c0802rj.f11564b = this.f11564b;
        return c0802rj;
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: d */
    public final boolean mo5216d(long j) {
        return this.f11564b >= j;
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: e */
    public final C0110cl mo5217e(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            C0933v1.m7864k(ky2.m4902c("byteCount: ", j));
            return null;
        }
        if (this.f11564b < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new C0110cl(mo5223k(j));
        }
        C0110cl c0110clM7017F = m7017F((int) j);
        skip(j);
        return c0110clM7017F;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0802rj)) {
            return false;
        }
        long j = this.f11564b;
        C0802rj c0802rj = (C0802rj) obj;
        if (j != c0802rj.f11564b) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        de2 de2Var = this.f11563a;
        de2Var.getClass();
        de2 de2Var2 = c0802rj.f11563a;
        de2Var2.getClass();
        int i = de2Var.f2965b;
        int i2 = de2Var2.f2965b;
        long j2 = 0;
        while (j2 < this.f11564b) {
            long jMin = Math.min(de2Var.f2966c - i, de2Var2.f2966c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (de2Var.f2964a[i] != de2Var2.f2964a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == de2Var.f2966c) {
                de2Var = de2Var.f2969f;
                de2Var.getClass();
                i = de2Var.f2965b;
            }
            if (i2 == de2Var2.f2966c) {
                de2Var2 = de2Var2.f2969f;
                de2Var2.getClass();
                i2 = de2Var2.f2965b;
            }
            j2 += jMin;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m7030f() {
        skip(this.f11564b);
    }

    /* JADX INFO: renamed from: g */
    public final long m7031g() {
        long j = this.f11564b;
        if (j == 0) {
            return 0L;
        }
        de2 de2Var = this.f11563a;
        de2Var.getClass();
        de2 de2Var2 = de2Var.f2970g;
        de2Var2.getClass();
        int i = de2Var2.f2966c;
        return (i >= 8192 || !de2Var2.f2968e) ? j : j - ((long) (i - de2Var2.f2965b));
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: h */
    public final String mo5220h() {
        return mo5225n(Long.MAX_VALUE);
    }

    public final int hashCode() {
        de2 de2Var = this.f11563a;
        if (de2Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = de2Var.f2966c;
            for (int i3 = de2Var.f2965b; i3 < i2; i3++) {
                i = (i * 31) + de2Var.f2964a[i3];
            }
            de2Var = de2Var.f2969f;
            de2Var.getClass();
        } while (de2Var != this.f11563a);
        return i;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: j */
    public final boolean mo5222j() {
        return this.f11564b == 0;
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: k */
    public final byte[] mo5223k(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            C0933v1.m7864k(ky2.m4902c("byteCount: ", j));
            return null;
        }
        if (this.f11564b < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
        return bArr;
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: l */
    public final int mo5224l(wu1 wu1Var) {
        wu1Var.getClass();
        int iM808c = AbstractC0052b.m808c(this, wu1Var, false);
        if (iM808c == -1) {
            return -1;
        }
        skip(wu1Var.f14097a[iM808c].mo1437q());
        return iM808c;
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: m */
    public final void mo142m(long j, C0802rj c0802rj) {
        de2 de2VarM3053b;
        c0802rj.getClass();
        if (c0802rj == this) {
            pt1.m6581o("source == this");
            return;
        }
        do0.m2308k(c0802rj.f11564b, 0L, j);
        while (j > 0) {
            de2 de2Var = c0802rj.f11563a;
            de2Var.getClass();
            int i = de2Var.f2966c;
            de2 de2Var2 = c0802rj.f11563a;
            de2Var2.getClass();
            long j2 = i - de2Var2.f2965b;
            int i2 = 0;
            if (j < j2) {
                de2 de2Var3 = this.f11563a;
                de2 de2Var4 = de2Var3 != null ? de2Var3.f2970g : null;
                if (de2Var4 != null && de2Var4.f2968e) {
                    if ((((long) de2Var4.f2966c) + j) - ((long) (de2Var4.f2967d ? 0 : de2Var4.f2965b)) <= 8192) {
                        de2 de2Var5 = c0802rj.f11563a;
                        de2Var5.getClass();
                        de2Var5.m2236d(de2Var4, (int) j);
                        c0802rj.f11564b -= j;
                        this.f11564b += j;
                        return;
                    }
                }
                de2 de2Var6 = c0802rj.f11563a;
                de2Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > de2Var6.f2966c - de2Var6.f2965b) {
                    pt1.m6581o("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    de2VarM3053b = de2Var6.m2235c();
                } else {
                    de2VarM3053b = fe2.m3053b();
                    byte[] bArr = de2Var6.f2964a;
                    byte[] bArr2 = de2VarM3053b.f2964a;
                    int i4 = de2Var6.f2965b;
                    AbstractC0380gb.m3308R(0, i4, i4 + i3, bArr, bArr2);
                }
                de2VarM3053b.f2966c = de2VarM3053b.f2965b + i3;
                de2Var6.f2965b += i3;
                de2 de2Var7 = de2Var6.f2970g;
                de2Var7.getClass();
                de2Var7.m2234b(de2VarM3053b);
                c0802rj.f11563a = de2VarM3053b;
            }
            de2 de2Var8 = c0802rj.f11563a;
            de2Var8.getClass();
            long j3 = de2Var8.f2966c - de2Var8.f2965b;
            c0802rj.f11563a = de2Var8.m2233a();
            de2 de2Var9 = this.f11563a;
            if (de2Var9 == null) {
                this.f11563a = de2Var8;
                de2Var8.f2970g = de2Var8;
                de2Var8.f2969f = de2Var8;
            } else {
                de2 de2Var10 = de2Var9.f2970g;
                de2Var10.getClass();
                de2Var10.m2234b(de2Var8);
                de2 de2Var11 = de2Var8.f2970g;
                if (de2Var11 == de2Var8) {
                    C0933v1.m7860g("cannot compact");
                    return;
                }
                de2Var11.getClass();
                if (de2Var11.f2968e) {
                    int i5 = de2Var8.f2966c - de2Var8.f2965b;
                    de2 de2Var12 = de2Var8.f2970g;
                    de2Var12.getClass();
                    int i6 = 8192 - de2Var12.f2966c;
                    de2 de2Var13 = de2Var8.f2970g;
                    de2Var13.getClass();
                    if (!de2Var13.f2967d) {
                        de2 de2Var14 = de2Var8.f2970g;
                        de2Var14.getClass();
                        i2 = de2Var14.f2965b;
                    }
                    if (i5 <= i6 + i2) {
                        de2 de2Var15 = de2Var8.f2970g;
                        de2Var15.getClass();
                        de2Var8.m2236d(de2Var15, i5);
                        de2Var8.m2233a();
                        fe2.m3052a(de2Var8);
                    }
                }
            }
            c0802rj.f11564b -= j3;
            this.f11564b += j3;
            j -= j3;
        }
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: n */
    public final String mo5225n(long j) throws EOFException {
        if (j < 0) {
            C0933v1.m7864k(ky2.m4902c("limit < 0: ", j));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jM7034y = m7034y((byte) 10, 0L, j2);
        if (jM7034y != -1) {
            return AbstractC0052b.m807b(jM7034y, this);
        }
        if (j2 < this.f11564b && m7033x(j2 - 1) == 13 && m7033x(j2) == 10) {
            return AbstractC0052b.m807b(j2, this);
        }
        C0802rj c0802rj = new C0802rj();
        m7032w(c0802rj, 0L, Math.min(32L, this.f11564b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f11564b, j) + " content=" + c0802rj.mo5217e(c0802rj.f11564b).mo1438s() + (char) 8230);
    }

    @Override // p000.InterfaceC1062yj
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ InterfaceC1062yj mo4957p(C0110cl c0110cl) {
        m7019H(c0110cl);
        return this;
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: q */
    public final void mo5226q(long j) throws EOFException {
        if (this.f11564b < j) {
            throw new EOFException();
        }
    }

    @Override // p000.InterfaceC1062yj
    /* JADX INFO: renamed from: r */
    public final /* bridge */ /* synthetic */ InterfaceC1062yj mo4958r(String str) {
        m7028Q(str);
        return this;
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        do0.m2308k(bArr.length, i, i2);
        de2 de2Var = this.f11563a;
        if (de2Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, de2Var.f2966c - de2Var.f2965b);
        byte[] bArr2 = de2Var.f2964a;
        int i3 = de2Var.f2965b;
        AbstractC0380gb.m3308R(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = de2Var.f2965b + iMin;
        de2Var.f2965b = i4;
        this.f11564b -= (long) iMin;
        if (i4 == de2Var.f2966c) {
            this.f11563a = de2Var.m2233a();
            fe2.m3052a(de2Var);
        }
        return iMin;
    }

    @Override // p000.InterfaceC1099zj
    public final byte readByte() throws EOFException {
        if (this.f11564b == 0) {
            throw new EOFException();
        }
        de2 de2Var = this.f11563a;
        de2Var.getClass();
        int i = de2Var.f2965b;
        int i2 = de2Var.f2966c;
        int i3 = i + 1;
        byte b = de2Var.f2964a[i];
        this.f11564b--;
        if (i3 != i2) {
            de2Var.f2965b = i3;
            return b;
        }
        this.f11563a = de2Var.m2233a();
        fe2.m3052a(de2Var);
        return b;
    }

    @Override // p000.InterfaceC1099zj
    public final int readInt() throws EOFException {
        if (this.f11564b < 4) {
            throw new EOFException();
        }
        de2 de2Var = this.f11563a;
        de2Var.getClass();
        int i = de2Var.f2965b;
        int i2 = de2Var.f2966c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = de2Var.f2964a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.f11564b -= 4;
        if (i5 != i2) {
            de2Var.f2965b = i5;
            return i6;
        }
        this.f11563a = de2Var.m2233a();
        fe2.m3052a(de2Var);
        return i6;
    }

    @Override // p000.InterfaceC1099zj
    public final short readShort() throws EOFException {
        if (this.f11564b < 2) {
            throw new EOFException();
        }
        de2 de2Var = this.f11563a;
        de2Var.getClass();
        int i = de2Var.f2965b;
        int i2 = de2Var.f2966c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = de2Var.f2964a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.f11564b -= 2;
        if (i5 == i2) {
            this.f11563a = de2Var.m2233a();
            fe2.m3052a(de2Var);
        } else {
            de2Var.f2965b = i5;
        }
        return (short) i6;
    }

    @Override // p000.InterfaceC1099zj
    public final void skip(long j) {
        while (j > 0) {
            de2 de2Var = this.f11563a;
            if (de2Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, de2Var.f2966c - de2Var.f2965b);
            long j2 = iMin;
            this.f11564b -= j2;
            j -= j2;
            int i = de2Var.f2965b + iMin;
            de2Var.f2965b = i;
            if (i == de2Var.f2966c) {
                this.f11563a = de2Var.m2233a();
                fe2.m3052a(de2Var);
            }
        }
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: t */
    public final long mo5227t() throws EOFException {
        int i;
        if (this.f11564b == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            de2 de2Var = this.f11563a;
            de2Var.getClass();
            byte[] bArr = de2Var.f2964a;
            int i3 = de2Var.f2965b;
            int i4 = de2Var.f2966c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(do0.m2293F(b)));
                        }
                        z = true;
                        break;
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    C0802rj c0802rj = new C0802rj();
                    c0802rj.m7023L(j);
                    c0802rj.m7021J(b);
                    throw new NumberFormatException("Number too large: ".concat(c0802rj.m7015D()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.f11563a = de2Var.m2233a();
                fe2.m3052a(de2Var);
            } else {
                de2Var.f2965b = i3;
            }
            if (z) {
                break;
            }
        } while (this.f11563a != null);
        this.f11564b -= (long) i2;
        return j;
    }

    public final String toString() {
        return m7016E().toString();
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: u */
    public final String mo5228u(Charset charset) {
        charset.getClass();
        return m7014C(this.f11564b, charset);
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: v */
    public final InputStream mo5229v() {
        return new C0765qj(this, 0);
    }

    /* JADX INFO: renamed from: w */
    public final void m7032w(C0802rj c0802rj, long j, long j2) {
        c0802rj.getClass();
        long j3 = j;
        do0.m2308k(this.f11564b, j3, j2);
        if (j2 == 0) {
            return;
        }
        c0802rj.f11564b += j2;
        de2 de2Var = this.f11563a;
        while (true) {
            de2Var.getClass();
            long j4 = de2Var.f2966c - de2Var.f2965b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            de2Var = de2Var.f2969f;
        }
        long j5 = j2;
        while (j5 > 0) {
            de2Var.getClass();
            de2 de2VarM2235c = de2Var.m2235c();
            int i = de2VarM2235c.f2965b + ((int) j3);
            de2VarM2235c.f2965b = i;
            de2VarM2235c.f2966c = Math.min(i + ((int) j5), de2VarM2235c.f2966c);
            de2 de2Var2 = c0802rj.f11563a;
            if (de2Var2 == null) {
                de2VarM2235c.f2970g = de2VarM2235c;
                de2VarM2235c.f2969f = de2VarM2235c;
                c0802rj.f11563a = de2VarM2235c;
            } else {
                de2 de2Var3 = de2Var2.f2970g;
                de2Var3.getClass();
                de2Var3.m2234b(de2VarM2235c);
            }
            j5 -= (long) (de2VarM2235c.f2966c - de2VarM2235c.f2965b);
            de2Var = de2Var.f2969f;
            j3 = 0;
        }
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        do0.m2308k(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            de2 de2VarM7018G = m7018G(1);
            int iMin = Math.min(i3 - i, 8192 - de2VarM7018G.f2966c);
            int i4 = i + iMin;
            AbstractC0380gb.m3308R(de2VarM7018G.f2966c, i, i4, bArr, de2VarM7018G.f2964a);
            de2VarM7018G.f2966c += iMin;
            i = i4;
        }
        this.f11564b += j;
    }

    @Override // p000.InterfaceC1062yj
    public final /* bridge */ /* synthetic */ InterfaceC1062yj writeByte(int i) {
        m7021J(i);
        return this;
    }

    @Override // p000.InterfaceC1062yj
    public final /* bridge */ /* synthetic */ InterfaceC1062yj writeInt(int i) {
        m7024M(i);
        return this;
    }

    @Override // p000.InterfaceC1062yj
    public final /* bridge */ /* synthetic */ InterfaceC1062yj writeShort(int i) {
        m7025N(i);
        return this;
    }

    /* JADX INFO: renamed from: x */
    public final byte m7033x(long j) {
        do0.m2308k(this.f11564b, j, 1L);
        de2 de2Var = this.f11563a;
        de2Var.getClass();
        long j2 = this.f11564b;
        if (j2 - j < j) {
            while (j2 > j) {
                de2Var = de2Var.f2970g;
                de2Var.getClass();
                j2 -= (long) (de2Var.f2966c - de2Var.f2965b);
            }
            return de2Var.f2964a[(int) ((((long) de2Var.f2965b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = de2Var.f2966c;
            int i2 = de2Var.f2965b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return de2Var.f2964a[(int) ((((long) i2) + j) - j3)];
            }
            de2Var = de2Var.f2969f;
            de2Var.getClass();
            j3 = j4;
        }
    }

    /* JADX INFO: renamed from: y */
    public final long m7034y(byte b, long j, long j2) {
        de2 de2Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.f11564b + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.f11564b;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (de2Var = this.f11563a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                de2Var = de2Var.f2970g;
                de2Var.getClass();
                j4 -= (long) (de2Var.f2966c - de2Var.f2965b);
            }
            while (j4 < j2) {
                byte[] bArr = de2Var.f2964a;
                int iMin = (int) Math.min(de2Var.f2966c, (((long) de2Var.f2965b) + j2) - j4);
                for (int i = (int) ((((long) de2Var.f2965b) + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - de2Var.f2965b)) + j4;
                    }
                }
                j4 += (long) (de2Var.f2966c - de2Var.f2965b);
                de2Var = de2Var.f2969f;
                de2Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (de2Var.f2966c - de2Var.f2965b)) + j3;
            if (j5 > j) {
                break;
            }
            de2Var = de2Var.f2969f;
            de2Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = de2Var.f2964a;
            int iMin2 = (int) Math.min(de2Var.f2966c, (((long) de2Var.f2965b) + j2) - j3);
            for (int i2 = (int) ((((long) de2Var.f2965b) + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - de2Var.f2965b)) + j3;
                }
            }
            j3 += (long) (de2Var.f2966c - de2Var.f2965b);
            de2Var = de2Var.f2969f;
            de2Var.getClass();
            j = j3;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: z */
    public final long m7035z(C0110cl c0110cl) {
        int i;
        int i2;
        c0110cl.getClass();
        de2 de2Var = this.f11563a;
        if (de2Var == null) {
            return -1L;
        }
        long j = this.f11564b;
        long j2 = 0;
        if (j < 0) {
            while (j > 0) {
                de2Var = de2Var.f2970g;
                de2Var.getClass();
                j -= (long) (de2Var.f2966c - de2Var.f2965b);
            }
            if (c0110cl.mo1437q() == 2) {
                byte bMo1441w = c0110cl.mo1441w(0);
                byte bMo1441w2 = c0110cl.mo1441w(1);
                while (j < this.f11564b) {
                    byte[] bArr = de2Var.f2964a;
                    i = (int) ((((long) de2Var.f2965b) + j2) - j);
                    int i3 = de2Var.f2966c;
                    while (true) {
                        if (i >= i3) {
                            j2 = ((long) (de2Var.f2966c - de2Var.f2965b)) + j;
                            de2Var = de2Var.f2969f;
                            de2Var.getClass();
                            j = j2;
                        } else {
                            byte b = bArr[i];
                            if (b == bMo1441w || b == bMo1441w2) {
                                i2 = de2Var.f2965b;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                return -1L;
            }
            byte[] bArrMo1440v = c0110cl.mo1440v();
            while (j < this.f11564b) {
                byte[] bArr2 = de2Var.f2964a;
                i = (int) ((((long) de2Var.f2965b) + j2) - j);
                int i4 = de2Var.f2966c;
                while (true) {
                    if (i < i4) {
                        byte b2 = bArr2[i];
                        int length = bArrMo1440v.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i++;
                            } else if (b2 == bArrMo1440v[i5]) {
                                i2 = de2Var.f2965b;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        j2 = ((long) (de2Var.f2966c - de2Var.f2965b)) + j;
                        de2Var = de2Var.f2969f;
                        de2Var.getClass();
                        j = j2;
                    }
                }
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j3 = ((long) (de2Var.f2966c - de2Var.f2965b)) + j;
            if (j3 > 0) {
                break;
            }
            de2Var = de2Var.f2969f;
            de2Var.getClass();
            j = j3;
        }
        if (c0110cl.mo1437q() == 2) {
            byte bMo1441w3 = c0110cl.mo1441w(0);
            byte bMo1441w4 = c0110cl.mo1441w(1);
            while (j < this.f11564b) {
                byte[] bArr3 = de2Var.f2964a;
                i = (int) ((((long) de2Var.f2965b) + j2) - j);
                int i6 = de2Var.f2966c;
                while (true) {
                    if (i >= i6) {
                        j2 = ((long) (de2Var.f2966c - de2Var.f2965b)) + j;
                        de2Var = de2Var.f2969f;
                        de2Var.getClass();
                        j = j2;
                    } else {
                        byte b3 = bArr3[i];
                        if (b3 == bMo1441w3 || b3 == bMo1441w4) {
                            i2 = de2Var.f2965b;
                        } else {
                            i++;
                        }
                    }
                }
            }
            return -1L;
        }
        byte[] bArrMo1440v2 = c0110cl.mo1440v();
        while (j < this.f11564b) {
            byte[] bArr4 = de2Var.f2964a;
            i = (int) ((((long) de2Var.f2965b) + j2) - j);
            int i7 = de2Var.f2966c;
            while (true) {
                if (i < i7) {
                    byte b4 = bArr4[i];
                    int length2 = bArrMo1440v2.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length2) {
                            i++;
                        } else if (b4 == bArrMo1440v2[i8]) {
                            i2 = de2Var.f2965b;
                        } else {
                            i8++;
                        }
                    }
                } else {
                    j2 = ((long) (de2Var.f2966c - de2Var.f2965b)) + j;
                    de2Var = de2Var.f2969f;
                    de2Var.getClass();
                    j = j2;
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p000.rh2
    public final void close() {
    }

    @Override // p000.InterfaceC1062yj, p000.rh2, java.io.Flushable
    public final void flush() {
    }

    @Override // p000.InterfaceC1099zj
    /* JADX INFO: renamed from: i */
    public final C0802rj mo5221i() {
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            de2 de2VarM7018G = m7018G(1);
            int iMin = Math.min(i, 8192 - de2VarM7018G.f2966c);
            byteBuffer.get(de2VarM7018G.f2964a, de2VarM7018G.f2966c, iMin);
            i -= iMin;
            de2VarM7018G.f2966c += iMin;
        }
        this.f11564b += (long) iRemaining;
        return iRemaining;
    }

    @Override // p000.InterfaceC1062yj
    public final InterfaceC1062yj write(byte[] bArr) {
        bArr.getClass();
        write(bArr, 0, bArr.length);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        de2 de2Var = this.f11563a;
        if (de2Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), de2Var.f2966c - de2Var.f2965b);
        byteBuffer.put(de2Var.f2964a, de2Var.f2965b, iMin);
        int i = de2Var.f2965b + iMin;
        de2Var.f2965b = i;
        this.f11564b -= (long) iMin;
        if (i == de2Var.f2966c) {
            this.f11563a = de2Var.m2233a();
            fe2.m3052a(de2Var);
        }
        return iMin;
    }
}
