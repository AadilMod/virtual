package p000;

/* JADX INFO: renamed from: vn */
/* JADX INFO: loaded from: classes.dex */
public final class C0955vn {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13455a;

    /* JADX INFO: renamed from: b */
    public int f13456b;

    /* JADX INFO: renamed from: c */
    public int[] f13457c;

    public C0955vn(int i) {
        this.f13455a = i;
        switch (i) {
            case 1:
                this.f13457c = new int[10];
                break;
            default:
                this.f13457c = xk1.f14468d;
                this.f13456b = 0;
                break;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m8008h(int i, int i2, int[] iArr) {
        int i3 = ((i + i2) / 2) & (-2);
        int i4 = iArr[i3];
        int i5 = iArr[i3 + 1];
        int i6 = i;
        int i7 = i2;
        while (i6 <= i7) {
            while (i6 < i2) {
                int i8 = iArr[i6] - i4;
                if (i8 == 0) {
                    i8 = i5 - iArr[i6 + 1];
                }
                if (i8 >= 0) {
                    break;
                } else {
                    i6 += 2;
                }
            }
            while (i7 > i) {
                int i9 = iArr[i7] - i4;
                if (i9 == 0) {
                    i9 = i5 - iArr[i7 + 1];
                }
                if (i9 <= 0) {
                    break;
                } else {
                    i7 -= 2;
                }
            }
            if (i6 <= i7) {
                if (i6 != i7) {
                    int i10 = iArr[i6];
                    iArr[i6] = iArr[i7];
                    iArr[i7] = i10;
                    int i11 = i6 + 1;
                    int i12 = iArr[i11];
                    int i13 = i7 + 1;
                    iArr[i11] = iArr[i13];
                    iArr[i13] = i12;
                }
                i6 += 2;
                i7 -= 2;
            }
        }
        if (i < i7) {
            m8008h(i, i7, iArr);
        }
        if (i6 < i2) {
            m8008h(i6, i2, iArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m8009a(int[] iArr, int i) {
        int i2 = 0;
        if (i >= 0) {
            while (i2 < iArr.length) {
                m8012d(iArr[i2], iArr[i2 + 1]);
                i2 += 2;
            }
            return;
        }
        int i3 = 0;
        while (i2 < iArr.length) {
            int i4 = iArr[i2];
            int i5 = iArr[i2 + 1];
            int i6 = i4 - 1;
            if (i3 <= i6) {
                m8012d(i3, i6);
            }
            i3 = i5 + 1;
            i2 += 2;
        }
        if (i3 <= 1114111) {
            m8012d(i3, 1114111);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m8010b(int i, int i2) {
        if (i <= 65 && i2 >= 66639) {
            m8012d(i, i2);
            return;
        }
        if (i2 < 65 || i > 66639) {
            m8012d(i, i2);
            return;
        }
        if (i < 65) {
            m8012d(i, 64);
            i = 65;
        }
        if (i2 > 66639) {
            m8012d(66640, i2);
            i2 = 66639;
        }
        while (i <= i2) {
            m8012d(i, i);
            for (int iM3811o = ho3.m3811o(i); iM3811o != i; iM3811o = ho3.m3811o(iM3811o)) {
                m8012d(iM3811o, iM3811o);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m8011c(C0992wn c0992wn, boolean z) {
        int[] iArrM8017j = c0992wn.f13978b;
        if (z) {
            C0955vn c0955vn = new C0955vn(0);
            for (int i = 0; i < iArrM8017j.length; i += 2) {
                c0955vn.m8010b(iArrM8017j[i], iArrM8017j[i + 1]);
            }
            c0955vn.m8014f();
            iArrM8017j = c0955vn.m8017j();
        }
        m8009a(iArrM8017j, c0992wn.f13977a);
    }

    /* JADX INFO: renamed from: d */
    public void m8012d(int i, int i2) {
        if (this.f13456b > 0) {
            for (int i3 = 2; i3 <= 4; i3 += 2) {
                int i4 = this.f13456b;
                if (i4 >= i3) {
                    int[] iArr = this.f13457c;
                    int i5 = i4 - i3;
                    int i6 = iArr[i5];
                    int i7 = i5 + 1;
                    int i8 = iArr[i7];
                    if (i <= i8 + 1 && i6 <= i2 + 1) {
                        if (i < i6) {
                            iArr[i5] = i;
                        }
                        if (i2 > i8) {
                            iArr[i7] = i2;
                            return;
                        }
                        return;
                    }
                }
            }
        }
        int i9 = this.f13456b;
        int i10 = i9 + 2;
        int[] iArr2 = this.f13457c;
        if (iArr2.length < i10) {
            int i11 = i9 * 2;
            if (i10 < i11) {
                i10 = i11;
            }
            int[] iArr3 = new int[i10];
            System.arraycopy(iArr2, 0, iArr3, 0, i9);
            this.f13457c = iArr3;
        }
        int[] iArr4 = this.f13457c;
        int i12 = this.f13456b;
        int i13 = i12 + 1;
        this.f13456b = i13;
        iArr4[i12] = i;
        this.f13456b = i12 + 2;
        iArr4[i13] = i2;
    }

    /* JADX INFO: renamed from: e */
    public void m8013e(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            int i = iArr2[0];
            int i2 = iArr2[1];
            int i3 = iArr2[2];
            if (i3 == 1) {
                m8012d(i, i2);
            } else {
                while (i <= i2) {
                    m8012d(i, i);
                    i += i3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m8014f() {
        int i = this.f13456b;
        if (i < 4) {
            return;
        }
        m8008h(0, i - 2, this.f13457c);
        int i2 = 2;
        for (int i3 = 2; i3 < this.f13456b; i3 += 2) {
            int[] iArr = this.f13457c;
            int i4 = iArr[i3];
            int i5 = iArr[i3 + 1];
            int i6 = i2 - 1;
            int i7 = iArr[i6];
            if (i4 > i7 + 1) {
                iArr[i2] = i4;
                iArr[i2 + 1] = i5;
                i2 += 2;
            } else if (i5 > i7) {
                iArr[i6] = i5;
            }
        }
        this.f13456b = i2;
    }

    /* JADX INFO: renamed from: g */
    public boolean m8015g(int i) {
        return (this.f13456b & (1 << i)) != 0;
    }

    /* JADX INFO: renamed from: i */
    public void m8016i(int i, int i2) {
        int[] iArr = this.f13457c;
        if (i >= iArr.length) {
            return;
        }
        this.f13456b = (1 << i) | this.f13456b;
        iArr[i] = i2;
    }

    /* JADX INFO: renamed from: j */
    public int[] m8017j() {
        int i = this.f13456b;
        int[] iArr = this.f13457c;
        if (i == iArr.length) {
            return iArr;
        }
        int[] iArr2 = new int[i];
        System.arraycopy(iArr, 0, iArr2, 0, i);
        return iArr2;
    }

    public String toString() {
        switch (this.f13455a) {
            case 0:
                int[] iArr = this.f13457c;
                int i = this.f13456b;
                StringBuilder sb = new StringBuilder("[");
                for (int i2 = 0; i2 < i; i2 += 2) {
                    if (i2 > 0) {
                        sb.append(' ');
                    }
                    int i3 = iArr[i2];
                    int i4 = iArr[i2 + 1];
                    if (i3 == i4) {
                        sb.append("0x");
                        sb.append(Integer.toHexString(i3));
                    } else {
                        sb.append("0x");
                        sb.append(Integer.toHexString(i3));
                        sb.append("-0x");
                        sb.append(Integer.toHexString(i4));
                    }
                }
                sb.append(']');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C0955vn(int[] iArr) {
        this.f13455a = 0;
        this.f13457c = iArr;
        this.f13456b = iArr.length;
    }
}
