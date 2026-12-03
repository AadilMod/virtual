package p000;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: gs */
/* JADX INFO: loaded from: classes.dex */
public final class C0397gs {

    /* JADX INFO: renamed from: f */
    public static final Logger f4668f = Logger.getLogger(C0397gs.class.getName());

    /* JADX INFO: renamed from: g */
    public static final boolean f4669g = zu2.f15745e;

    /* JADX INFO: renamed from: a */
    public my0 f4670a;

    /* JADX INFO: renamed from: b */
    public final byte[] f4671b;

    /* JADX INFO: renamed from: c */
    public final int f4672c;

    /* JADX INFO: renamed from: d */
    public int f4673d;

    /* JADX INFO: renamed from: e */
    public final em1 f4674e;

    public C0397gs(em1 em1Var, int i) {
        if (i < 0) {
            pt1.m6581o("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i, 20);
        this.f4671b = new byte[iMax];
        this.f4672c = iMax;
        this.f4674e = em1Var;
    }

    /* JADX INFO: renamed from: f */
    public static int m3472f(int i, C0022al c0022al) {
        int iM3474h = m3474h(i);
        int size = c0022al.size();
        return m3475i(size) + size + iM3474h;
    }

    /* JADX INFO: renamed from: g */
    public static int m3473g(String str) {
        int length;
        try {
            length = gw2.m3530a(str);
        } catch (ew2 unused) {
            length = str.getBytes(a71.f92a).length;
        }
        return m3475i(length) + length;
    }

    /* JADX INFO: renamed from: h */
    public static int m3474h(int i) {
        return m3475i(i << 3);
    }

    /* JADX INFO: renamed from: i */
    public static int m3475i(int i) {
        return li2.m5062c(i, 9, 352) >>> 6;
    }

    /* JADX INFO: renamed from: j */
    public static int m3476j(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A */
    public final void m3477A(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iM3475i = m3475i(length);
            int i = iM3475i + length;
            int i2 = this.f4672c;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int iMo1224i = gw2.f4714a.mo1224i(str, bArr, 0, length);
                m3480D(iMo1224i);
                m3491n(bArr, 0, iMo1224i);
                return;
            }
            if (i > i2 - this.f4673d) {
                m3488k();
            }
            int iM3475i2 = m3475i(str.length());
            int i3 = this.f4673d;
            byte[] bArr2 = this.f4671b;
            try {
                if (iM3475i2 == iM3475i) {
                    int i4 = i3 + iM3475i2;
                    this.f4673d = i4;
                    int iMo1224i2 = gw2.f4714a.mo1224i(str, bArr2, i4, i2 - i4);
                    this.f4673d = i3;
                    m3486d((iMo1224i2 - i3) - iM3475i2);
                    this.f4673d = iMo1224i2;
                } else {
                    int iM3530a = gw2.m3530a(str);
                    m3486d(iM3530a);
                    this.f4673d = gw2.f4714a.mo1224i(str, bArr2, this.f4673d, iM3530a);
                }
            } catch (ew2 e) {
                this.f4673d = i3;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new C0323es(e2);
            }
        } catch (ew2 e3) {
            f4668f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(a71.f92a);
            try {
                m3480D(bytes.length);
                m3501x(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e4) {
                throw new C0323es(e4);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m3478B(int i, int i2) {
        m3480D((i << 3) | i2);
    }

    /* JADX INFO: renamed from: C */
    public final void m3479C(int i, int i2) {
        m3489l(20);
        m3485c(i, 0);
        m3486d(i2);
    }

    /* JADX INFO: renamed from: D */
    public final void m3480D(int i) {
        m3489l(5);
        m3486d(i);
    }

    /* JADX INFO: renamed from: E */
    public final void m3481E(int i, long j) {
        m3489l(20);
        m3485c(i, 0);
        m3487e(j);
    }

    /* JADX INFO: renamed from: F */
    public final void m3482F(long j) {
        m3489l(10);
        m3487e(j);
    }

    /* JADX INFO: renamed from: a */
    public final void m3483a(int i) {
        int i2 = this.f4673d;
        int i3 = i2 + 1;
        this.f4673d = i3;
        byte[] bArr = this.f4671b;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.f4673d = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.f4673d = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.f4673d = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    /* JADX INFO: renamed from: b */
    public final void m3484b(long j) {
        int i = this.f4673d;
        int i2 = i + 1;
        this.f4673d = i2;
        byte[] bArr = this.f4671b;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.f4673d = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.f4673d = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.f4673d = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i + 5;
        this.f4673d = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.f4673d = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.f4673d = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.f4673d = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    /* JADX INFO: renamed from: c */
    public final void m3485c(int i, int i2) {
        m3486d((i << 3) | i2);
    }

    /* JADX INFO: renamed from: d */
    public final void m3486d(int i) {
        boolean z = f4669g;
        byte[] bArr = this.f4671b;
        if (z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.f4673d;
                if (i2 == 0) {
                    this.f4673d = i3 + 1;
                    zu2.m9269j(bArr, i3, (byte) i);
                    return;
                } else {
                    this.f4673d = i3 + 1;
                    zu2.m9269j(bArr, i3, (byte) ((i | 128) & 255));
                    i >>>= 7;
                }
            }
        } else {
            while (true) {
                int i4 = i & (-128);
                int i5 = this.f4673d;
                if (i4 == 0) {
                    this.f4673d = i5 + 1;
                    bArr[i5] = (byte) i;
                    return;
                } else {
                    this.f4673d = i5 + 1;
                    bArr[i5] = (byte) ((i | 128) & 255);
                    i >>>= 7;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3487e(long j) {
        boolean z = f4669g;
        byte[] bArr = this.f4671b;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i = this.f4673d;
                if (j2 == 0) {
                    this.f4673d = i + 1;
                    zu2.m9269j(bArr, i, (byte) j);
                    return;
                } else {
                    this.f4673d = i + 1;
                    zu2.m9269j(bArr, i, (byte) ((((int) j) | 128) & 255));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i2 = this.f4673d;
                if (j3 == 0) {
                    this.f4673d = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    this.f4673d = i2 + 1;
                    bArr[i2] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3488k() {
        this.f4674e.write(this.f4671b, 0, this.f4673d);
        this.f4673d = 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m3489l(int i) {
        if (this.f4672c - this.f4673d < i) {
            m3488k();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m3490m(byte b) {
        if (this.f4673d == this.f4672c) {
            m3488k();
        }
        int i = this.f4673d;
        this.f4673d = i + 1;
        this.f4671b[i] = b;
    }

    /* JADX INFO: renamed from: n */
    public final void m3491n(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f4673d;
        int i4 = this.f4672c;
        int i5 = i4 - i3;
        byte[] bArr2 = this.f4671b;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f4673d += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f4673d = i4;
        m3488k();
        if (i7 > i4) {
            this.f4674e.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f4673d = i7;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m3492o(int i, boolean z) {
        m3489l(11);
        m3485c(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.f4673d;
        this.f4673d = i2 + 1;
        this.f4671b[i2] = b;
    }

    /* JADX INFO: renamed from: p */
    public final void m3493p(int i, C0022al c0022al) throws IOException {
        m3478B(i, 2);
        m3494q(c0022al);
    }

    /* JADX INFO: renamed from: q */
    public final void m3494q(C0022al c0022al) throws IOException {
        m3480D(c0022al.size());
        m3501x(c0022al.f319b, c0022al.mo247t(), c0022al.size());
    }

    /* JADX INFO: renamed from: r */
    public final void m3495r(int i, int i2) {
        m3489l(14);
        m3485c(i, 5);
        m3483a(i2);
    }

    /* JADX INFO: renamed from: s */
    public final void m3496s(int i) {
        m3489l(4);
        m3483a(i);
    }

    /* JADX INFO: renamed from: t */
    public final void m3497t(int i, long j) {
        m3489l(18);
        m3485c(i, 1);
        m3484b(j);
    }

    /* JADX INFO: renamed from: u */
    public final void m3498u(long j) {
        m3489l(8);
        m3484b(j);
    }

    /* JADX INFO: renamed from: v */
    public final void m3499v(int i, int i2) {
        m3489l(20);
        m3485c(i, 0);
        if (i2 >= 0) {
            m3486d(i2);
        } else {
            m3487e(i2);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m3500w(int i) {
        if (i >= 0) {
            m3480D(i);
        } else {
            m3482F(i);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m3501x(byte[] bArr, int i, int i2) throws IOException {
        m3491n(bArr, i, i2);
    }

    /* JADX INFO: renamed from: y */
    public final void m3502y(int i, AbstractC0820s0 abstractC0820s0, od2 od2Var) {
        m3478B(i, 2);
        m3480D(abstractC0820s0.mo5193a(od2Var));
        od2Var.mo4827i(abstractC0820s0, this.f4670a);
    }

    /* JADX INFO: renamed from: z */
    public final void m3503z(int i, String str) throws IOException {
        m3478B(i, 2);
        m3477A(str);
    }
}
