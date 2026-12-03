package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ke3 {

    /* JADX INFO: renamed from: f */
    public static final ke3 f6753f = new ke3(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f6754a;

    /* JADX INFO: renamed from: b */
    public int[] f6755b;

    /* JADX INFO: renamed from: c */
    public Object[] f6756c;

    /* JADX INFO: renamed from: d */
    public int f6757d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f6758e;

    public ke3(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f6754a = i;
        this.f6755b = iArr;
        this.f6756c = objArr;
        this.f6758e = z;
    }

    /* JADX INFO: renamed from: b */
    public static ke3 m4738b() {
        return new ke3(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final int m4739a() {
        int iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2;
        int iNumberOfLeadingZeros3;
        int i = this.f6757d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f6754a; i3++) {
            int i4 = this.f6755b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.f6756c[i3]).getClass();
                    iNumberOfLeadingZeros3 = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    hd3 hd3Var = (hd3) this.f6756c[i3];
                    int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i7) * 9;
                    int iMo2674q = hd3Var.mo2674q();
                    iNumberOfLeadingZeros3 = ((352 - iNumberOfLeadingZeros4) >>> 6) + (li2.m5062c(iMo2674q, 9, 352) >>> 6) + iMo2674q;
                } else if (i6 == 3) {
                    int iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i5 << 3) * 9;
                    iNumberOfLeadingZeros2 = ((ke3) this.f6756c[i3]).m4739a();
                    int i8 = (352 - iNumberOfLeadingZeros5) >>> 6;
                    iNumberOfLeadingZeros = i8 + i8;
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new ud3());
                    }
                    ((Integer) this.f6756c[i3]).getClass();
                    iNumberOfLeadingZeros3 = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 4;
                }
                i2 = iNumberOfLeadingZeros3 + i2;
            } else {
                long jLongValue = ((Long) this.f6756c[i3]).longValue();
                iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6;
                iNumberOfLeadingZeros2 = (640 - (Long.numberOfLeadingZeros(jLongValue) * 9)) >>> 6;
            }
            iNumberOfLeadingZeros3 = iNumberOfLeadingZeros + iNumberOfLeadingZeros2;
            i2 = iNumberOfLeadingZeros3 + i2;
        }
        this.f6757d = i2;
        return i2;
    }

    /* JADX INFO: renamed from: c */
    public final void m4740c(int i, Object obj) {
        if (!this.f6758e) {
            pt1.m6570b();
            return;
        }
        m4742e(this.f6754a + 1);
        int[] iArr = this.f6755b;
        int i2 = this.f6754a;
        iArr[i2] = i;
        this.f6756c[i2] = obj;
        this.f6754a = i2 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m4741d(wz1 wz1Var) {
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        if (this.f6754a != 0) {
            for (int i = 0; i < this.f6754a; i++) {
                int i2 = this.f6755b[i];
                Object obj = this.f6756c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    oe3Var.mo4734h0(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    oe3Var.mo4726Z(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    oe3Var.mo4723W(i3, (hd3) obj);
                } else if (i4 == 3) {
                    oe3Var.mo4731e0(i3, 3);
                    ((ke3) obj).m4741d(wz1Var);
                    oe3Var.mo4731e0(i3, 4);
                } else {
                    if (i4 != 5) {
                        qm0.m6797h(new ud3());
                        return;
                    }
                    oe3Var.mo4724X(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4742e(int i) {
        int[] iArr = this.f6755b;
        if (i > iArr.length) {
            int i2 = this.f6754a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f6755b = Arrays.copyOf(iArr, i);
            this.f6756c = Arrays.copyOf(this.f6756c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ke3)) {
            ke3 ke3Var = (ke3) obj;
            int i = this.f6754a;
            if (i == ke3Var.f6754a) {
                int[] iArr = this.f6755b;
                int[] iArr2 = ke3Var.f6755b;
                for (int i2 = 0; i2 < i; i2++) {
                    if (iArr[i2] == iArr2[i2]) {
                    }
                }
                Object[] objArr = this.f6756c;
                Object[] objArr2 = ke3Var.f6756c;
                int i3 = this.f6754a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (objArr[i4].equals(objArr2[i4])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f6754a;
        int i2 = i + 527;
        int[] iArr = this.f6755b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.f6756c;
        int i6 = this.f6754a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
