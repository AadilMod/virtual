package p000;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public final class ge2 extends C0110cl {

    /* JADX INFO: renamed from: e */
    public final transient byte[][] f4457e;

    /* JADX INFO: renamed from: f */
    public final transient int[] f4458f;

    public ge2(byte[][] bArr, int[] iArr) {
        super(C0110cl.f1730d.f1731a);
        this.f4457e = bArr;
        this.f4458f = iArr;
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: A */
    public final boolean mo1427A(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i < 0 || i > mo1437q() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iM2952v = f40.m2952v(this, i);
        while (i < i4) {
            int[] iArr = this.f4458f;
            int i5 = iM2952v == 0 ? 0 : iArr[iM2952v - 1];
            int i6 = iArr[iM2952v] - i5;
            byte[][] bArr2 = this.f4457e;
            int i7 = iArr[bArr2.length + iM2952v];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!do0.m2300c((i - i5) + i7, i2, iMin, bArr2[iM2952v], bArr)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iM2952v++;
        }
        return true;
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: B */
    public final String mo1428B(Charset charset) {
        charset.getClass();
        return m3334I().mo1428B(charset);
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: C */
    public final C0110cl mo1429C(int i, int i2) {
        if (i < 0) {
            C0933v1.m7864k(li2.m5066g("beginIndex=", i, " < 0"));
            return null;
        }
        if (i2 > mo1437q()) {
            StringBuilder sbM5072m = li2.m5072m("endIndex=", i2, " > length(");
            sbM5072m.append(mo1437q());
            sbM5072m.append(')');
            throw new IllegalArgumentException(sbM5072m.toString().toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            C0933v1.m7864k(li2.m5065f("endIndex=", i2, i, " < beginIndex="));
            return null;
        }
        if (i == 0 && i2 == mo1437q()) {
            return this;
        }
        if (i == i2) {
            return C0110cl.f1730d;
        }
        int iM2952v = f40.m2952v(this, i);
        int iM2952v2 = f40.m2952v(this, i2 - 1);
        byte[][] bArr = this.f4457e;
        byte[][] bArr2 = (byte[][]) AbstractC0380gb.m3313W(iM2952v, iM2952v2 + 1, bArr);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f4458f;
        if (iM2952v <= iM2952v2) {
            int i4 = iM2952v;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(iArr2[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr2.length] = iArr2[bArr.length + i4];
                if (i4 == iM2952v2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iM2952v != 0 ? iArr2[iM2952v - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i7) + iArr[length];
        return new ge2(bArr2, iArr);
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: E */
    public final C0110cl mo1430E() {
        return m3334I().mo1430E();
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: F */
    public final byte[] mo1431F() {
        byte[] bArr = new byte[mo1437q()];
        byte[][] bArr2 = this.f4457e;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.f4458f;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            AbstractC0380gb.m3308R(i3, i4, i4 + i6, bArr2[i], bArr);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: H */
    public final void mo1433H(C0802rj c0802rj, int i) {
        int iM2952v = f40.m2952v(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.f4458f;
            int i3 = iM2952v == 0 ? 0 : iArr[iM2952v - 1];
            int i4 = iArr[iM2952v] - i3;
            byte[][] bArr = this.f4457e;
            int i5 = iArr[bArr.length + iM2952v];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            de2 de2Var = new de2(bArr[iM2952v], i6, i6 + iMin, true, false);
            de2 de2Var2 = c0802rj.f11563a;
            if (de2Var2 == null) {
                de2Var.f2970g = de2Var;
                de2Var.f2969f = de2Var;
                c0802rj.f11563a = de2Var;
            } else {
                de2 de2Var3 = de2Var2.f2970g;
                de2Var3.getClass();
                de2Var3.m2234b(de2Var);
            }
            i2 += iMin;
            iM2952v++;
        }
        c0802rj.f11564b += (long) i;
    }

    /* JADX INFO: renamed from: I */
    public final C0110cl m3334I() {
        return new C0110cl(mo1431F());
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: a */
    public final String mo1434a() {
        return m3334I().mo1434a();
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: d */
    public final C0110cl mo1436d(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f4457e;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f4458f;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new C0110cl(bArrDigest);
    }

    @Override // p000.C0110cl
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0110cl) {
            C0110cl c0110cl = (C0110cl) obj;
            if (c0110cl.mo1437q() == mo1437q() && mo1443z(0, c0110cl, mo1437q())) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.C0110cl
    public final int hashCode() {
        int i = this.f1732b;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.f4457e;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.f4458f;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.f1732b = i3;
        return i3;
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: q */
    public final int mo1437q() {
        return this.f4458f[this.f4457e.length - 1];
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: s */
    public final String mo1438s() {
        return m3334I().mo1438s();
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: t */
    public final int mo1439t(byte[] bArr, int i) {
        bArr.getClass();
        return m3334I().mo1439t(bArr, i);
    }

    @Override // p000.C0110cl
    public final String toString() {
        return m3334I().toString();
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: v */
    public final byte[] mo1440v() {
        return mo1431F();
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: w */
    public final byte mo1441w(int i) {
        byte[][] bArr = this.f4457e;
        int length = bArr.length - 1;
        int[] iArr = this.f4458f;
        do0.m2308k(iArr[length], i, 1L);
        int iM2952v = f40.m2952v(this, i);
        return bArr[iM2952v][(i - (iM2952v == 0 ? 0 : iArr[iM2952v - 1])) + iArr[bArr.length + iM2952v]];
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: x */
    public final int mo1442x(byte[] bArr, int i) {
        bArr.getClass();
        return m3334I().mo1442x(bArr, i);
    }

    @Override // p000.C0110cl
    /* JADX INFO: renamed from: z */
    public final boolean mo1443z(int i, C0110cl c0110cl, int i2) {
        c0110cl.getClass();
        if (i >= 0 && i <= mo1437q() - i2) {
            int i3 = i2 + i;
            int iM2952v = f40.m2952v(this, i);
            int i4 = 0;
            while (i < i3) {
                int[] iArr = this.f4458f;
                int i5 = iM2952v == 0 ? 0 : iArr[iM2952v - 1];
                int i6 = iArr[iM2952v] - i5;
                byte[][] bArr = this.f4457e;
                int i7 = iArr[bArr.length + iM2952v];
                int iMin = Math.min(i3, i6 + i5) - i;
                if (c0110cl.mo1427A(i4, bArr[iM2952v], (i - i5) + i7, iMin)) {
                    i4 += iMin;
                    i += iMin;
                    iM2952v++;
                }
            }
            return true;
        }
        return false;
    }
}
