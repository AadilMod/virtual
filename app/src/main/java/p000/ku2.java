package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ku2 {

    /* JADX INFO: renamed from: f */
    public static final ku2 f6956f = new ku2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f6957a;

    /* JADX INFO: renamed from: b */
    public int[] f6958b;

    /* JADX INFO: renamed from: c */
    public Object[] f6959c;

    /* JADX INFO: renamed from: d */
    public int f6960d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f6961e;

    public ku2(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f6957a = i;
        this.f6958b = iArr;
        this.f6959c = objArr;
        this.f6961e = z;
    }

    /* JADX INFO: renamed from: c */
    public static ku2 m4872c() {
        return new ku2(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final void m4873a(int i) {
        int[] iArr = this.f6958b;
        if (i > iArr.length) {
            int i2 = this.f6957a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f6958b = Arrays.copyOf(iArr, i);
            this.f6959c = Arrays.copyOf(this.f6959c, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m4874b() {
        int iM5861f;
        int iM5863h;
        int iM5861f2;
        int i = this.f6960d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f6957a; i3++) {
            int i4 = this.f6958b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.f6959c[i3]).getClass();
                    iM5861f2 = oe3.m5861f(i5) + 8;
                } else if (i6 == 2) {
                    iM5861f2 = oe3.m5858c(i5, (AbstractC0074bl) this.f6959c[i3]);
                } else if (i6 == 3) {
                    iM5861f = oe3.m5861f(i5) * 2;
                    iM5863h = ((ku2) this.f6959c[i3]).m4874b();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(f81.m2994c());
                    }
                    ((Integer) this.f6959c[i3]).getClass();
                    iM5861f2 = oe3.m5861f(i5) + 4;
                }
                i2 = iM5861f2 + i2;
            } else {
                long jLongValue = ((Long) this.f6959c[i3]).longValue();
                iM5861f = oe3.m5861f(i5);
                iM5863h = oe3.m5863h(jLongValue);
            }
            i2 = iM5863h + iM5861f + i2;
        }
        this.f6960d = i2;
        return i2;
    }

    /* JADX INFO: renamed from: d */
    public final void m4875d(int i, Object obj) {
        if (!this.f6961e) {
            pt1.m6570b();
            return;
        }
        m4873a(this.f6957a + 1);
        int[] iArr = this.f6958b;
        int i2 = this.f6957a;
        iArr[i2] = i;
        this.f6959c[i2] = obj;
        this.f6957a = i2 + 1;
    }

    /* JADX INFO: renamed from: e */
    public final void m4876e(C0777qv c0777qv) {
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        if (this.f6957a == 0) {
            return;
        }
        for (int i = 0; i < this.f6957a; i++) {
            int i2 = this.f6958b[i];
            Object obj = this.f6959c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                oe3Var.mo2374L(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                oe3Var.mo2363A(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                oe3Var.mo2381w(i3, (AbstractC0074bl) obj);
            } else if (i4 == 3) {
                oe3Var.mo2371I(i3, 3);
                ((ku2) obj).m4876e(c0777qv);
                oe3Var.mo2371I(i3, 4);
            } else {
                if (i4 != 5) {
                    qm0.m6797h(f81.m2994c());
                    return;
                }
                oe3Var.mo2383y(i3, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ku2)) {
            return false;
        }
        ku2 ku2Var = (ku2) obj;
        int i = this.f6957a;
        if (i == ku2Var.f6957a) {
            int[] iArr = this.f6958b;
            int[] iArr2 = ku2Var.f6958b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.f6959c;
            Object[] objArr2 = ku2Var.f6959c;
            int i3 = this.f6957a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f6957a;
        int i2 = (527 + i) * 31;
        int[] iArr = this.f6958b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f6959c;
        int i6 = this.f6957a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
