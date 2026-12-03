package p000;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class cw1 {

    /* JADX INFO: renamed from: g */
    public static final int[][] f2736g = {new int[]{0, 1114111, 1}};

    /* JADX INFO: renamed from: a */
    public final HashMap f2737a;

    /* JADX INFO: renamed from: b */
    public int f2738b;

    /* JADX INFO: renamed from: c */
    public int f2739c;

    /* JADX INFO: renamed from: d */
    public final Object f2740d;

    /* JADX INFO: renamed from: e */
    public final Object f2741e;

    /* JADX INFO: renamed from: f */
    public Object f2742f;

    public cw1(int i) {
        this.f2740d = new te0(12);
        this.f2741e = new mg1(0);
        this.f2737a = new HashMap();
        this.f2742f = new HashMap();
        this.f2738b = i;
    }

    /* JADX INFO: renamed from: C */
    public static e62[] m2025C(e62[] e62VarArr, int i, int i2) {
        e62[] e62VarArr2 = new e62[i2 - i];
        for (int i3 = i; i3 < i2; i3++) {
            e62VarArr2[i3 - i] = e62VarArr[i3];
        }
        return e62VarArr2;
    }

    /* JADX INFO: renamed from: b */
    public static void m2026b(e62 e62Var) {
        if (e62Var.f3347a == 4) {
            int[] iArr = e62Var.f3350d;
            int length = iArr.length;
            if (length >= 4) {
                C0955vn.m8008h(0, length - 2, iArr);
                int i = 2;
                for (int i2 = 2; i2 < length; i2 += 2) {
                    int i3 = iArr[i2];
                    int i4 = iArr[i2 + 1];
                    int i5 = i - 1;
                    int i6 = iArr[i5];
                    if (i3 > i6 + 1) {
                        iArr[i] = i3;
                        iArr[i + 1] = i4;
                        i += 2;
                    } else if (i4 > i6) {
                        iArr[i5] = i4;
                    }
                }
                length = i;
            }
            if (length != iArr.length) {
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                iArr = iArr2;
            }
            e62Var.f3350d = iArr;
            if (iArr.length == 2 && iArr[0] == 0 && iArr[1] == 1114111) {
                e62Var.f3350d = null;
                e62Var.f3347a = 6;
            } else if (iArr.length == 4 && iArr[0] == 0 && iArr[1] == 9 && iArr[2] == 11 && iArr[3] == 1114111) {
                e62Var.f3350d = null;
                e62Var.f3347a = 5;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m2027k(e62 e62Var) {
        int i = e62Var.f3347a;
        return (i == 3 && e62Var.f3350d.length == 1) || i == 4 || i == 5 || i == 6;
    }

    /* JADX INFO: renamed from: n */
    public static void m2028n(e62 e62Var, e62 e62Var2) {
        int iM5079t = li2.m5079t(e62Var.f3347a);
        int i = 0;
        if (iM5079t == 2) {
            int i2 = e62Var2.f3350d[0];
            int i3 = e62Var.f3350d[0];
            if (i2 == i3 && e62Var2.f3348b == e62Var.f3348b) {
                return;
            }
            e62Var.f3347a = 4;
            C0955vn c0955vn = new C0955vn(0);
            if ((e62Var.f3348b & 1) != 0) {
                c0955vn.m8010b(i3, i3);
            } else {
                c0955vn.m8012d(i3, i3);
            }
            int i4 = e62Var2.f3350d[0];
            if ((e62Var2.f3348b & 1) != 0) {
                c0955vn.m8010b(i4, i4);
            } else {
                c0955vn.m8012d(i4, i4);
            }
            e62Var.f3350d = c0955vn.m8017j();
            return;
        }
        if (iM5079t == 3) {
            int i5 = e62Var2.f3347a;
            int[] iArr = e62Var.f3350d;
            if (i5 == 3) {
                C0955vn c0955vn2 = new C0955vn(iArr);
                int i6 = e62Var2.f3350d[0];
                if ((e62Var2.f3348b & 1) != 0) {
                    c0955vn2.m8010b(i6, i6);
                } else {
                    c0955vn2.m8012d(i6, i6);
                }
                e62Var.f3350d = c0955vn2.m8017j();
                return;
            }
            C0955vn c0955vn3 = new C0955vn(iArr);
            int[] iArr2 = e62Var2.f3350d;
            while (i < iArr2.length) {
                c0955vn3.m8012d(iArr2[i], iArr2[i + 1]);
                i += 2;
            }
            e62Var.f3350d = c0955vn3.m8017j();
            return;
        }
        if (iM5079t != 4) {
            return;
        }
        int iM5079t2 = li2.m5079t(e62Var2.f3347a);
        if (iM5079t2 == 2) {
            int[] iArr3 = e62Var2.f3350d;
            if (iArr3.length != 1 || iArr3[0] != 10) {
                return;
            }
        } else if (iM5079t2 == 3) {
            while (true) {
                int[] iArr4 = e62Var2.f3350d;
                if (i >= iArr4.length) {
                    return;
                }
                if (iArr4[i] > 10 || 10 > iArr4[i + 1]) {
                    i += 2;
                }
            }
        } else if (iM5079t2 == 4 || iM5079t2 != 5) {
            return;
        }
        e62Var.f3347a = 6;
    }

    /* JADX INFO: renamed from: q */
    public static int m2029q(int i, ug1 ug1Var) {
        if (ug1Var.m7699k()) {
            return ug1Var.m7697i('\\') ? m2030r(ug1Var) : ug1Var.m7702o();
        }
        throw new C0961vt("missing closing ]", ug1Var.m7695g(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004a, code lost:
    
        if (r6.m7701n() <= 55) goto L29;
     */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m2030r(ug1 ug1Var) {
        int i = ug1Var.f12785b;
        ug1Var.m7705r(1);
        if (!ug1Var.m7699k()) {
            throw new C0961vt("error parsing regexp: trailing backslash at end of expression", 6);
        }
        int iM7702o = ug1Var.m7702o();
        if (iM7702o == 97) {
            return 7;
        }
        if (iM7702o == 102) {
            return 12;
        }
        if (iM7702o == 110) {
            return 10;
        }
        if (iM7702o == 114) {
            return 13;
        }
        if (iM7702o == 116) {
            return 9;
        }
        if (iM7702o == 118) {
            return 11;
        }
        if (iM7702o != 120) {
            switch (iM7702o) {
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                    if (ug1Var.m7699k()) {
                        if (ug1Var.m7701n() >= 48) {
                        }
                        break;
                    }
                case 48:
                    int iM7701n = iM7702o - 48;
                    for (int i2 = 1; i2 < 3 && ug1Var.m7699k() && ug1Var.m7701n() >= 48 && ug1Var.m7701n() <= 55; i2++) {
                        iM7701n = (ug1Var.m7701n() + (iM7701n * 8)) - 48;
                        ug1Var.m7705r(1);
                    }
                    return iM7701n;
                default:
                    if (!xk1.m8597o(iM7702o)) {
                        return iM7702o;
                    }
                    break;
            }
        } else if (ug1Var.m7699k()) {
            int iM7702o2 = ug1Var.m7702o();
            if (iM7702o2 == 123) {
                int i3 = 0;
                int i4 = 0;
                while (ug1Var.m7699k()) {
                    int iM7702o3 = ug1Var.m7702o();
                    if (iM7702o3 == 125) {
                        if (i4 == 0) {
                            break;
                        }
                        return i3;
                    }
                    int iM8570E = xk1.m8570E(iM7702o3);
                    if (iM8570E < 0 || (i3 = (i3 * 16) + iM8570E) > 1114111) {
                        break;
                    }
                    i4++;
                }
            } else {
                int iM8570E2 = xk1.m8570E(iM7702o2);
                if (ug1Var.m7699k()) {
                    int iM8570E3 = xk1.m8570E(ug1Var.m7702o());
                    if (iM8570E2 >= 0 && iM8570E3 >= 0) {
                        return (iM8570E2 * 16) + iM8570E3;
                    }
                }
            }
        }
        throw new C0961vt("invalid escape sequence", ug1Var.m7695g(i));
    }

    /* JADX INFO: renamed from: s */
    public static int m2031s(ug1 ug1Var) {
        int iM7701n;
        int i = ug1Var.f12785b;
        while (ug1Var.m7699k() && (iM7701n = ug1Var.m7701n()) >= 48 && iM7701n <= 57) {
            ug1Var.m7705r(1);
        }
        String strM7695g = ug1Var.m7695g(i);
        if (strM7695g.isEmpty()) {
            return -1;
        }
        if (strM7695g.length() > 1 && strM7695g.charAt(0) == '0') {
            return -1;
        }
        if (strM7695g.length() > 8) {
            return -2;
        }
        return Integer.valueOf(strM7695g, 10).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public void m2032A(int i, int i2, int i3, int i4, ug1 ug1Var, int i5) {
        aw1 aw1Var = (aw1) this.f2741e;
        int i6 = this.f2738b;
        if ((i6 & 64) != 0) {
            if (ug1Var.m7699k() && ug1Var.m7697i('?')) {
                ug1Var.m7705r(1);
                i6 ^= 32;
            }
            if (i5 != -1) {
                throw new C0961vt("invalid nested repetition operator", ug1Var.m7695g(i5));
            }
        }
        int size = aw1Var.size();
        if (size == 0) {
            throw new C0961vt("missing argument to repetition operator", ug1Var.m7695g(i4));
        }
        int i7 = size - 1;
        e62 e62Var = (e62) aw1Var.get(i7);
        if (li2.m5079t(e62Var.f3347a) >= 19) {
            throw new C0961vt("missing argument to repetition operator", ug1Var.m7695g(i4));
        }
        e62 e62VarM2046o = m2046o(i);
        e62VarM2046o.f3351e = i2;
        e62VarM2046o.f3352f = i3;
        e62VarM2046o.f3348b = i6;
        e62VarM2046o.f3349c = new e62[]{e62Var};
        aw1Var.set(i7, e62VarM2046o);
    }

    /* JADX INFO: renamed from: B */
    public void m2033B(e62 e62Var) {
        e62[] e62VarArr = e62Var.f3349c;
        if (e62VarArr != null && e62VarArr.length > 0) {
            e62VarArr[0] = (e62) this.f2742f;
        }
        this.f2742f = e62Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D */
    public boolean m2034D() {
        aw1 aw1Var = (aw1) this.f2741e;
        int size = aw1Var.size();
        if (size >= 3 && ((e62) aw1Var.get(size - 2)).f3347a == 21) {
            int i = size - 1;
            if (m2027k((e62) aw1Var.get(i))) {
                int i2 = size - 3;
                if (m2027k((e62) aw1Var.get(i2))) {
                    e62 e62Var = (e62) aw1Var.get(i);
                    e62 e62Var2 = (e62) aw1Var.get(i2);
                    if (li2.m5079t(e62Var.f3347a) > li2.m5079t(e62Var2.f3347a)) {
                        aw1Var.set(i2, e62Var);
                    } else {
                        e62Var2 = e62Var;
                        e62Var = e62Var2;
                    }
                    m2028n(e62Var, e62Var2);
                    m2033B(e62Var2);
                    m2050v();
                    return true;
                }
            }
        }
        if (size < 2) {
            return false;
        }
        int i3 = size - 1;
        e62 e62Var3 = (e62) aw1Var.get(i3);
        int i4 = size - 2;
        e62 e62Var4 = (e62) aw1Var.get(i4);
        if (e62Var4.f3347a != 21) {
            return false;
        }
        if (size >= 3) {
            m2026b((e62) aw1Var.get(size - 3));
        }
        aw1Var.set(i4, e62Var3);
        aw1Var.set(i3, e62Var4);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m2035a() {
        e62[] e62VarArrM2051w = m2051w();
        if (e62VarArrM2051w.length > 0) {
            m2026b(e62VarArrM2051w[e62VarArrM2051w.length - 1]);
        }
        if (e62VarArrM2051w.length == 0) {
            m2052x(m2046o(1));
        } else {
            m2052x(m2036c(e62VarArrM2051w, 19));
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x019f  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX INFO: renamed from: c */
    public e62 m2036c(e62[] e62VarArr, int i) {
        int i2;
        int i3;
        e62 e62Var;
        int i4;
        int length;
        int[] iArr;
        int i5;
        int i6 = 0;
        int i7 = 1;
        if (e62VarArr.length == 1) {
            return e62VarArr[0];
        }
        int length2 = 0;
        for (e62 e62Var2 : e62VarArr) {
            length2 += e62Var2.f3347a == i ? e62Var2.f3349c.length : 1;
        }
        e62[] e62VarArrM2025C = new e62[length2];
        int length3 = 0;
        for (e62 e62Var3 : e62VarArr) {
            if (e62Var3.f3347a == i) {
                e62[] e62VarArr2 = e62Var3.f3349c;
                System.arraycopy(e62VarArr2, 0, e62VarArrM2025C, length3, e62VarArr2.length);
                length3 += e62Var3.f3349c.length;
                m2033B(e62Var3);
            } else {
                e62VarArrM2025C[length3] = e62Var3;
                length3++;
            }
        }
        e62 e62VarM2046o = m2046o(i);
        e62VarM2046o.f3349c = e62VarArrM2025C;
        if (i == 19) {
            if (length2 < 2) {
                i2 = 0;
            } else {
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int[] iArr2 = null;
                while (i8 <= length2) {
                    int i13 = i6;
                    if (i8 < length2) {
                        e62 e62Var4 = e62VarArrM2025C[i8];
                        i4 = i7;
                        if (e62Var4.f3347a == 18) {
                            e62[] e62VarArr3 = e62Var4.f3349c;
                            if (e62VarArr3.length > 0) {
                                e62Var4 = e62VarArr3[i13];
                            }
                        }
                        if (e62Var4.f3347a == 3) {
                            iArr = e62Var4.f3350d;
                            length = iArr.length;
                            i6 = e62Var4.f3348b & 1;
                        } else {
                            i6 = i13;
                            length = i6;
                            iArr = null;
                        }
                        if (i6 == i10) {
                            int i14 = i13;
                            while (i14 < i11 && i14 < length && iArr2[i14] == iArr[i14]) {
                                i14++;
                            }
                            if (i14 > 0) {
                                i11 = i14;
                            }
                        }
                        i8++;
                        i6 = i13;
                        i7 = i4;
                    } else {
                        i4 = i7;
                        length = i6;
                        iArr = null;
                    }
                    if (i8 != i12) {
                        if (i8 == i12 + 1) {
                            i5 = i9 + 1;
                            e62VarArrM2025C[i9] = e62VarArrM2025C[i12];
                        } else {
                            e62 e62VarM2046o2 = m2046o(3);
                            e62VarM2046o2.f3348b = i10;
                            int[] iArr3 = new int[i11];
                            for (int i15 = i13; i15 < i11; i15++) {
                                iArr3[i15] = iArr2[i15];
                            }
                            e62VarM2046o2.f3350d = iArr3;
                            for (int i16 = i12; i16 < i8; i16++) {
                                e62VarArrM2025C[i16] = m2054z(e62VarArrM2025C[i16], i11);
                            }
                            e62 e62VarM2036c = m2036c(m2025C(e62VarArrM2025C, i12, i8), 19);
                            e62 e62VarM2046o3 = m2046o(18);
                            e62VarM2046o3.f3349c = new e62[]{e62VarM2046o2, e62VarM2036c};
                            i5 = i9 + 1;
                            e62VarArrM2025C[i9] = e62VarM2046o3;
                        }
                        i9 = i5;
                    }
                    iArr2 = iArr;
                    i10 = i6;
                    i11 = length;
                    i12 = i8;
                    i8++;
                    i6 = i13;
                    i7 = i4;
                }
                int i17 = i6;
                int i18 = i7;
                int i19 = i17;
                int i20 = i19;
                int i21 = i20;
                e62 e62Var5 = null;
                while (i19 <= i9) {
                    if (i19 < i9) {
                        e62Var = e62VarArrM2025C[i19];
                        int i22 = e62Var.f3347a;
                        if (i22 == 2) {
                            e62Var = null;
                        } else if (i22 == 18) {
                            e62[] e62VarArr4 = e62Var.f3349c;
                            if (e62VarArr4.length > 0) {
                                e62Var = e62VarArr4[i17];
                                if (e62Var.f3347a == 2) {
                                    e62Var = null;
                                }
                            }
                        }
                        if (e62Var5 == null || !e62Var5.equals(e62Var) || (!m2027k(e62Var5) && (e62Var5.f3347a != 17 || e62Var5.f3351e != e62Var5.f3352f || !m2027k(e62Var5.f3349c[i17])))) {
                        }
                        i19++;
                        i18 = 1;
                    } else {
                        e62Var = null;
                    }
                    if (i19 != i21) {
                        if (i19 == i21 + 1) {
                            e62VarArrM2025C[i20] = e62VarArrM2025C[i21];
                            i20++;
                        } else {
                            int i23 = i21;
                            while (i23 < i19) {
                                int i24 = i23 != i21 ? i18 : i17;
                                e62 e62VarM2046o4 = e62VarArrM2025C[i23];
                                if (e62VarM2046o4.f3347a == 18) {
                                    e62[] e62VarArr5 = e62VarM2046o4.f3349c;
                                    if (e62VarArr5.length > 0) {
                                        if (i24 != 0) {
                                            m2033B(e62VarArr5[i17]);
                                        }
                                        e62[] e62VarArr6 = e62VarM2046o4.f3349c;
                                        int i25 = i18;
                                        e62[] e62VarArrM2025C2 = m2025C(e62VarArr6, i25, e62VarArr6.length);
                                        e62VarM2046o4.f3349c = e62VarArrM2025C2;
                                        int length4 = e62VarArrM2025C2.length;
                                        if (length4 == 0) {
                                            e62VarM2046o4.f3347a = 2;
                                            e62VarM2046o4.f3349c = e62.f3346j;
                                        } else if (length4 == i25) {
                                            e62 e62Var6 = e62VarArrM2025C2[i17];
                                            m2033B(e62VarM2046o4);
                                            e62VarM2046o4 = e62Var6;
                                        }
                                    } else {
                                        if (i24 != 0) {
                                            m2033B(e62VarM2046o4);
                                        }
                                        e62VarM2046o4 = m2046o(2);
                                    }
                                } else {
                                    if (i24 != 0) {
                                        m2033B(e62VarM2046o4);
                                    }
                                    e62VarM2046o4 = m2046o(2);
                                }
                                e62VarArrM2025C[i23] = e62VarM2046o4;
                                i23++;
                                i18 = 1;
                            }
                            e62 e62VarM2036c2 = m2036c(m2025C(e62VarArrM2025C, i21, i19), 19);
                            e62 e62VarM2046o5 = m2046o(18);
                            e62VarM2046o5.f3349c = new e62[]{e62Var5, e62VarM2036c2};
                            e62VarArrM2025C[i20] = e62VarM2046o5;
                            i20++;
                        }
                    }
                    i21 = i19;
                    e62Var5 = e62Var;
                    i19++;
                    i18 = 1;
                }
                int i26 = i17;
                int i27 = i26;
                int i28 = i27;
                while (i26 <= i20) {
                    if (i26 >= i20 || !m2027k(e62VarArrM2025C[i26])) {
                        if (i26 != i28) {
                            int i29 = i28 + 1;
                            if (i26 == i29) {
                                i3 = i27 + 1;
                                e62VarArrM2025C[i27] = e62VarArrM2025C[i28];
                            } else {
                                int i30 = i28;
                                for (int i31 = i29; i31 < i26; i31++) {
                                    e62 e62Var7 = e62VarArrM2025C[i30];
                                    e62 e62Var8 = e62VarArrM2025C[i31];
                                    if (li2.m5079t(e62Var7.f3347a) < li2.m5079t(e62Var8.f3347a) || (e62Var7.f3347a == e62Var8.f3347a && e62Var7.f3350d.length < e62Var8.f3350d.length)) {
                                        i30 = i31;
                                    }
                                }
                                e62 e62Var9 = e62VarArrM2025C[i28];
                                e62VarArrM2025C[i28] = e62VarArrM2025C[i30];
                                e62VarArrM2025C[i30] = e62Var9;
                                while (i29 < i26) {
                                    m2028n(e62VarArrM2025C[i28], e62VarArrM2025C[i29]);
                                    m2033B(e62VarArrM2025C[i29]);
                                    i29++;
                                }
                                m2026b(e62VarArrM2025C[i28]);
                                i3 = i27 + 1;
                                e62VarArrM2025C[i27] = e62VarArrM2025C[i28];
                            }
                            i27 = i3;
                        }
                        if (i26 < i20) {
                            e62VarArrM2025C[i27] = e62VarArrM2025C[i26];
                            i27++;
                        }
                        i28 = i26 + 1;
                    }
                    i26++;
                }
                int i32 = i17;
                int i33 = i32;
                while (i32 < i27) {
                    int i34 = i32 + 1;
                    if (i34 >= i27 || e62VarArrM2025C[i32].f3347a != 2 || e62VarArrM2025C[i34].f3347a != 2) {
                        e62VarArrM2025C[i33] = e62VarArrM2025C[i32];
                        i33++;
                    }
                    i32 = i34;
                }
                i2 = i17;
                e62VarArrM2025C = m2025C(e62VarArrM2025C, i2, i33);
            }
            e62VarM2046o.f3349c = e62VarArrM2025C;
            if (e62VarArrM2025C.length == 1) {
                e62 e62Var10 = e62VarArrM2025C[i2];
                m2033B(e62VarM2046o);
                return e62Var10;
            }
        }
        return e62VarM2046o;
    }

    /* JADX INFO: renamed from: d */
    public void m2037d() {
        m2045m(-1, 0);
        e62[] e62VarArrM2051w = m2051w();
        if (e62VarArrM2051w.length == 0) {
            m2052x(m2046o(2));
        } else {
            m2052x(m2036c(e62VarArrM2051w, 18));
        }
    }

    /* JADX INFO: renamed from: e */
    public void m2038e(int i, Class cls) {
        NavigableMap navigableMapM2043j = m2043j(cls);
        Integer num = (Integer) navigableMapM2043j.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM2043j.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapM2043j.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    /* JADX INFO: renamed from: f */
    public void m2039f(int i) {
        while (this.f2739c > i) {
            Object objM7514O = ((te0) this.f2740d).m7514O();
            f40.m2927e(objM7514O);
            C0279dk c0279dkM2041h = m2041h(objM7514O.getClass());
            this.f2739c -= c0279dkM2041h.m2273b() * c0279dkM2041h.m2272a(objM7514O);
            m2038e(c0279dkM2041h.m2272a(objM7514O), objM7514O.getClass());
            if (Log.isLoggable(c0279dkM2041h.m2274c(), 2)) {
                c0279dkM2041h.m2272a(objM7514O);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public synchronized Object m2040g(int i, Class cls) {
        lg1 lg1Var;
        int i2;
        try {
            Integer num = (Integer) m2043j(cls).ceilingKey(Integer.valueOf(i));
            boolean z = num != null && ((i2 = this.f2739c) == 0 || this.f2738b / i2 >= 2 || num.intValue() <= i * 8);
            mg1 mg1Var = (mg1) this.f2741e;
            if (z) {
                int iIntValue = num.intValue();
                ly1 ly1VarM5338j0 = (ly1) ((ArrayDeque) mg1Var.f8967a).poll();
                if (ly1VarM5338j0 == null) {
                    ly1VarM5338j0 = mg1Var.m5338j0();
                }
                lg1Var = (lg1) ly1VarM5338j0;
                lg1Var.f7231b = iIntValue;
                lg1Var.f7232c = cls;
            } else {
                ly1 ly1VarM5338j1 = (ly1) ((ArrayDeque) mg1Var.f8967a).poll();
                if (ly1VarM5338j1 == null) {
                    ly1VarM5338j1 = mg1Var.m5338j0();
                }
                lg1Var = (lg1) ly1VarM5338j1;
                lg1Var.f7231b = i;
                lg1Var.f7232c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return m2042i(lg1Var, cls);
    }

    /* JADX INFO: renamed from: h */
    public C0279dk m2041h(Class cls) {
        C0279dk c0279dk;
        HashMap map = (HashMap) this.f2742f;
        C0279dk c0279dk2 = (C0279dk) map.get(cls);
        if (c0279dk2 != null) {
            return c0279dk2;
        }
        if (cls.equals(int[].class)) {
            c0279dk = new C0279dk(1);
        } else {
            if (!cls.equals(byte[].class)) {
                pt1.m6581o("No array pool found for: ".concat(cls.getSimpleName()));
                return null;
            }
            c0279dk = new C0279dk(0);
        }
        map.put(cls, c0279dk);
        return c0279dk;
    }

    /* JADX INFO: renamed from: i */
    public Object m2042i(lg1 lg1Var, Class cls) {
        C0279dk c0279dkM2041h = m2041h(cls);
        Object objM7503C = ((te0) this.f2740d).m7503C(lg1Var);
        if (objM7503C != null) {
            this.f2739c -= c0279dkM2041h.m2273b() * c0279dkM2041h.m2272a(objM7503C);
            m2038e(c0279dkM2041h.m2272a(objM7503C), cls);
        }
        if (objM7503C != null) {
            return objM7503C;
        }
        Log.isLoggable(c0279dkM2041h.m2274c(), 2);
        int i = lg1Var.f7231b;
        switch (c0279dkM2041h.f3023a) {
            case 0:
                return new byte[i];
            default:
                return new int[i];
        }
    }

    /* JADX INFO: renamed from: j */
    public NavigableMap m2043j(Class cls) {
        HashMap map = this.f2737a;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    /* JADX INFO: renamed from: l */
    public void m2044l(int i) {
        int i2 = this.f2738b;
        e62 e62VarM2046o = m2046o(3);
        e62VarM2046o.f3348b = i2;
        if ((i2 & 1) != 0 && i >= 65 && i <= 66639) {
            int i3 = i;
            for (int iM3811o = ho3.m3811o(i); iM3811o != i; iM3811o = ho3.m3811o(iM3811o)) {
                if (i3 > iM3811o) {
                    i3 = iM3811o;
                }
            }
            i = i3;
        }
        e62VarM2046o.f3350d = new int[]{i};
        m2052x(e62VarM2046o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public boolean m2045m(int i, int i2) {
        aw1 aw1Var = (aw1) this.f2741e;
        int size = aw1Var.size();
        if (size >= 2) {
            e62 e62Var = (e62) aw1Var.get(size - 1);
            e62 e62Var2 = (e62) aw1Var.get(size - 2);
            if (e62Var.f3347a == 3 && e62Var2.f3347a == 3 && (e62Var.f3348b & 1) == (e62Var2.f3348b & 1)) {
                int[] iArr = e62Var2.f3350d;
                int[] iArr2 = e62Var.f3350d;
                int[] iArr3 = new int[iArr.length + iArr2.length];
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
                e62Var2.f3350d = iArr3;
                if (i >= 0) {
                    e62Var.f3350d = new int[]{i};
                    e62Var.f3348b = i2;
                    return true;
                }
                m2050v();
                m2033B(e62Var);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public e62 m2046o(int i) {
        e62[] e62VarArr;
        e62 e62Var = (e62) this.f2742f;
        if (e62Var == null || (e62VarArr = e62Var.f3349c) == null || e62VarArr.length <= 0) {
            return new e62(i);
        }
        this.f2742f = e62VarArr[0];
        e62Var.f3348b = 0;
        e62Var.f3349c = e62.f3346j;
        e62Var.f3350d = null;
        e62Var.f3352f = 0;
        e62Var.f3351e = 0;
        e62Var.f3353g = 0;
        e62Var.f3354h = null;
        e62Var.f3347a = i;
        return e62Var;
    }

    /* JADX INFO: renamed from: p */
    public e62 m2047p(int i) {
        e62 e62VarM2046o = m2046o(i);
        e62VarM2046o.f3348b = this.f2738b;
        return m2052x(e62VarM2046o);
    }

    /* JADX INFO: renamed from: t */
    public boolean m2048t(ug1 ug1Var, C0955vn c0955vn) {
        int i = ug1Var.f12785b;
        if ((this.f2738b & 64) != 0 && ug1Var.m7699k() && ug1Var.m7702o() == 92 && ug1Var.m7699k()) {
            ug1Var.m7702o();
            C0992wn c0992wn = (C0992wn) C0992wn.f13975c.get(ug1Var.m7695g(i));
            if (c0992wn != null) {
                c0955vn.m8011c(c0992wn, (this.f2738b & 1) != 0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public boolean m2049u(ug1 ug1Var, C0955vn c0955vn) {
        String strSubstring;
        ev1 ev1Var;
        ev1 ev1Var2;
        int i = ug1Var.f12785b;
        if ((this.f2738b & 128) == 0 || !(ug1Var.m7698j("\\p") || ug1Var.m7698j("\\P"))) {
            return false;
        }
        int i2 = 1;
        ug1Var.m7705r(1);
        int i3 = ug1Var.m7702o() == 80 ? -1 : 1;
        if (!ug1Var.m7699k()) {
            ug1Var.f12785b = i;
            throw new C0961vt("invalid character class range", ug1Var.m7704q());
        }
        int iM7702o = ug1Var.m7702o();
        if (iM7702o != 123) {
            char c = (char) iM7702o;
            strSubstring = iM7702o == c ? String.valueOf(c) : new String(Character.toChars(c));
        } else {
            String strM7704q = ug1Var.m7704q();
            int iIndexOf = strM7704q.indexOf(125);
            if (iIndexOf < 0) {
                ug1Var.f12785b = i;
                throw new C0961vt("invalid character class range", ug1Var.m7704q());
            }
            strSubstring = strM7704q.substring(0, iIndexOf);
            ug1Var.f12785b = strSubstring.length() + ug1Var.f12785b;
            ug1Var.m7705r(1);
        }
        if (!strSubstring.isEmpty() && strSubstring.charAt(0) == '^') {
            i3 = -i3;
            strSubstring = strSubstring.substring(1);
        }
        if (strSubstring.equals("Any")) {
            int[][] iArr = f2736g;
            ev1Var = new ev1(i2, iArr, iArr);
        } else {
            int[][] iArr2 = (int[][]) cu2.f2580D1.get(strSubstring);
            if (iArr2 != null) {
                ev1Var2 = new ev1(i2, iArr2, cu2.f2610N1.get(strSubstring));
            } else {
                int[][] iArr3 = (int[][]) cu2.f2583E1.get(strSubstring);
                if (iArr3 != null) {
                    ev1Var2 = new ev1(i2, iArr3, cu2.f2595I1.get(strSubstring));
                } else {
                    ev1Var = null;
                }
            }
            ev1Var = ev1Var2;
        }
        if (ev1Var == null) {
            throw new C0961vt("invalid character class range", ug1Var.m7695g(i));
        }
        int[][] iArr4 = (int[][]) ev1Var.f3682b;
        int[][] iArr5 = (int[][]) ev1Var.f3683c;
        if ((this.f2738b & 1) != 0 && iArr5 != null) {
            C0955vn c0955vn2 = new C0955vn(0);
            c0955vn2.m8013e(iArr4);
            c0955vn2.m8013e(iArr5);
            c0955vn2.m8014f();
            c0955vn.m8009a(c0955vn2.m8017j(), i3);
            return true;
        }
        if (i3 >= 0) {
            c0955vn.m8013e(iArr4);
            return true;
        }
        int i4 = 0;
        for (int[] iArr6 : iArr4) {
            int i5 = iArr6[0];
            int i6 = iArr6[1];
            int i7 = iArr6[2];
            if (i7 == 1) {
                int i8 = i5 - 1;
                if (i4 <= i8) {
                    c0955vn.m8012d(i4, i8);
                }
                i4 = i6 + 1;
            } else {
                while (i5 <= i6) {
                    int i9 = i5 - 1;
                    if (i4 <= i9) {
                        c0955vn.m8012d(i4, i9);
                    }
                    i4 = i5 + 1;
                    i5 += i7;
                }
            }
        }
        if (i4 <= 1114111) {
            c0955vn.m8012d(i4, 1114111);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public e62 m2050v() {
        aw1 aw1Var = (aw1) this.f2741e;
        return (e62) aw1Var.remove(aw1Var.size() - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public e62[] m2051w() {
        aw1 aw1Var = (aw1) this.f2741e;
        int size = aw1Var.size();
        int i = size;
        while (i > 0 && li2.m5079t(((e62) aw1Var.get(i - 1)).f3347a) < 19) {
            i--;
        }
        e62[] e62VarArr = (e62[]) aw1Var.subList(i, size).toArray(new e62[size - i]);
        aw1Var.removeRange(i, size);
        return e62VarArr;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX INFO: renamed from: x */
    public e62 m2052x(e62 e62Var) {
        int[] iArr;
        int i;
        int iM3811o;
        int i2;
        int[] iArr2;
        int i3;
        int i4;
        int i5 = e62Var.f3347a;
        if (i5 == 4) {
            int[] iArr3 = e62Var.f3350d;
            if (iArr3.length == 2 && (i4 = iArr3[0]) == iArr3[1]) {
                if (m2045m(i4, this.f2738b & (-2))) {
                    return null;
                }
                e62Var.f3347a = 3;
                e62Var.f3350d = new int[]{e62Var.f3350d[0]};
                e62Var.f3348b = this.f2738b & (-2);
            } else if (i5 == 4) {
                iArr2 = e62Var.f3350d;
                if (iArr2.length != 4 && (i3 = iArr2[0]) == iArr2[1] && iArr2[2] == iArr2[3]) {
                    int iM3811o2 = ho3.m3811o(i3);
                    int i6 = e62Var.f3350d[2];
                    if (iM3811o2 != i6 || ho3.m3811o(i6) != e62Var.f3350d[0]) {
                        if (e62Var.f3347a == 4) {
                            iArr = e62Var.f3350d;
                            if (iArr.length == 2) {
                                i = iArr[0];
                                if (i + 1 == iArr[1]) {
                                    iM3811o = ho3.m3811o(i);
                                    i2 = e62Var.f3350d[1];
                                    if (iM3811o != i2) {
                                    }
                                }
                            }
                        }
                        m2045m(-1, 0);
                    } else {
                        if (m2045m(e62Var.f3350d[0], this.f2738b | 1)) {
                            return null;
                        }
                        e62Var.f3347a = 3;
                        e62Var.f3350d = new int[]{e62Var.f3350d[0]};
                        e62Var.f3348b = this.f2738b | 1;
                    }
                } else {
                    if (e62Var.f3347a == 4) {
                        iArr = e62Var.f3350d;
                        if (iArr.length == 2) {
                            i = iArr[0];
                            if (i + 1 == iArr[1]) {
                                iM3811o = ho3.m3811o(i);
                                i2 = e62Var.f3350d[1];
                                if (iM3811o != i2 && ho3.m3811o(i2) == e62Var.f3350d[0]) {
                                    if (m2045m(e62Var.f3350d[0], this.f2738b | 1)) {
                                        return null;
                                    }
                                    e62Var.f3347a = 3;
                                    e62Var.f3350d = new int[]{e62Var.f3350d[0]};
                                    e62Var.f3348b = this.f2738b | 1;
                                }
                            }
                        }
                    }
                    m2045m(-1, 0);
                }
            } else {
                if (e62Var.f3347a == 4) {
                    iArr = e62Var.f3350d;
                    if (iArr.length == 2) {
                        i = iArr[0];
                        if (i + 1 == iArr[1]) {
                            iM3811o = ho3.m3811o(i);
                            i2 = e62Var.f3350d[1];
                            if (iM3811o != i2) {
                            }
                        }
                    }
                }
                m2045m(-1, 0);
            }
        } else if (i5 == 4) {
            iArr2 = e62Var.f3350d;
            if (iArr2.length != 4) {
                if (e62Var.f3347a == 4) {
                    iArr = e62Var.f3350d;
                    if (iArr.length == 2) {
                        i = iArr[0];
                        if (i + 1 == iArr[1]) {
                            iM3811o = ho3.m3811o(i);
                            i2 = e62Var.f3350d[1];
                            if (iM3811o != i2) {
                            }
                        }
                    }
                }
                m2045m(-1, 0);
            } else {
                if (e62Var.f3347a == 4) {
                    iArr = e62Var.f3350d;
                    if (iArr.length == 2) {
                        i = iArr[0];
                        if (i + 1 == iArr[1]) {
                            iM3811o = ho3.m3811o(i);
                            i2 = e62Var.f3350d[1];
                            if (iM3811o != i2) {
                            }
                        }
                    }
                }
                m2045m(-1, 0);
            }
        } else {
            if (e62Var.f3347a == 4) {
                iArr = e62Var.f3350d;
                if (iArr.length == 2) {
                    i = iArr[0];
                    if (i + 1 == iArr[1]) {
                        iM3811o = ho3.m3811o(i);
                        i2 = e62Var.f3350d[1];
                        if (iM3811o != i2) {
                        }
                    }
                }
            }
            m2045m(-1, 0);
        }
        ((aw1) this.f2741e).add(e62Var);
        return e62Var;
    }

    /* JADX INFO: renamed from: y */
    public synchronized void m2053y(Object obj) {
        Class<?> cls = obj.getClass();
        C0279dk c0279dkM2041h = m2041h(cls);
        int iM2272a = c0279dkM2041h.m2272a(obj);
        int iM2273b = c0279dkM2041h.m2273b() * iM2272a;
        if (iM2273b <= this.f2738b / 2) {
            mg1 mg1Var = (mg1) this.f2741e;
            ly1 ly1VarM5338j0 = (ly1) ((ArrayDeque) mg1Var.f8967a).poll();
            if (ly1VarM5338j0 == null) {
                ly1VarM5338j0 = mg1Var.m5338j0();
            }
            lg1 lg1Var = (lg1) ly1VarM5338j0;
            lg1Var.f7231b = iM2272a;
            lg1Var.f7232c = cls;
            ((te0) this.f2740d).m7513N(lg1Var, obj);
            NavigableMap navigableMapM2043j = m2043j(cls);
            Integer num = (Integer) navigableMapM2043j.get(Integer.valueOf(lg1Var.f7231b));
            Integer numValueOf = Integer.valueOf(lg1Var.f7231b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM2043j.put(numValueOf, Integer.valueOf(iIntValue));
            this.f2739c += iM2273b;
            m2039f(this.f2738b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[LOOP:0: B:22:0x0047->B:23:0x0049, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX INFO: renamed from: z */
    public e62 m2054z(e62 e62Var, int i) {
        int[] iArr;
        int length;
        int i2;
        int[] iArr2;
        int i3;
        int i4 = e62Var.f3347a;
        if (i4 == 18) {
            e62[] e62VarArr = e62Var.f3349c;
            if (e62VarArr.length > 0) {
                e62 e62VarM2054z = m2054z(e62VarArr[0], i);
                e62Var.f3349c[0] = e62VarM2054z;
                if (e62VarM2054z.f3347a == 2) {
                    m2033B(e62VarM2054z);
                    e62[] e62VarArr2 = e62Var.f3349c;
                    int length2 = e62VarArr2.length;
                    if (length2 == 0 || length2 == 1) {
                        e62Var.f3347a = 2;
                        e62Var.f3349c = null;
                        return e62Var;
                    }
                    if (length2 != 2) {
                        e62Var.f3349c = m2025C(e62VarArr2, 1, e62VarArr2.length);
                        return e62Var;
                    }
                    e62 e62Var2 = e62VarArr2[1];
                    m2033B(e62Var);
                    return e62Var2;
                }
            } else if (i4 == 3) {
                iArr = e62Var.f3350d;
                length = iArr.length;
                i2 = length - i;
                iArr2 = new int[i2];
                for (i3 = i; i3 < length; i3++) {
                    iArr2[i3 - i] = iArr[i3];
                }
                e62Var.f3350d = iArr2;
                if (i2 == 0) {
                    e62Var.f3347a = 2;
                }
            }
        } else if (i4 == 3) {
            iArr = e62Var.f3350d;
            length = iArr.length;
            i2 = length - i;
            iArr2 = new int[i2];
            while (i3 < length) {
                iArr2[i3 - i] = iArr[i3];
            }
            e62Var.f3350d = iArr2;
            if (i2 == 0) {
                e62Var.f3347a = 2;
            }
        }
        return e62Var;
    }

    public cw1(String str, int i) {
        this.f2741e = new aw1();
        this.f2739c = 0;
        this.f2737a = new HashMap();
        this.f2740d = str;
        this.f2738b = i;
    }
}
