package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class lu2 {

    /* JADX INFO: renamed from: f */
    public static final lu2 f7461f = new lu2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f7462a;

    /* JADX INFO: renamed from: b */
    public int[] f7463b;

    /* JADX INFO: renamed from: c */
    public Object[] f7464c;

    /* JADX INFO: renamed from: d */
    public int f7465d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f7466e;

    public lu2(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f7462a = i;
        this.f7463b = iArr;
        this.f7464c = objArr;
        this.f7466e = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m5184a(int i) {
        int[] iArr = this.f7463b;
        if (i > iArr.length) {
            int i2 = this.f7462a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f7463b = Arrays.copyOf(iArr, i);
            this.f7464c = Arrays.copyOf(this.f7464c, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m5185b() {
        int iM3474h;
        int iM3476j;
        int iM3474h2;
        int i = this.f7465d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f7462a; i3++) {
            int i4 = this.f7463b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.f7464c[i3]).getClass();
                    iM3474h2 = C0397gs.m3474h(i5) + 8;
                } else if (i6 == 2) {
                    iM3474h2 = C0397gs.m3472f(i5, (C0022al) this.f7464c[i3]);
                } else if (i6 == 3) {
                    iM3474h = C0397gs.m3474h(i5) * 2;
                    iM3476j = ((lu2) this.f7464c[i3]).m5185b();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(g81.m3283b());
                    }
                    ((Integer) this.f7464c[i3]).getClass();
                    iM3474h2 = C0397gs.m3474h(i5) + 4;
                }
                i2 = iM3474h2 + i2;
            } else {
                long jLongValue = ((Long) this.f7464c[i3]).longValue();
                iM3474h = C0397gs.m3474h(i5);
                iM3476j = C0397gs.m3476j(jLongValue);
            }
            i2 = iM3476j + iM3474h + i2;
        }
        this.f7465d = i2;
        return i2;
    }

    /* JADX INFO: renamed from: c */
    public final void m5186c(int i, Object obj) {
        if (!this.f7466e) {
            pt1.m6570b();
            return;
        }
        m5184a(this.f7462a + 1);
        int[] iArr = this.f7463b;
        int i2 = this.f7462a;
        iArr[i2] = i;
        this.f7464c[i2] = obj;
        this.f7462a = i2 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m5187d(my0 my0Var) {
        if (this.f7462a == 0) {
            return;
        }
        my0Var.getClass();
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        for (int i = 0; i < this.f7462a; i++) {
            int i2 = this.f7463b[i];
            Object obj = this.f7464c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                c0397gs.m3481E(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                c0397gs.m3497t(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                c0397gs.m3493p(i3, (C0022al) obj);
            } else if (i4 == 3) {
                c0397gs.m3478B(i3, 3);
                ((lu2) obj).m5187d(my0Var);
                c0397gs.m3478B(i3, 4);
            } else {
                if (i4 != 5) {
                    qm0.m6797h(g81.m3283b());
                    return;
                }
                c0397gs.m3495r(i3, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof lu2)) {
            return false;
        }
        lu2 lu2Var = (lu2) obj;
        int i = this.f7462a;
        if (i == lu2Var.f7462a) {
            int[] iArr = this.f7463b;
            int[] iArr2 = lu2Var.f7463b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.f7464c;
            Object[] objArr2 = lu2Var.f7464c;
            int i3 = this.f7462a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f7462a;
        int i2 = (527 + i) * 31;
        int[] iArr = this.f7463b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f7464c;
        int i6 = this.f7462a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
