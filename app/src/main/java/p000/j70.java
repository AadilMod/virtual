package p000;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class j70 {

    /* JADX INFO: renamed from: a */
    public C1001ww f6042a;

    /* JADX INFO: renamed from: b */
    public boolean f6043b;

    /* JADX INFO: renamed from: c */
    public boolean f6044c;

    /* JADX INFO: renamed from: d */
    public C1001ww f6045d;

    /* JADX INFO: renamed from: e */
    public ArrayList f6046e;

    /* JADX INFO: renamed from: f */
    public C0621mw f6047f;

    /* JADX INFO: renamed from: g */
    public C0643nh f6048g;

    /* JADX INFO: renamed from: h */
    public ArrayList f6049h;

    /* JADX INFO: renamed from: a */
    public final void m4391a(k70 k70Var, int i, ArrayList arrayList, xa2 xa2Var) {
        s13 s13Var = k70Var.f6648d;
        xa2 xa2Var2 = s13Var.f11767c;
        k70 k70Var2 = s13Var.f11773i;
        k70 k70Var3 = s13Var.f11772h;
        if (xa2Var2 == null) {
            C1001ww c1001ww = this.f6042a;
            if (s13Var == c1001ww.f13594d || s13Var == c1001ww.f13596e) {
                return;
            }
            if (xa2Var == null) {
                xa2Var = new xa2();
                xa2Var.f14310a = null;
                xa2Var.f14311b = new ArrayList();
                xa2Var.f14310a = s13Var;
                arrayList.add(xa2Var);
            }
            s13Var.f11767c = xa2Var;
            xa2Var.f14311b.add(s13Var);
            ArrayList arrayList2 = k70Var3.f6655k;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                h70 h70Var = (h70) obj;
                if (h70Var instanceof k70) {
                    m4391a((k70) h70Var, i, arrayList, xa2Var);
                }
            }
            ArrayList arrayList3 = k70Var2.f6655k;
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                h70 h70Var2 = (h70) obj2;
                if (h70Var2 instanceof k70) {
                    m4391a((k70) h70Var2, i, arrayList, xa2Var);
                }
            }
            if (i == 1 && (s13Var instanceof jy2)) {
                ArrayList arrayList4 = ((jy2) s13Var).f6452k.f6655k;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = arrayList4.get(i5);
                    i5++;
                    h70 h70Var3 = (h70) obj3;
                    if (h70Var3 instanceof k70) {
                        m4391a((k70) h70Var3, i, arrayList, xa2Var);
                    }
                }
            }
            ArrayList arrayList5 = k70Var3.f6656l;
            int size4 = arrayList5.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList5.get(i6);
                i6++;
                m4391a((k70) obj4, i, arrayList, xa2Var);
            }
            ArrayList arrayList6 = k70Var2.f6656l;
            int size5 = arrayList6.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                m4391a((k70) obj5, i, arrayList, xa2Var);
            }
            if (i == 1 && (s13Var instanceof jy2)) {
                ArrayList arrayList7 = ((jy2) s13Var).f6452k.f6656l;
                int size6 = arrayList7.size();
                while (i2 < size6) {
                    Object obj6 = arrayList7.get(i2);
                    i2++;
                    m4391a((k70) obj6, i, arrayList, xa2Var);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:103:0x01bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x01c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:112:0x01de  */
    /* JADX WARN: Code duplicated, block: B:114:0x0207  */
    /* JADX WARN: Code duplicated, block: B:116:0x020a  */
    /* JADX WARN: Code duplicated, block: B:117:0x021f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0224  */
    /* JADX WARN: Code duplicated, block: B:121:0x0228  */
    /* JADX WARN: Code duplicated, block: B:126:0x025f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0269  */
    /* JADX WARN: Code duplicated, block: B:134:0x029a  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x02a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:149:0x0306  */
    /* JADX WARN: Code duplicated, block: B:152:0x0311  */
    /* JADX WARN: Code duplicated, block: B:155:0x0324  */
    /* JADX WARN: Code duplicated, block: B:156:0x0337  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1 A[PHI: r0
      0x00d1: PHI (r0v22 int) = (r0v20 int), (r0v99 int) binds: [B:68:0x00c9, B:62:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x012c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0131  */
    /* JADX WARN: Code duplicated, block: B:85:0x0144  */
    /* JADX WARN: Code duplicated, block: B:87:0x0147  */
    /* JADX WARN: Code duplicated, block: B:89:0x014b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0182  */
    /* JADX WARN: Code duplicated, block: B:97:0x018c  */
    /* JADX INFO: renamed from: b */
    public final void m4392b(C1001ww c1001ww) {
        int i;
        int i2;
        int iM8074o;
        int iM8070i;
        int i3;
        int iM8070i2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f;
        int i16;
        int i17;
        ArrayList arrayList = c1001ww.f14124p0;
        int[] iArr = c1001ww.f13617o0;
        int size = arrayList.size();
        char c = 0;
        int i18 = 0;
        while (i18 < size) {
            Object obj = arrayList.get(i18);
            i18++;
            C0964vw c0964vw = (C0964vw) obj;
            int[] iArr2 = c0964vw.f13617o0;
            C0438hw[] c0438hwArr = c0964vw.f13577P;
            C0438hw c0438hw = c0964vw.f13572K;
            C0438hw c0438hw2 = c0964vw.f13570I;
            C0438hw c0438hw3 = c0964vw.f13571J;
            C0438hw c0438hw4 = c0964vw.f13569H;
            int i19 = iArr2[c];
            int i20 = iArr2[1];
            c = c;
            if (c0964vw.f13599f0 == 8) {
                c0964vw.f13588a = true;
            } else {
                float f2 = c0964vw.f13625w;
                if (f2 < 1.0f && i19 == 3) {
                    c0964vw.f13620r = 2;
                }
                float f3 = c0964vw.f13628z;
                if (f3 < 1.0f && i20 == 3) {
                    c0964vw.f13621s = 2;
                }
                if (c0964vw.f13583V > 0.0f) {
                    if (i19 == 3) {
                        i17 = 2;
                        if (i20 == 2 || i20 == 1) {
                            i = 3;
                            c0964vw.f13620r = 3;
                        } else {
                            i = 3;
                        }
                    } else {
                        i = 3;
                        i17 = 2;
                    }
                    if (i20 == i && (i19 == i17 || i19 == 1)) {
                        c0964vw.f13621s = i;
                    } else if (i19 == i && i20 == i) {
                        if (c0964vw.f13620r == 0) {
                            c0964vw.f13620r = i;
                        }
                        if (c0964vw.f13621s == 0) {
                            c0964vw.f13621s = i;
                        }
                    }
                } else {
                    i = 3;
                }
                if (i19 == i && c0964vw.f13620r == 1 && (c0438hw4.f5256f == null || c0438hw3.f5256f == null)) {
                    i19 = 2;
                }
                if (i20 == 3 && c0964vw.f13621s == 1 && (c0438hw2.f5256f == null || c0438hw.f5256f == null)) {
                    i20 = 2;
                }
                n21 n21Var = c0964vw.f13594d;
                n21Var.f11768d = i19;
                int i21 = c0964vw.f13620r;
                n21Var.f11765a = i21;
                jy2 jy2Var = c0964vw.f13596e;
                jy2Var.f11768d = i20;
                ArrayList arrayList2 = arrayList;
                int i22 = c0964vw.f13621s;
                jy2Var.f11765a = i22;
                if (i19 == 4 || i19 == 1) {
                    if (i20 == 4) {
                        i2 = 1;
                    } else if (i20 != 1) {
                        i4 = 2;
                        if (i20 == 2) {
                            i2 = 1;
                        } else {
                            if (i19 != 3) {
                                i5 = i4;
                                i6 = i20;
                                i7 = 1;
                            } else if (i20 == i4 && i20 != 1) {
                                i5 = i4;
                                i8 = 3;
                                i6 = i20;
                                i7 = 1;
                                if (i6 != i8) {
                                    if (i19 == i5 && i19 != i7) {
                                        i12 = i8;
                                        i9 = i19;
                                        i10 = i5;
                                    } else if (i22 == i8) {
                                        if (i19 == i5) {
                                            m4396f(i5, 0, i5, 0, c0964vw);
                                        }
                                        int iM8074o2 = c0964vw.m8074o();
                                        f = c0964vw.f13583V;
                                        if (c0964vw.f13584W == -1) {
                                            f = 1.0f / f;
                                        }
                                        m4396f(i7, iM8074o2, i7, (int) ((iM8074o2 * f) + 0.5f), c0964vw);
                                        c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                        c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                        c0964vw.f13588a = true;
                                    } else if (i22 == 1) {
                                        m4396f(i19, 0, i5, 0, c0964vw);
                                        c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                                    } else {
                                        i13 = i5;
                                        i14 = i19;
                                        if (i22 == 2) {
                                            i15 = iArr[1];
                                            if (i15 != i7 || i15 == 4) {
                                                m4396f(i14, c0964vw.m8074o(), i7, (int) ((f3 * c1001ww.m8070i()) + 0.5f), c0964vw);
                                                c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                                c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                                c0964vw.f13588a = true;
                                            } else {
                                                i9 = i14;
                                                i10 = i13;
                                                i12 = 3;
                                            }
                                        } else {
                                            i9 = i14;
                                            if (c0438hwArr[2].f5256f != null || c0438hwArr[3].f5256f == null) {
                                                m4396f(i13, 0, i6, 0, c0964vw);
                                                c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                                c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                                c0964vw.f13588a = true;
                                            } else {
                                                i10 = i13;
                                            }
                                        }
                                    }
                                    i7 = i7;
                                    i11 = 1;
                                    if (i9 == i12 && i6 == i12) {
                                        if (i21 != i11 || i22 == i11) {
                                            m4396f(i10, 0, i10, 0, c0964vw);
                                            c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                            c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                                        } else if (i22 == 2 && i21 == 2 && iArr[c] == i7 && iArr[i11] == i7) {
                                            m4396f(i7, (int) ((f2 * c1001ww.m8074o()) + 0.5f), i7, (int) ((f3 * c1001ww.m8070i()) + 0.5f), c0964vw);
                                            c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                            c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                            c0964vw.f13588a = true;
                                        }
                                    }
                                } else {
                                    i9 = i19;
                                    i10 = i5;
                                }
                                i11 = 1;
                                i12 = 3;
                                if (i9 == i12) {
                                    if (i21 != i11) {
                                        m4396f(i10, 0, i10, 0, c0964vw);
                                        c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                        c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                                    } else {
                                        m4396f(i10, 0, i10, 0, c0964vw);
                                        c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                        c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                                    }
                                }
                            } else if (i21 == 3) {
                                if (i20 == i4) {
                                    m4396f(i4, 0, i4, 0, c0964vw);
                                }
                                int iM8070i3 = c0964vw.m8070i();
                                m4396f(1, (int) ((iM8070i3 * c0964vw.f13583V) + 0.5f), 1, iM8070i3, c0964vw);
                                c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                c0964vw.f13588a = true;
                            } else {
                                i5 = i4;
                                if (i21 == 1) {
                                    m4396f(i5, 0, i20, 0, c0964vw);
                                    c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                } else if (i21 == 2) {
                                    i16 = iArr[c];
                                    if (i16 != 1 || i16 == 4) {
                                        m4396f(1, (int) ((f2 * c1001ww.m8074o()) + 0.5f), i20, c0964vw.m8070i(), c0964vw);
                                        c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                        c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                        c0964vw.f13588a = true;
                                    } else {
                                        i6 = i20;
                                        i7 = 1;
                                    }
                                } else {
                                    i6 = i20;
                                    i7 = 1;
                                    if (c0438hwArr[c].f5256f != null || c0438hwArr[1].f5256f == null) {
                                        m4396f(i5, 0, i6, 0, c0964vw);
                                        c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                        c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                        c0964vw.f13588a = true;
                                    }
                                }
                            }
                            i8 = 3;
                            if (i6 != i8) {
                                i9 = i19;
                                i10 = i5;
                            } else if (i19 == i5) {
                                if (i22 == i8) {
                                    if (i19 == i5) {
                                        m4396f(i5, 0, i5, 0, c0964vw);
                                    }
                                    int iM8074o3 = c0964vw.m8074o();
                                    f = c0964vw.f13583V;
                                    if (c0964vw.f13584W == -1) {
                                        f = 1.0f / f;
                                    }
                                    m4396f(i7, iM8074o3, i7, (int) ((iM8074o3 * f) + 0.5f), c0964vw);
                                    c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                    c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                    c0964vw.f13588a = true;
                                } else if (i22 == 1) {
                                    m4396f(i19, 0, i5, 0, c0964vw);
                                    c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                                } else {
                                    i13 = i5;
                                    i14 = i19;
                                    if (i22 == 2) {
                                        i15 = iArr[1];
                                        if (i15 != i7) {
                                        }
                                        m4396f(i14, c0964vw.m8074o(), i7, (int) ((f3 * c1001ww.m8070i()) + 0.5f), c0964vw);
                                        c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                        c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                        c0964vw.f13588a = true;
                                    } else {
                                        i9 = i14;
                                        if (c0438hwArr[2].f5256f != null) {
                                        }
                                        m4396f(i13, 0, i6, 0, c0964vw);
                                        c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                        c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                        c0964vw.f13588a = true;
                                    }
                                }
                            } else if (i22 == i8) {
                                if (i19 == i5) {
                                    m4396f(i5, 0, i5, 0, c0964vw);
                                }
                                int iM8074o4 = c0964vw.m8074o();
                                f = c0964vw.f13583V;
                                if (c0964vw.f13584W == -1) {
                                    f = 1.0f / f;
                                }
                                m4396f(i7, iM8074o4, i7, (int) ((iM8074o4 * f) + 0.5f), c0964vw);
                                c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                c0964vw.f13588a = true;
                            } else if (i22 == 1) {
                                m4396f(i19, 0, i5, 0, c0964vw);
                                c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                            } else {
                                i13 = i5;
                                i14 = i19;
                                if (i22 == 2) {
                                    i15 = iArr[1];
                                    if (i15 != i7) {
                                    }
                                    m4396f(i14, c0964vw.m8074o(), i7, (int) ((f3 * c1001ww.m8070i()) + 0.5f), c0964vw);
                                    c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                    c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                    c0964vw.f13588a = true;
                                } else {
                                    i9 = i14;
                                    if (c0438hwArr[2].f5256f != null) {
                                    }
                                    m4396f(i13, 0, i6, 0, c0964vw);
                                    c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                    c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                    c0964vw.f13588a = true;
                                }
                            }
                            i11 = 1;
                            i12 = 3;
                            if (i9 == i12) {
                                if (i21 != i11) {
                                    m4396f(i10, 0, i10, 0, c0964vw);
                                    c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                    c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                                } else {
                                    m4396f(i10, 0, i10, 0, c0964vw);
                                    c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                    c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                                }
                            }
                        }
                    } else {
                        i2 = 1;
                    }
                    iM8074o = c0964vw.m8074o();
                    if (i19 == 4) {
                        iM8074o = (c1001ww.m8074o() - c0438hw4.f5257g) - c0438hw3.f5257g;
                        i19 = i2;
                    }
                    iM8070i = c0964vw.m8070i();
                    if (i20 == 4) {
                        i3 = i2;
                        iM8070i2 = (c1001ww.m8070i() - c0438hw2.f5257g) - c0438hw.f5257g;
                    } else {
                        i3 = i20;
                        iM8070i2 = iM8070i;
                    }
                    m4396f(i19, iM8074o, i3, iM8070i2, c0964vw);
                    c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                    c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                    c0964vw.f13588a = true;
                } else {
                    i4 = 2;
                    if (i19 == 2) {
                        if (i20 == 4) {
                            i2 = 1;
                        } else if (i20 != 1) {
                            i4 = 2;
                            if (i20 == 2) {
                                i2 = 1;
                            } else {
                                if (i19 != 3) {
                                    if (i20 == i4) {
                                    }
                                    if (i21 == 3) {
                                        if (i20 == i4) {
                                            m4396f(i4, 0, i4, 0, c0964vw);
                                        }
                                        int iM8070i4 = c0964vw.m8070i();
                                        m4396f(1, (int) ((iM8070i4 * c0964vw.f13583V) + 0.5f), 1, iM8070i4, c0964vw);
                                        c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                        c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                        c0964vw.f13588a = true;
                                    } else {
                                        i5 = i4;
                                        if (i21 == 1) {
                                            m4396f(i5, 0, i20, 0, c0964vw);
                                            c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                        } else if (i21 == 2) {
                                            i16 = iArr[c];
                                            if (i16 != 1) {
                                            }
                                            m4396f(1, (int) ((f2 * c1001ww.m8074o()) + 0.5f), i20, c0964vw.m8070i(), c0964vw);
                                            c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                            c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                            c0964vw.f13588a = true;
                                        } else {
                                            i6 = i20;
                                            i7 = 1;
                                            if (c0438hwArr[c].f5256f != null) {
                                            }
                                            m4396f(i5, 0, i6, 0, c0964vw);
                                            c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                            c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                            c0964vw.f13588a = true;
                                        }
                                    }
                                } else {
                                    i5 = i4;
                                    i6 = i20;
                                    i7 = 1;
                                }
                                i8 = 3;
                                if (i6 != i8) {
                                    i9 = i19;
                                    i10 = i5;
                                } else if (i19 == i5) {
                                    if (i22 == i8) {
                                        if (i19 == i5) {
                                            m4396f(i5, 0, i5, 0, c0964vw);
                                        }
                                        int iM8074o5 = c0964vw.m8074o();
                                        f = c0964vw.f13583V;
                                        if (c0964vw.f13584W == -1) {
                                            f = 1.0f / f;
                                        }
                                        m4396f(i7, iM8074o5, i7, (int) ((iM8074o5 * f) + 0.5f), c0964vw);
                                        c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                        c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                        c0964vw.f13588a = true;
                                    } else if (i22 == 1) {
                                        m4396f(i19, 0, i5, 0, c0964vw);
                                        c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                                    } else {
                                        i13 = i5;
                                        i14 = i19;
                                        if (i22 == 2) {
                                            i15 = iArr[1];
                                            if (i15 != i7) {
                                            }
                                            m4396f(i14, c0964vw.m8074o(), i7, (int) ((f3 * c1001ww.m8070i()) + 0.5f), c0964vw);
                                            c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                            c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                            c0964vw.f13588a = true;
                                        } else {
                                            i9 = i14;
                                            if (c0438hwArr[2].f5256f != null) {
                                            }
                                            m4396f(i13, 0, i6, 0, c0964vw);
                                            c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                            c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                            c0964vw.f13588a = true;
                                        }
                                    }
                                } else if (i22 == i8) {
                                    if (i19 == i5) {
                                        m4396f(i5, 0, i5, 0, c0964vw);
                                    }
                                    int iM8074o6 = c0964vw.m8074o();
                                    f = c0964vw.f13583V;
                                    if (c0964vw.f13584W == -1) {
                                        f = 1.0f / f;
                                    }
                                    m4396f(i7, iM8074o6, i7, (int) ((iM8074o6 * f) + 0.5f), c0964vw);
                                    c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                    c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                    c0964vw.f13588a = true;
                                } else if (i22 == 1) {
                                    m4396f(i19, 0, i5, 0, c0964vw);
                                    c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                                } else {
                                    i13 = i5;
                                    i14 = i19;
                                    if (i22 == 2) {
                                        i15 = iArr[1];
                                        if (i15 != i7) {
                                        }
                                        m4396f(i14, c0964vw.m8074o(), i7, (int) ((f3 * c1001ww.m8070i()) + 0.5f), c0964vw);
                                        c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                        c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                        c0964vw.f13588a = true;
                                    } else {
                                        i9 = i14;
                                        if (c0438hwArr[2].f5256f != null) {
                                        }
                                        m4396f(i13, 0, i6, 0, c0964vw);
                                        c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                        c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                        c0964vw.f13588a = true;
                                    }
                                }
                                i11 = 1;
                                i12 = 3;
                                if (i9 == i12) {
                                    if (i21 != i11) {
                                        m4396f(i10, 0, i10, 0, c0964vw);
                                        c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                        c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                                    } else {
                                        m4396f(i10, 0, i10, 0, c0964vw);
                                        c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                        c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                                    }
                                }
                            }
                        } else {
                            i2 = 1;
                        }
                        iM8074o = c0964vw.m8074o();
                        if (i19 == 4) {
                            iM8074o = (c1001ww.m8074o() - c0438hw4.f5257g) - c0438hw3.f5257g;
                            i19 = i2;
                        }
                        iM8070i = c0964vw.m8070i();
                        if (i20 == 4) {
                            i3 = i2;
                            iM8070i2 = (c1001ww.m8070i() - c0438hw2.f5257g) - c0438hw.f5257g;
                        } else {
                            i3 = i20;
                            iM8070i2 = iM8070i;
                        }
                        m4396f(i19, iM8074o, i3, iM8070i2, c0964vw);
                        c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                        c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                        c0964vw.f13588a = true;
                    } else {
                        if (i19 != 3) {
                            if (i20 == i4) {
                            }
                            if (i21 == 3) {
                                if (i20 == i4) {
                                    m4396f(i4, 0, i4, 0, c0964vw);
                                }
                                int iM8070i5 = c0964vw.m8070i();
                                m4396f(1, (int) ((iM8070i5 * c0964vw.f13583V) + 0.5f), 1, iM8070i5, c0964vw);
                                c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                c0964vw.f13588a = true;
                            } else {
                                i5 = i4;
                                if (i21 == 1) {
                                    m4396f(i5, 0, i20, 0, c0964vw);
                                    c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                } else if (i21 == 2) {
                                    i16 = iArr[c];
                                    if (i16 != 1) {
                                    }
                                    m4396f(1, (int) ((f2 * c1001ww.m8074o()) + 0.5f), i20, c0964vw.m8070i(), c0964vw);
                                    c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                    c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                    c0964vw.f13588a = true;
                                } else {
                                    i6 = i20;
                                    i7 = 1;
                                    if (c0438hwArr[c].f5256f != null) {
                                    }
                                    m4396f(i5, 0, i6, 0, c0964vw);
                                    c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                    c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                    c0964vw.f13588a = true;
                                }
                            }
                        } else {
                            i5 = i4;
                            i6 = i20;
                            i7 = 1;
                        }
                        i8 = 3;
                        if (i6 != i8) {
                            i9 = i19;
                            i10 = i5;
                        } else if (i19 == i5) {
                            if (i22 == i8) {
                                if (i19 == i5) {
                                    m4396f(i5, 0, i5, 0, c0964vw);
                                }
                                int iM8074o7 = c0964vw.m8074o();
                                f = c0964vw.f13583V;
                                if (c0964vw.f13584W == -1) {
                                    f = 1.0f / f;
                                }
                                m4396f(i7, iM8074o7, i7, (int) ((iM8074o7 * f) + 0.5f), c0964vw);
                                c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                c0964vw.f13588a = true;
                            } else if (i22 == 1) {
                                m4396f(i19, 0, i5, 0, c0964vw);
                                c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                            } else {
                                i13 = i5;
                                i14 = i19;
                                if (i22 == 2) {
                                    i15 = iArr[1];
                                    if (i15 != i7) {
                                    }
                                    m4396f(i14, c0964vw.m8074o(), i7, (int) ((f3 * c1001ww.m8070i()) + 0.5f), c0964vw);
                                    c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                    c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                    c0964vw.f13588a = true;
                                } else {
                                    i9 = i14;
                                    if (c0438hwArr[2].f5256f != null) {
                                    }
                                    m4396f(i13, 0, i6, 0, c0964vw);
                                    c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                    c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                    c0964vw.f13588a = true;
                                }
                            }
                        } else if (i22 == i8) {
                            if (i19 == i5) {
                                m4396f(i5, 0, i5, 0, c0964vw);
                            }
                            int iM8074o8 = c0964vw.m8074o();
                            f = c0964vw.f13583V;
                            if (c0964vw.f13584W == -1) {
                                f = 1.0f / f;
                            }
                            m4396f(i7, iM8074o8, i7, (int) ((iM8074o8 * f) + 0.5f), c0964vw);
                            c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                            c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                            c0964vw.f13588a = true;
                        } else if (i22 == 1) {
                            m4396f(i19, 0, i5, 0, c0964vw);
                            c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                        } else {
                            i13 = i5;
                            i14 = i19;
                            if (i22 == 2) {
                                i15 = iArr[1];
                                if (i15 != i7) {
                                }
                                m4396f(i14, c0964vw.m8074o(), i7, (int) ((f3 * c1001ww.m8070i()) + 0.5f), c0964vw);
                                c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                c0964vw.f13588a = true;
                            } else {
                                i9 = i14;
                                if (c0438hwArr[2].f5256f != null) {
                                }
                                m4396f(i13, 0, i6, 0, c0964vw);
                                c0964vw.f13594d.f11769e.mo4699d(c0964vw.m8074o());
                                c0964vw.f13596e.f11769e.mo4699d(c0964vw.m8070i());
                                c0964vw.f13588a = true;
                            }
                        }
                        i11 = 1;
                        i12 = 3;
                        if (i9 == i12) {
                            if (i21 != i11) {
                                m4396f(i10, 0, i10, 0, c0964vw);
                                c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                            } else {
                                m4396f(i10, 0, i10, 0, c0964vw);
                                c0964vw.f13594d.f11769e.f6688m = c0964vw.m8074o();
                                c0964vw.f13596e.f11769e.f6688m = c0964vw.m8070i();
                            }
                        }
                    }
                }
                arrayList = arrayList2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4393c() {
        C1001ww c1001ww = this.f6042a;
        ArrayList arrayList = this.f6049h;
        ArrayList arrayList2 = this.f6046e;
        arrayList2.clear();
        C1001ww c1001ww2 = this.f6045d;
        c1001ww2.f13594d.mo10f();
        c1001ww2.f13596e.mo10f();
        arrayList2.add(c1001ww2.f13594d);
        arrayList2.add(c1001ww2.f13596e);
        ArrayList arrayList3 = c1001ww2.f14124p0;
        int size = arrayList3.size();
        HashSet hashSet = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            C0964vw c0964vw = (C0964vw) obj;
            if (c0964vw instanceof z01) {
                a11 a11Var = new a11(c0964vw);
                c0964vw.f13594d.mo10f();
                c0964vw.f13596e.mo10f();
                a11Var.f11770f = ((z01) c0964vw).f15191t0;
                arrayList2.add(a11Var);
            } else {
                if (c0964vw.m8081v()) {
                    if (c0964vw.f13590b == null) {
                        c0964vw.f13590b = new C0076bn(c0964vw, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c0964vw.f13590b);
                } else {
                    arrayList2.add(c0964vw.f13594d);
                }
                if (c0964vw.m8082w()) {
                    if (c0964vw.f13592c == null) {
                        c0964vw.f13592c = new C0076bn(c0964vw, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c0964vw.f13592c);
                } else {
                    arrayList2.add(c0964vw.f13596e);
                }
                if (c0964vw instanceof C0385gg) {
                    arrayList2.add(new j21(c0964vw));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            ((s13) obj2).mo10f();
        }
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            s13 s13Var = (s13) obj3;
            if (s13Var.f11766b != c1001ww2) {
                s13Var.mo8d();
            }
        }
        arrayList.clear();
        m4395e(c1001ww.f13594d, 0, arrayList);
        m4395e(c1001ww.f13596e, 1, arrayList);
        this.f6043b = false;
    }

    /* JADX INFO: renamed from: d */
    public final int m4394d(C1001ww c1001ww, int i) {
        ArrayList arrayList;
        int i2;
        long jMo1109j;
        float f;
        long j;
        ArrayList arrayList2 = this.f6049h;
        int size = arrayList2.size();
        long j2 = 0;
        int i3 = 0;
        long jMax = 0;
        while (i3 < size) {
            s13 s13Var = ((xa2) arrayList2.get(i3)).f14310a;
            if (!(s13Var instanceof C0076bn) ? !(i != 0 ? (s13Var instanceof jy2) : (s13Var instanceof n21)) : ((C0076bn) s13Var).f11770f != i) {
                k70 k70Var = (i == 0 ? c1001ww.f13594d : c1001ww.f13596e).f11772h;
                k70 k70Var2 = (i == 0 ? c1001ww.f13594d : c1001ww.f13596e).f11773i;
                k70 k70Var3 = s13Var.f11772h;
                k70 k70Var4 = s13Var.f11773i;
                boolean zContains = k70Var3.f6656l.contains(k70Var);
                boolean zContains2 = k70Var4.f6656l.contains(k70Var2);
                long jMo1109j2 = s13Var.mo1109j();
                if (zContains && zContains2) {
                    long jM8523b = xa2.m8523b(k70Var3, j2);
                    arrayList = arrayList2;
                    long jM8522a = xa2.m8522a(k70Var4, j2);
                    long j3 = jM8523b - jMo1109j2;
                    int i4 = k70Var4.f6650f;
                    i2 = i3;
                    if (j3 >= (-i4)) {
                        j3 += (long) i4;
                    }
                    long j4 = k70Var3.f6650f;
                    long j5 = ((-jM8522a) - jMo1109j2) - j4;
                    if (j5 >= j4) {
                        j5 -= j4;
                    }
                    C0964vw c0964vw = s13Var.f11766b;
                    if (i == 0) {
                        f = c0964vw.f13593c0;
                    } else if (i == 1) {
                        f = c0964vw.f13595d0;
                    } else {
                        c0964vw.getClass();
                        f = -1.0f;
                    }
                    if (f > 0.0f) {
                        j = (long) ((j3 / (1.0f - f)) + (j5 / f));
                    } else {
                        j = 0;
                    }
                    float f2 = j;
                    jMo1109j = (((long) k70Var3.f6650f) + ((((long) ((f2 * f) + 0.5f)) + jMo1109j2) + ((long) (((1.0f - f) * f2) + 0.5f)))) - ((long) k70Var4.f6650f);
                } else {
                    arrayList = arrayList2;
                    i2 = i3;
                    if (zContains) {
                        jMo1109j = Math.max(xa2.m8523b(k70Var3, k70Var3.f6650f), ((long) k70Var3.f6650f) + jMo1109j2);
                    } else if (zContains2) {
                        jMo1109j = Math.max(-xa2.m8522a(k70Var4, k70Var4.f6650f), ((long) (-k70Var4.f6650f)) + jMo1109j2);
                    } else {
                        jMo1109j = (s13Var.mo1109j() + ((long) k70Var3.f6650f)) - ((long) k70Var4.f6650f);
                    }
                }
            } else {
                arrayList = arrayList2;
                jMo1109j = j2;
                i2 = i3;
            }
            jMax = Math.max(jMax, jMo1109j);
            i3 = i2 + 1;
            arrayList2 = arrayList;
            j2 = 0;
        }
        return (int) jMax;
    }

    /* JADX INFO: renamed from: e */
    public final void m4395e(s13 s13Var, int i, ArrayList arrayList) {
        k70 k70Var = s13Var.f11772h;
        k70 k70Var2 = s13Var.f11773i;
        ArrayList arrayList2 = k70Var.f6655k;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            h70 h70Var = (h70) obj;
            if (h70Var instanceof k70) {
                m4391a((k70) h70Var, i, arrayList, null);
            } else if (h70Var instanceof s13) {
                m4391a(((s13) h70Var).f11772h, i, arrayList, null);
            }
        }
        ArrayList arrayList3 = k70Var2.f6655k;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            h70 h70Var2 = (h70) obj2;
            if (h70Var2 instanceof k70) {
                m4391a((k70) h70Var2, i, arrayList, null);
            } else if (h70Var2 instanceof s13) {
                m4391a(((s13) h70Var2).f11773i, i, arrayList, null);
            }
        }
        if (i == 1) {
            ArrayList arrayList4 = ((jy2) s13Var).f6452k.f6655k;
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj3 = arrayList4.get(i2);
                i2++;
                h70 h70Var3 = (h70) obj3;
                if (h70Var3 instanceof k70) {
                    m4391a((k70) h70Var3, i, arrayList, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4396f(int i, int i2, int i3, int i4, C0964vw c0964vw) {
        C0643nh c0643nh = this.f6048g;
        c0643nh.f8467a = i;
        c0643nh.f8468b = i3;
        c0643nh.f8469c = i2;
        c0643nh.f8470d = i4;
        this.f6047f.m5474b(c0964vw, c0643nh);
        c0964vw.m8061K(c0643nh.f8471e);
        c0964vw.m8058H(c0643nh.f8472f);
        c0964vw.f13566E = c0643nh.f8474h;
        int i5 = c0643nh.f8473g;
        c0964vw.f13587Z = i5;
        c0964vw.f13566E = i5 > 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m4397g() {
        C0495jh c0495jh;
        j70 j70Var = this;
        ArrayList arrayList = j70Var.f6042a.f14124p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            C0964vw c0964vw = (C0964vw) arrayList.get(i);
            if (!c0964vw.f13588a) {
                int[] iArr = c0964vw.f13617o0;
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = c0964vw.f13620r;
                int i6 = c0964vw.f13621s;
                boolean z = i3 == 2 || (i3 == 3 && i5 == 1);
                boolean z2 = i4 == 2 || (i4 == 3 && i6 == 1);
                k90 k90Var = c0964vw.f13594d.f11769e;
                boolean z3 = k90Var.f6654j;
                k90 k90Var2 = c0964vw.f13596e.f11769e;
                boolean z4 = k90Var2.f6654j;
                boolean z5 = z;
                if (z3 && z4) {
                    j70Var.m4396f(1, k90Var.f6651g, 1, k90Var2.f6651g, c0964vw);
                    c0964vw.f13588a = true;
                } else if (z3 && z2) {
                    m4396f(1, k90Var.f6651g, 2, k90Var2.f6651g, c0964vw);
                    jy2 jy2Var = c0964vw.f13596e;
                    if (i4 == 3) {
                        jy2Var.f11769e.f6688m = c0964vw.m8070i();
                    } else {
                        jy2Var.f11769e.mo4699d(c0964vw.m8070i());
                        c0964vw.f13588a = true;
                    }
                } else if (z4 && z5) {
                    m4396f(2, k90Var.f6651g, 1, k90Var2.f6651g, c0964vw);
                    n21 n21Var = c0964vw.f13594d;
                    if (i3 == 3) {
                        n21Var.f11769e.f6688m = c0964vw.m8074o();
                    } else {
                        n21Var.f11769e.mo4699d(c0964vw.m8074o());
                        c0964vw.f13588a = true;
                    }
                }
                if (c0964vw.f13588a && (c0495jh = c0964vw.f13596e.f6453l) != null) {
                    c0495jh.mo4699d(c0964vw.f13587Z);
                }
                j70Var = this;
            }
            i = i2;
        }
    }
}
