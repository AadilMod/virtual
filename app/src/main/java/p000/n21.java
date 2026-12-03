package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n21 extends s13 {

    /* JADX INFO: renamed from: k */
    public static final int[] f8146k = new int[2];

    /* JADX INFO: renamed from: m */
    public static void m5512m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0268  */
    /* JADX WARN: Code duplicated, block: B:118:0x0278  */
    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // p000.h70
    /* JADX INFO: renamed from: a */
    public final void mo7a(h70 h70Var) {
        float f;
        int iM7159g;
        int i;
        int iM7159g2;
        float f2;
        float f3;
        float f4;
        int i2;
        if (li2.m5079t(this.f11774j) == 3) {
            C0964vw c0964vw = this.f11766b;
            m7160l(c0964vw.f13569H, c0964vw.f13571J, 0);
            return;
        }
        k90 k90Var = this.f11769e;
        boolean z = k90Var.f6654j;
        k70 k70Var = this.f11772h;
        k70 k70Var2 = this.f11773i;
        if (z || this.f11768d != 3) {
            f = 0.5f;
        } else {
            C0964vw c0964vw2 = this.f11766b;
            int i3 = c0964vw2.f13620r;
            if (i3 == 2) {
                f = 0.5f;
                C0964vw c0964vw3 = c0964vw2.f13580S;
                if (c0964vw3 != null) {
                    k90 k90Var2 = c0964vw3.f13594d.f11769e;
                    if (k90Var2.f6654j) {
                        k90Var.mo4699d((int) ((k90Var2.f6651g * c0964vw2.f13625w) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                int i4 = c0964vw2.f13621s;
                if (i4 == 0 || i4 == 3) {
                    jy2 jy2Var = c0964vw2.f13596e;
                    k70 k70Var3 = jy2Var.f11772h;
                    k70 k70Var4 = jy2Var.f11773i;
                    boolean z2 = c0964vw2.f13569H.f5256f != null;
                    boolean z3 = c0964vw2.f13570I.f5256f != null;
                    boolean z4 = c0964vw2.f13571J.f5256f != null;
                    boolean z5 = c0964vw2.f13572K.f5256f != null;
                    f = 0.5f;
                    int i5 = c0964vw2.f13584W;
                    if (z2 && z3 && z4 && z5) {
                        float f5 = c0964vw2.f13583V;
                        boolean z6 = k70Var3.f6654j;
                        ArrayList arrayList = k70Var3.f6656l;
                        int[] iArr = f8146k;
                        if (z6 && k70Var4.f6654j) {
                            if (k70Var.f6647c && k70Var2.f6647c) {
                                m5512m(iArr, ((k70) k70Var.f6656l.get(0)).f6651g + k70Var.f6650f, ((k70) k70Var2.f6656l.get(0)).f6651g - k70Var2.f6650f, k70Var3.f6651g + k70Var3.f6650f, k70Var4.f6651g - k70Var4.f6650f, f5, i5);
                                k90Var.mo4699d(iArr[0]);
                                this.f11766b.f13596e.f11769e.mo4699d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (k70Var.f6654j && k70Var2.f6654j) {
                            if (!k70Var3.f6647c || !k70Var4.f6647c) {
                                return;
                            }
                            m5512m(iArr, k70Var.f6651g + k70Var.f6650f, k70Var2.f6651g - k70Var2.f6650f, ((k70) arrayList.get(0)).f6651g + k70Var3.f6650f, ((k70) k70Var4.f6656l.get(0)).f6651g - k70Var4.f6650f, f5, i5);
                            k90Var.mo4699d(iArr[0]);
                            this.f11766b.f13596e.f11769e.mo4699d(iArr[1]);
                        }
                        if (!k70Var.f6647c || !k70Var2.f6647c || !k70Var3.f6647c || !k70Var4.f6647c) {
                            return;
                        }
                        m5512m(iArr, ((k70) k70Var.f6656l.get(0)).f6651g + k70Var.f6650f, ((k70) k70Var2.f6656l.get(0)).f6651g - k70Var2.f6650f, ((k70) arrayList.get(0)).f6651g + k70Var3.f6650f, ((k70) k70Var4.f6656l.get(0)).f6651g - k70Var4.f6650f, f5, i5);
                        k90Var.mo4699d(iArr[0]);
                        this.f11766b.f13596e.f11769e.mo4699d(iArr[1]);
                    } else if (z2 && z4) {
                        if (!k70Var.f6647c || !k70Var2.f6647c) {
                            return;
                        }
                        float f6 = c0964vw2.f13583V;
                        int i6 = ((k70) k70Var.f6656l.get(0)).f6651g + k70Var.f6650f;
                        int i7 = ((k70) k70Var2.f6656l.get(0)).f6651g - k70Var2.f6650f;
                        if (i5 == -1 || i5 == 0) {
                            int iM7159g3 = m7159g(i7 - i6, 0);
                            int i8 = (int) ((iM7159g3 * f6) + 0.5f);
                            int iM7159g4 = m7159g(i8, 1);
                            if (i8 != iM7159g4) {
                                iM7159g3 = (int) ((iM7159g4 / f6) + 0.5f);
                            }
                            k90Var.mo4699d(iM7159g3);
                            this.f11766b.f13596e.f11769e.mo4699d(iM7159g4);
                        } else if (i5 == 1) {
                            int iM7159g5 = m7159g(i7 - i6, 0);
                            int i9 = (int) ((iM7159g5 / f6) + 0.5f);
                            int iM7159g6 = m7159g(i9, 1);
                            if (i9 != iM7159g6) {
                                iM7159g5 = (int) ((iM7159g6 * f6) + 0.5f);
                            }
                            k90Var.mo4699d(iM7159g5);
                            this.f11766b.f13596e.f11769e.mo4699d(iM7159g6);
                        }
                    } else if (z3 && z5) {
                        if (!k70Var3.f6647c || !k70Var4.f6647c) {
                            return;
                        }
                        float f7 = c0964vw2.f13583V;
                        int i10 = ((k70) k70Var3.f6656l.get(0)).f6651g + k70Var3.f6650f;
                        int i11 = ((k70) k70Var4.f6656l.get(0)).f6651g - k70Var4.f6650f;
                        if (i5 == -1) {
                            iM7159g = m7159g(i11 - i10, 1);
                            i = (int) ((iM7159g / f7) + 0.5f);
                            iM7159g2 = m7159g(i, 0);
                            if (i != iM7159g2) {
                                iM7159g = (int) ((iM7159g2 * f7) + 0.5f);
                            }
                            k90Var.mo4699d(iM7159g2);
                            this.f11766b.f13596e.f11769e.mo4699d(iM7159g);
                        } else if (i5 == 0) {
                            int iM7159g7 = m7159g(i11 - i10, 1);
                            int i12 = (int) ((iM7159g7 * f7) + 0.5f);
                            int iM7159g8 = m7159g(i12, 0);
                            if (i12 != iM7159g8) {
                                iM7159g7 = (int) ((iM7159g8 / f7) + 0.5f);
                            }
                            k90Var.mo4699d(iM7159g8);
                            this.f11766b.f13596e.f11769e.mo4699d(iM7159g7);
                        } else if (i5 == 1) {
                            iM7159g = m7159g(i11 - i10, 1);
                            i = (int) ((iM7159g / f7) + 0.5f);
                            iM7159g2 = m7159g(i, 0);
                            if (i != iM7159g2) {
                                iM7159g = (int) ((iM7159g2 * f7) + 0.5f);
                            }
                            k90Var.mo4699d(iM7159g2);
                            this.f11766b.f13596e.f11769e.mo4699d(iM7159g);
                        }
                    }
                } else {
                    int i13 = c0964vw2.f13584W;
                    if (i13 != -1) {
                        if (i13 == 0) {
                            f4 = c0964vw2.f13596e.f11769e.f6651g / c0964vw2.f13583V;
                            i2 = (int) (f4 + 0.5f);
                        } else if (i13 != 1) {
                            i2 = 0;
                        } else {
                            f2 = c0964vw2.f13596e.f11769e.f6651g;
                            f3 = c0964vw2.f13583V;
                        }
                        k90Var.mo4699d(i2);
                        f = 0.5f;
                    } else {
                        f2 = c0964vw2.f13596e.f11769e.f6651g;
                        f3 = c0964vw2.f13583V;
                    }
                    f4 = f2 * f3;
                    i2 = (int) (f4 + 0.5f);
                    k90Var.mo4699d(i2);
                    f = 0.5f;
                }
            } else {
                f = 0.5f;
            }
        }
        boolean z7 = k70Var.f6647c;
        ArrayList arrayList2 = k70Var.f6656l;
        if (z7) {
            boolean z8 = k70Var2.f6647c;
            ArrayList arrayList3 = k70Var2.f6656l;
            if (z8) {
                if (k70Var.f6654j && k70Var2.f6654j && k90Var.f6654j) {
                    return;
                }
                if (!k90Var.f6654j && this.f11768d == 3) {
                    C0964vw c0964vw4 = this.f11766b;
                    if (c0964vw4.f13620r == 0 && !c0964vw4.m8081v()) {
                        k70 k70Var5 = (k70) arrayList2.get(0);
                        k70 k70Var6 = (k70) arrayList3.get(0);
                        int i14 = k70Var5.f6651g + k70Var.f6650f;
                        int i15 = k70Var6.f6651g + k70Var2.f6650f;
                        k70Var.mo4699d(i14);
                        k70Var2.mo4699d(i15);
                        k90Var.mo4699d(i15 - i14);
                        return;
                    }
                }
                if (!k90Var.f6654j && this.f11768d == 3 && this.f11765a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int iMin = Math.min((((k70) arrayList3.get(0)).f6651g + k70Var2.f6650f) - (((k70) arrayList2.get(0)).f6651g + k70Var.f6650f), k90Var.f6688m);
                    C0964vw c0964vw5 = this.f11766b;
                    int i16 = c0964vw5.f13624v;
                    int iMax = Math.max(c0964vw5.f13623u, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    k90Var.mo4699d(iMax);
                }
                if (k90Var.f6654j) {
                    k70 k70Var7 = (k70) arrayList2.get(0);
                    k70 k70Var8 = (k70) arrayList3.get(0);
                    int i17 = k70Var7.f6651g;
                    int i18 = k70Var.f6650f + i17;
                    int i19 = k70Var8.f6651g;
                    int i20 = k70Var2.f6650f + i19;
                    float f8 = this.f11766b.f13593c0;
                    if (k70Var7 == k70Var8) {
                        f8 = f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    k70Var.mo4699d((int) ((((i19 - i17) - k90Var.f6651g) * f8) + i17 + f));
                    k70Var2.mo4699d(k70Var.f6651g + k90Var.f6651g);
                }
            }
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: d */
    public final void mo8d() {
        C0964vw c0964vw;
        C0964vw c0964vw2;
        int i;
        C0964vw c0964vw3;
        C0964vw c0964vw4;
        int i2;
        C0964vw c0964vw5 = this.f11766b;
        boolean z = c0964vw5.f13588a;
        k90 k90Var = this.f11769e;
        if (z) {
            k90Var.mo4699d(c0964vw5.m8074o());
        }
        boolean z2 = k90Var.f6654j;
        ArrayList arrayList = k90Var.f6655k;
        ArrayList arrayList2 = k90Var.f6656l;
        k70 k70Var = this.f11773i;
        k70 k70Var2 = this.f11772h;
        if (!z2) {
            C0964vw c0964vw6 = this.f11766b;
            int i3 = c0964vw6.f13617o0[0];
            this.f11768d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (c0964vw4 = c0964vw6.f13580S) != null && ((i2 = c0964vw4.f13617o0[0]) == 1 || i2 == 4)) {
                    int iM8074o = (c0964vw4.m8074o() - this.f11766b.f13569H.m3895d()) - this.f11766b.f13571J.m3895d();
                    s13.m7155b(k70Var2, c0964vw4.f13594d.f11772h, this.f11766b.f13569H.m3895d());
                    s13.m7155b(k70Var, c0964vw4.f13594d.f11773i, -this.f11766b.f13571J.m3895d());
                    k90Var.mo4699d(iM8074o);
                    return;
                }
                if (i3 == 1) {
                    k90Var.mo4699d(c0964vw6.m8074o());
                }
            }
        } else if (this.f11768d == 4 && (c0964vw2 = (c0964vw = this.f11766b).f13580S) != null && ((i = c0964vw2.f13617o0[0]) == 1 || i == 4)) {
            s13.m7155b(k70Var2, c0964vw2.f13594d.f11772h, c0964vw.f13569H.m3895d());
            s13.m7155b(k70Var, c0964vw2.f13594d.f11773i, -this.f11766b.f13571J.m3895d());
            return;
        }
        if (k90Var.f6654j) {
            C0964vw c0964vw7 = this.f11766b;
            if (c0964vw7.f13588a) {
                C0438hw[] c0438hwArr = c0964vw7.f13577P;
                C0438hw c0438hw = c0438hwArr[0];
                C0438hw c0438hw2 = c0438hw.f5256f;
                if (c0438hw2 != null && c0438hwArr[1].f5256f != null) {
                    boolean zM8081v = c0964vw7.m8081v();
                    C0964vw c0964vw8 = this.f11766b;
                    if (zM8081v) {
                        k70Var2.f6650f = c0964vw8.f13577P[0].m3895d();
                        k70Var.f6650f = -this.f11766b.f13577P[1].m3895d();
                        return;
                    }
                    k70 k70VarM7156h = s13.m7156h(c0964vw8.f13577P[0]);
                    if (k70VarM7156h != null) {
                        s13.m7155b(k70Var2, k70VarM7156h, this.f11766b.f13577P[0].m3895d());
                    }
                    k70 k70VarM7156h2 = s13.m7156h(this.f11766b.f13577P[1]);
                    if (k70VarM7156h2 != null) {
                        s13.m7155b(k70Var, k70VarM7156h2, -this.f11766b.f13577P[1].m3895d());
                    }
                    k70Var2.f6646b = true;
                    k70Var.f6646b = true;
                    return;
                }
                if (c0438hw2 != null) {
                    k70 k70VarM7156h3 = s13.m7156h(c0438hw);
                    if (k70VarM7156h3 != null) {
                        s13.m7155b(k70Var2, k70VarM7156h3, this.f11766b.f13577P[0].m3895d());
                        s13.m7155b(k70Var, k70Var2, k90Var.f6651g);
                        return;
                    }
                    return;
                }
                C0438hw c0438hw3 = c0438hwArr[1];
                if (c0438hw3.f5256f != null) {
                    k70 k70VarM7156h4 = s13.m7156h(c0438hw3);
                    if (k70VarM7156h4 != null) {
                        s13.m7155b(k70Var, k70VarM7156h4, -this.f11766b.f13577P[1].m3895d());
                        s13.m7155b(k70Var2, k70Var, -k90Var.f6651g);
                        return;
                    }
                    return;
                }
                if ((c0964vw7 instanceof C0385gg) || c0964vw7.f13580S == null || c0964vw7.mo8068g(7).f5256f != null) {
                    return;
                }
                C0964vw c0964vw9 = this.f11766b;
                s13.m7155b(k70Var2, c0964vw9.f13580S.f13594d.f11772h, c0964vw9.m8075p());
                s13.m7155b(k70Var, k70Var2, k90Var.f6651g);
                return;
            }
        }
        if (this.f11768d == 3) {
            C0964vw c0964vw10 = this.f11766b;
            int i4 = c0964vw10.f13620r;
            if (i4 == 2) {
                C0964vw c0964vw11 = c0964vw10.f13580S;
                if (c0964vw11 != null) {
                    k90 k90Var2 = c0964vw11.f13596e.f11769e;
                    arrayList2.add(k90Var2);
                    k90Var2.f6655k.add(k90Var);
                    k90Var.f6646b = true;
                    arrayList.add(k70Var2);
                    arrayList.add(k70Var);
                }
            } else if (i4 == 3) {
                if (c0964vw10.f13621s == 3) {
                    k70Var2.f6645a = this;
                    k70Var.f6645a = this;
                    jy2 jy2Var = c0964vw10.f13596e;
                    jy2Var.f11772h.f6645a = this;
                    jy2Var.f11773i.f6645a = this;
                    k90Var.f6645a = this;
                    if (c0964vw10.m8082w()) {
                        arrayList2.add(this.f11766b.f13596e.f11769e);
                        this.f11766b.f13596e.f11769e.f6655k.add(k90Var);
                        jy2 jy2Var2 = this.f11766b.f13596e;
                        jy2Var2.f11769e.f6645a = this;
                        arrayList2.add(jy2Var2.f11772h);
                        arrayList2.add(this.f11766b.f13596e.f11773i);
                        this.f11766b.f13596e.f11772h.f6655k.add(k90Var);
                        this.f11766b.f13596e.f11773i.f6655k.add(k90Var);
                    } else {
                        boolean zM8081v2 = this.f11766b.m8081v();
                        C0964vw c0964vw12 = this.f11766b;
                        if (zM8081v2) {
                            c0964vw12.f13596e.f11769e.f6656l.add(k90Var);
                            arrayList.add(this.f11766b.f13596e.f11769e);
                        } else {
                            c0964vw12.f13596e.f11769e.f6656l.add(k90Var);
                        }
                    }
                } else {
                    k90 k90Var3 = c0964vw10.f13596e.f11769e;
                    arrayList2.add(k90Var3);
                    k90Var3.f6655k.add(k90Var);
                    this.f11766b.f13596e.f11772h.f6655k.add(k90Var);
                    this.f11766b.f13596e.f11773i.f6655k.add(k90Var);
                    k90Var.f6646b = true;
                    arrayList.add(k70Var2);
                    arrayList.add(k70Var);
                    k70Var2.f6656l.add(k90Var);
                    k70Var.f6656l.add(k90Var);
                }
            }
        }
        C0964vw c0964vw13 = this.f11766b;
        C0438hw[] c0438hwArr2 = c0964vw13.f13577P;
        C0438hw c0438hw4 = c0438hwArr2[0];
        C0438hw c0438hw5 = c0438hw4.f5256f;
        if (c0438hw5 != null && c0438hwArr2[1].f5256f != null) {
            boolean zM8081v3 = c0964vw13.m8081v();
            C0964vw c0964vw14 = this.f11766b;
            if (zM8081v3) {
                k70Var2.f6650f = c0964vw14.f13577P[0].m3895d();
                k70Var.f6650f = -this.f11766b.f13577P[1].m3895d();
                return;
            }
            k70 k70VarM7156h5 = s13.m7156h(c0964vw14.f13577P[0]);
            k70 k70VarM7156h6 = s13.m7156h(this.f11766b.f13577P[1]);
            if (k70VarM7156h5 != null) {
                k70VarM7156h5.m4697b(this);
            }
            if (k70VarM7156h6 != null) {
                k70VarM7156h6.m4697b(this);
            }
            this.f11774j = 4;
            return;
        }
        if (c0438hw5 != null) {
            k70 k70VarM7156h7 = s13.m7156h(c0438hw4);
            if (k70VarM7156h7 != null) {
                s13.m7155b(k70Var2, k70VarM7156h7, this.f11766b.f13577P[0].m3895d());
                m7158c(k70Var, k70Var2, 1, k90Var);
                return;
            }
            return;
        }
        C0438hw c0438hw6 = c0438hwArr2[1];
        if (c0438hw6.f5256f != null) {
            k70 k70VarM7156h8 = s13.m7156h(c0438hw6);
            if (k70VarM7156h8 != null) {
                s13.m7155b(k70Var, k70VarM7156h8, -this.f11766b.f13577P[1].m3895d());
                m7158c(k70Var2, k70Var, -1, k90Var);
                return;
            }
            return;
        }
        if ((c0964vw13 instanceof C0385gg) || (c0964vw3 = c0964vw13.f13580S) == null) {
            return;
        }
        s13.m7155b(k70Var2, c0964vw3.f13594d.f11772h, c0964vw13.m8075p());
        m7158c(k70Var, k70Var2, 1, k90Var);
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: e */
    public final void mo9e() {
        k70 k70Var = this.f11772h;
        if (k70Var.f6654j) {
            this.f11766b.f13585X = k70Var.f6651g;
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: f */
    public final void mo10f() {
        this.f11767c = null;
        this.f11772h.m4698c();
        this.f11773i.m4698c();
        this.f11769e.m4698c();
        this.f11771g = false;
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: k */
    public final boolean mo11k() {
        return this.f11768d != 3 || this.f11766b.f13620r == 0;
    }

    /* JADX INFO: renamed from: n */
    public final void m5513n() {
        this.f11771g = false;
        k70 k70Var = this.f11772h;
        k70Var.m4698c();
        k70Var.f6654j = false;
        k70 k70Var2 = this.f11773i;
        k70Var2.m4698c();
        k70Var2.f6654j = false;
        this.f11769e.f6654j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f11766b.f13601g0;
    }
}
