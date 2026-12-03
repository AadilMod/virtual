package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: bn */
/* JADX INFO: loaded from: classes.dex */
public final class C0076bn extends s13 {

    /* JADX INFO: renamed from: k */
    public final ArrayList f1350k;

    /* JADX INFO: renamed from: l */
    public int f1351l;

    public C0076bn(C0964vw c0964vw, int i) {
        C0964vw c0964vw2;
        super(c0964vw);
        ArrayList arrayList = new ArrayList();
        this.f1350k = arrayList;
        this.f11770f = i;
        C0964vw c0964vw3 = this.f11766b;
        C0964vw c0964vwM8072k = c0964vw3.m8072k(i);
        while (true) {
            c0964vw2 = c0964vw3;
            c0964vw3 = c0964vwM8072k;
            if (c0964vw3 == null) {
                break;
            } else {
                c0964vwM8072k = c0964vw3.m8072k(this.f11770f);
            }
        }
        this.f11766b = c0964vw2;
        int i2 = this.f11770f;
        arrayList.add(i2 == 0 ? c0964vw2.f13594d : i2 == 1 ? c0964vw2.f13596e : null);
        C0964vw c0964vwM8071j = c0964vw2.m8071j(this.f11770f);
        while (c0964vwM8071j != null) {
            int i3 = this.f11770f;
            arrayList.add(i3 == 0 ? c0964vwM8071j.f13594d : i3 == 1 ? c0964vwM8071j.f13596e : null);
            c0964vwM8071j = c0964vwM8071j.m8071j(this.f11770f);
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            s13 s13Var = (s13) obj;
            int i5 = this.f11770f;
            if (i5 == 0) {
                s13Var.f11766b.f13590b = this;
            } else if (i5 == 1) {
                s13Var.f11766b.f13592c = this;
            }
        }
        if (this.f11770f == 0 && ((C1001ww) this.f11766b.f13580S).f14129u0 && arrayList.size() > 1) {
            this.f11766b = ((s13) arrayList.get(arrayList.size() - 1)).f11766b;
        }
        int i6 = this.f11770f;
        C0964vw c0964vw4 = this.f11766b;
        this.f1351l = i6 == 0 ? c0964vw4.f13603h0 : c0964vw4.f13605i0;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00e8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0 A[ADDED_TO_REGION] */
    @Override // p000.h70
    /* JADX INFO: renamed from: a */
    public final void mo7a(h70 h70Var) {
        int i;
        int i2;
        boolean z;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f3;
        k70 k70Var = this.f11772h;
        if (k70Var.f6654j) {
            k70 k70Var2 = this.f11773i;
            if (k70Var2.f6654j) {
                C0964vw c0964vw = this.f11766b.f13580S;
                boolean z2 = c0964vw instanceof C1001ww ? ((C1001ww) c0964vw).f14129u0 : false;
                int i13 = k70Var2.f6651g - k70Var.f6651g;
                ArrayList arrayList = this.f1350k;
                int size = arrayList.size();
                int i14 = 0;
                while (true) {
                    i = -1;
                    i2 = 8;
                    if (i14 >= size) {
                        i14 = -1;
                        break;
                    } else if (((s13) arrayList.get(i14)).f11766b.f13599f0 != 8) {
                        break;
                    } else {
                        i14++;
                    }
                }
                int i15 = size - 1;
                for (int i16 = i15; i16 >= 0; i16--) {
                    if (((s13) arrayList.get(i16)).f11766b.f13599f0 != 8) {
                        i = i16;
                        break;
                    }
                }
                int i17 = 0;
                while (true) {
                    if (i17 >= 2) {
                        z = z2;
                        f = 0.0f;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        break;
                    }
                    f = 0.0f;
                    int i18 = 0;
                    i5 = 0;
                    int i19 = 0;
                    int i20 = 0;
                    while (i18 < size) {
                        s13 s13Var = (s13) arrayList.get(i18);
                        C0964vw c0964vw2 = s13Var.f11766b;
                        boolean z3 = z2;
                        if (c0964vw2.f13599f0 == i2) {
                            i11 = i17;
                        } else {
                            i20++;
                            if (i18 > 0 && i18 >= i14) {
                                i5 += s13Var.f11772h.f6650f;
                            }
                            k90 k90Var = s13Var.f11769e;
                            int i21 = k90Var.f6651g;
                            i11 = i17;
                            boolean z4 = s13Var.f11768d != 3;
                            if (z4) {
                                int i22 = this.f11770f;
                                if (i22 == 0 && !c0964vw2.f13594d.f11769e.f6654j) {
                                    return;
                                }
                                if (i22 == 1 && !c0964vw2.f13596e.f11769e.f6654j) {
                                    return;
                                }
                            } else {
                                if (s13Var.f11765a == 1 && i11 == 0) {
                                    i12 = k90Var.f6688m;
                                    i19++;
                                } else {
                                    if (k90Var.f6654j) {
                                        i12 = i21;
                                    }
                                    if (z4) {
                                        i5 += i12;
                                    } else {
                                        i19++;
                                        f3 = c0964vw2.f13607j0[this.f11770f];
                                        if (f3 >= 0.0f) {
                                            f += f3;
                                        }
                                    }
                                    if (i18 >= i15 && i18 < i) {
                                        i5 += -s13Var.f11773i.f6650f;
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                    i19++;
                                    f3 = c0964vw2.f13607j0[this.f11770f];
                                    if (f3 >= 0.0f) {
                                        f += f3;
                                    }
                                } else {
                                    i5 += i12;
                                }
                                if (i18 >= i15) {
                                }
                            }
                            i12 = i21;
                            if (z4) {
                                i19++;
                                f3 = c0964vw2.f13607j0[this.f11770f];
                                if (f3 >= 0.0f) {
                                    f += f3;
                                }
                            } else {
                                i5 += i12;
                            }
                            if (i18 >= i15) {
                            }
                        }
                        i18++;
                        z2 = z3;
                        i17 = i11;
                        i2 = 8;
                    }
                    z = z2;
                    int i23 = i17;
                    if (i5 < i13 || i19 == 0) {
                        i3 = i19;
                        i4 = i20;
                        break;
                    } else {
                        i17 = i23 + 1;
                        z2 = z;
                        i2 = 8;
                    }
                }
                int i24 = k70Var.f6651g;
                if (z) {
                    i24 = k70Var2.f6651g;
                }
                float f4 = 0.5f;
                if (i5 > i13) {
                    i24 = z ? i24 + ((int) (((i5 - i13) / 2.0f) + 0.5f)) : i24 - ((int) (((i5 - i13) / 2.0f) + 0.5f));
                }
                if (i3 > 0) {
                    float f5 = i13 - i5;
                    int i25 = (int) ((f5 / i3) + 0.5f);
                    int i26 = 0;
                    int i27 = 0;
                    while (i26 < size) {
                        float f6 = f4;
                        s13 s13Var2 = (s13) arrayList.get(i26);
                        int i28 = i24;
                        C0964vw c0964vw3 = s13Var2.f11766b;
                        int i29 = i3;
                        k90 k90Var2 = s13Var2.f11769e;
                        float f7 = f5;
                        int i30 = i25;
                        if (c0964vw3.f13599f0 != 8 && s13Var2.f11768d == 3 && !k90Var2.f6654j) {
                            int i31 = f > 0.0f ? (int) (((c0964vw3.f13607j0[this.f11770f] * f7) / f) + f6) : i30;
                            if (this.f11770f == 0) {
                                i9 = c0964vw3.f13624v;
                                i10 = c0964vw3.f13623u;
                            } else {
                                i9 = c0964vw3.f13627y;
                                i10 = c0964vw3.f13626x;
                            }
                            int iMax = Math.max(i10, s13Var2.f11765a == 1 ? Math.min(i31, k90Var2.f6688m) : i31);
                            if (i9 > 0) {
                                iMax = Math.min(i9, iMax);
                            }
                            if (iMax != i31) {
                                i27++;
                                i31 = iMax;
                            }
                            k90Var2.mo4699d(i31);
                        }
                        i26++;
                        i24 = i28;
                        f4 = f6;
                        i3 = i29;
                        f5 = f7;
                        i25 = i30;
                    }
                    i6 = i24;
                    f2 = f4;
                    int i32 = i3;
                    if (i27 > 0) {
                        i3 = i32 - i27;
                        i5 = 0;
                        for (int i33 = 0; i33 < size; i33++) {
                            s13 s13Var3 = (s13) arrayList.get(i33);
                            if (s13Var3.f11766b.f13599f0 != 8) {
                                if (i33 > 0 && i33 >= i14) {
                                    i5 += s13Var3.f11772h.f6650f;
                                }
                                i5 += s13Var3.f11769e.f6651g;
                                if (i33 < i15 && i33 < i) {
                                    i5 += -s13Var3.f11773i.f6650f;
                                }
                            }
                        }
                    } else {
                        i3 = i32;
                    }
                    i8 = 2;
                    if (this.f1351l == 2 && i27 == 0) {
                        i7 = 0;
                        this.f1351l = 0;
                    } else {
                        i7 = 0;
                    }
                } else {
                    i6 = i24;
                    f2 = 0.5f;
                    i7 = 0;
                    i8 = 2;
                }
                if (i5 > i13) {
                    this.f1351l = i8;
                }
                if (i4 > 0 && i3 == 0 && i14 == i) {
                    this.f1351l = i8;
                }
                int i34 = this.f1351l;
                if (i34 == 1) {
                    int i35 = i4 > 1 ? (i13 - i5) / (i4 - 1) : i4 == 1 ? (i13 - i5) / 2 : i7;
                    if (i3 > 0) {
                        i35 = i7;
                    }
                    int i36 = i6;
                    for (int i37 = i7; i37 < size; i37++) {
                        s13 s13Var4 = (s13) arrayList.get(z ? size - (i37 + 1) : i37);
                        C0964vw c0964vw4 = s13Var4.f11766b;
                        k70 k70Var3 = s13Var4.f11773i;
                        k70 k70Var4 = s13Var4.f11772h;
                        if (c0964vw4.f13599f0 == 8) {
                            k70Var4.mo4699d(i36);
                            k70Var3.mo4699d(i36);
                        } else {
                            if (i37 > 0) {
                                i36 = z ? i36 - i35 : i36 + i35;
                            }
                            if (i37 > 0 && i37 >= i14) {
                                i36 = z ? i36 - k70Var4.f6650f : i36 + k70Var4.f6650f;
                            }
                            if (z) {
                                k70Var3.mo4699d(i36);
                            } else {
                                k70Var4.mo4699d(i36);
                            }
                            k90 k90Var3 = s13Var4.f11769e;
                            int i38 = k90Var3.f6651g;
                            if (s13Var4.f11768d == 3 && s13Var4.f11765a == 1) {
                                i38 = k90Var3.f6688m;
                            }
                            i36 = z ? i36 - i38 : i36 + i38;
                            if (z) {
                                k70Var4.mo4699d(i36);
                            } else {
                                k70Var3.mo4699d(i36);
                            }
                            s13Var4.f11771g = true;
                            if (i37 < i15 && i37 < i) {
                                i36 = z ? i36 - (-k70Var3.f6650f) : i36 + (-k70Var3.f6650f);
                            }
                        }
                    }
                    return;
                }
                if (i34 == 0) {
                    int i39 = (i13 - i5) / (i4 + 1);
                    if (i3 > 0) {
                        i39 = i7;
                    }
                    int i40 = i6;
                    for (int i41 = i7; i41 < size; i41++) {
                        s13 s13Var5 = (s13) arrayList.get(z ? size - (i41 + 1) : i41);
                        C0964vw c0964vw5 = s13Var5.f11766b;
                        k70 k70Var5 = s13Var5.f11773i;
                        k70 k70Var6 = s13Var5.f11772h;
                        if (c0964vw5.f13599f0 == 8) {
                            k70Var6.mo4699d(i40);
                            k70Var5.mo4699d(i40);
                        } else {
                            int i42 = z ? i40 - i39 : i40 + i39;
                            if (i41 > 0 && i41 >= i14) {
                                i42 = z ? i42 - k70Var6.f6650f : i42 + k70Var6.f6650f;
                            }
                            if (z) {
                                k70Var5.mo4699d(i42);
                            } else {
                                k70Var6.mo4699d(i42);
                            }
                            k90 k90Var4 = s13Var5.f11769e;
                            int iMin = k90Var4.f6651g;
                            if (s13Var5.f11768d == 3 && s13Var5.f11765a == 1) {
                                iMin = Math.min(iMin, k90Var4.f6688m);
                            }
                            i40 = z ? i42 - iMin : i42 + iMin;
                            if (z) {
                                k70Var6.mo4699d(i40);
                            } else {
                                k70Var5.mo4699d(i40);
                            }
                            if (i41 < i15 && i41 < i) {
                                i40 = z ? i40 - (-k70Var5.f6650f) : i40 + (-k70Var5.f6650f);
                            }
                        }
                    }
                    return;
                }
                if (i34 == 2) {
                    int i43 = this.f11770f;
                    C0964vw c0964vw6 = this.f11766b;
                    float f8 = i43 == 0 ? c0964vw6.f13593c0 : c0964vw6.f13595d0;
                    if (z) {
                        f8 = 1.0f - f8;
                    }
                    int i44 = (int) (((i13 - i5) * f8) + f2);
                    if (i44 < 0 || i3 > 0) {
                        i44 = i7;
                    }
                    int i45 = z ? i6 - i44 : i6 + i44;
                    for (int i46 = i7; i46 < size; i46++) {
                        s13 s13Var6 = (s13) arrayList.get(z ? size - (i46 + 1) : i46);
                        C0964vw c0964vw7 = s13Var6.f11766b;
                        k70 k70Var7 = s13Var6.f11773i;
                        k70 k70Var8 = s13Var6.f11772h;
                        if (c0964vw7.f13599f0 == 8) {
                            k70Var8.mo4699d(i45);
                            k70Var7.mo4699d(i45);
                        } else {
                            if (i46 > 0 && i46 >= i14) {
                                i45 = z ? i45 - k70Var8.f6650f : i45 + k70Var8.f6650f;
                            }
                            if (z) {
                                k70Var7.mo4699d(i45);
                            } else {
                                k70Var8.mo4699d(i45);
                            }
                            k90 k90Var5 = s13Var6.f11769e;
                            int i47 = k90Var5.f6651g;
                            if (s13Var6.f11768d == 3 && s13Var6.f11765a == 1) {
                                i47 = k90Var5.f6688m;
                            }
                            i45 = z ? i45 - i47 : i45 + i47;
                            if (z) {
                                k70Var8.mo4699d(i45);
                            } else {
                                k70Var7.mo4699d(i45);
                            }
                            if (i46 < i15 && i46 < i) {
                                i45 = z ? i45 - (-k70Var7.f6650f) : i45 + (-k70Var7.f6650f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: d */
    public final void mo8d() {
        ArrayList arrayList = this.f1350k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s13) obj).mo8d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        C0964vw c0964vw = ((s13) arrayList.get(0)).f11766b;
        C0964vw c0964vw2 = ((s13) arrayList.get(size2 - 1)).f11766b;
        int i2 = this.f11770f;
        k70 k70Var = this.f11773i;
        k70 k70Var2 = this.f11772h;
        if (i2 == 0) {
            C0438hw c0438hw = c0964vw.f13569H;
            C0438hw c0438hw2 = c0964vw2.f13571J;
            k70 k70VarM7157i = s13.m7157i(c0438hw, 0);
            int iM3895d = c0438hw.m3895d();
            C0964vw c0964vwM1110m = m1110m();
            if (c0964vwM1110m != null) {
                iM3895d = c0964vwM1110m.f13569H.m3895d();
            }
            if (k70VarM7157i != null) {
                s13.m7155b(k70Var2, k70VarM7157i, iM3895d);
            }
            k70 k70VarM7157i2 = s13.m7157i(c0438hw2, 0);
            int iM3895d2 = c0438hw2.m3895d();
            C0964vw c0964vwM1111n = m1111n();
            if (c0964vwM1111n != null) {
                iM3895d2 = c0964vwM1111n.f13571J.m3895d();
            }
            if (k70VarM7157i2 != null) {
                s13.m7155b(k70Var, k70VarM7157i2, -iM3895d2);
            }
        } else {
            C0438hw c0438hw3 = c0964vw.f13570I;
            C0438hw c0438hw4 = c0964vw2.f13572K;
            k70 k70VarM7157i3 = s13.m7157i(c0438hw3, 1);
            int iM3895d3 = c0438hw3.m3895d();
            C0964vw c0964vwM1110m2 = m1110m();
            if (c0964vwM1110m2 != null) {
                iM3895d3 = c0964vwM1110m2.f13570I.m3895d();
            }
            if (k70VarM7157i3 != null) {
                s13.m7155b(k70Var2, k70VarM7157i3, iM3895d3);
            }
            k70 k70VarM7157i4 = s13.m7157i(c0438hw4, 1);
            int iM3895d4 = c0438hw4.m3895d();
            C0964vw c0964vwM1111n2 = m1111n();
            if (c0964vwM1111n2 != null) {
                iM3895d4 = c0964vwM1111n2.f13572K.m3895d();
            }
            if (k70VarM7157i4 != null) {
                s13.m7155b(k70Var, k70VarM7157i4, -iM3895d4);
            }
        }
        k70Var2.f6645a = this;
        k70Var.f6645a = this;
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: e */
    public final void mo9e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f1350k;
            if (i >= arrayList.size()) {
                return;
            }
            ((s13) arrayList.get(i)).mo9e();
            i++;
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: f */
    public final void mo10f() {
        this.f11767c = null;
        ArrayList arrayList = this.f1350k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s13) obj).mo10f();
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: j */
    public final long mo1109j() {
        ArrayList arrayList = this.f1350k;
        int size = arrayList.size();
        long jMo1109j = 0;
        for (int i = 0; i < size; i++) {
            s13 s13Var = (s13) arrayList.get(i);
            jMo1109j = ((long) s13Var.f11773i.f6650f) + s13Var.mo1109j() + jMo1109j + ((long) s13Var.f11772h.f6650f);
        }
        return jMo1109j;
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: k */
    public final boolean mo11k() {
        ArrayList arrayList = this.f1350k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((s13) arrayList.get(i)).mo11k()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final C0964vw m1110m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f1350k;
            if (i >= arrayList.size()) {
                return null;
            }
            C0964vw c0964vw = ((s13) arrayList.get(i)).f11766b;
            if (c0964vw.f13599f0 != 8) {
                return c0964vw;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: n */
    public final C0964vw m1111n() {
        ArrayList arrayList = this.f1350k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0964vw c0964vw = ((s13) arrayList.get(size)).f11766b;
            if (c0964vw.f13599f0 != 8) {
                return c0964vw;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f11770f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.f1350k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append("<");
            sb.append((s13) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
