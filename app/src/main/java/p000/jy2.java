package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class jy2 extends s13 {

    /* JADX INFO: renamed from: k */
    public k70 f6452k;

    /* JADX INFO: renamed from: l */
    public C0495jh f6453l;

    @Override // p000.h70
    /* JADX INFO: renamed from: a */
    public final void mo7a(h70 h70Var) {
        float f;
        float f2;
        float f3;
        int i;
        if (li2.m5079t(this.f11774j) == 3) {
            C0964vw c0964vw = this.f11766b;
            m7160l(c0964vw.f13570I, c0964vw.f13572K, 1);
            return;
        }
        k90 k90Var = this.f11769e;
        if (k90Var.f6647c && !k90Var.f6654j && this.f11768d == 3) {
            C0964vw c0964vw2 = this.f11766b;
            int i2 = c0964vw2.f13621s;
            if (i2 == 2) {
                C0964vw c0964vw3 = c0964vw2.f13580S;
                if (c0964vw3 != null) {
                    k90 k90Var2 = c0964vw3.f13596e.f11769e;
                    if (k90Var2.f6654j) {
                        k90Var.mo4699d((int) ((k90Var2.f6651g * c0964vw2.f13628z) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                k90 k90Var3 = c0964vw2.f13594d.f11769e;
                if (k90Var3.f6654j) {
                    int i3 = c0964vw2.f13584W;
                    if (i3 != -1) {
                        if (i3 == 0) {
                            f3 = k90Var3.f6651g * c0964vw2.f13583V;
                            i = (int) (f3 + 0.5f);
                        } else if (i3 != 1) {
                            i = 0;
                        } else {
                            f = k90Var3.f6651g;
                            f2 = c0964vw2.f13583V;
                        }
                        k90Var.mo4699d(i);
                    } else {
                        f = k90Var3.f6651g;
                        f2 = c0964vw2.f13583V;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    k90Var.mo4699d(i);
                }
            }
        }
        k70 k70Var = this.f11772h;
        boolean z = k70Var.f6647c;
        ArrayList arrayList = k70Var.f6656l;
        if (z) {
            k70 k70Var2 = this.f11773i;
            boolean z2 = k70Var2.f6647c;
            ArrayList arrayList2 = k70Var2.f6656l;
            if (z2) {
                if (k70Var.f6654j && k70Var2.f6654j && k90Var.f6654j) {
                    return;
                }
                if (!k90Var.f6654j && this.f11768d == 3) {
                    C0964vw c0964vw4 = this.f11766b;
                    if (c0964vw4.f13620r == 0 && !c0964vw4.m8082w()) {
                        k70 k70Var3 = (k70) arrayList.get(0);
                        k70 k70Var4 = (k70) arrayList2.get(0);
                        int i4 = k70Var3.f6651g + k70Var.f6650f;
                        int i5 = k70Var4.f6651g + k70Var2.f6650f;
                        k70Var.mo4699d(i4);
                        k70Var2.mo4699d(i5);
                        k90Var.mo4699d(i5 - i4);
                        return;
                    }
                }
                if (!k90Var.f6654j && this.f11768d == 3 && this.f11765a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    k70 k70Var5 = (k70) arrayList.get(0);
                    int i6 = (((k70) arrayList2.get(0)).f6651g + k70Var2.f6650f) - (k70Var5.f6651g + k70Var.f6650f);
                    int i7 = k90Var.f6688m;
                    if (i6 < i7) {
                        k90Var.mo4699d(i6);
                    } else {
                        k90Var.mo4699d(i7);
                    }
                }
                if (k90Var.f6654j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    k70 k70Var6 = (k70) arrayList.get(0);
                    k70 k70Var7 = (k70) arrayList2.get(0);
                    int i8 = k70Var6.f6651g;
                    int i9 = k70Var.f6650f + i8;
                    int i10 = k70Var7.f6651g;
                    int i11 = k70Var2.f6650f + i10;
                    float f4 = this.f11766b.f13595d0;
                    if (k70Var6 == k70Var7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    k70Var.mo4699d((int) ((((i10 - i8) - k90Var.f6651g) * f4) + i8 + 0.5f));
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
        C0964vw c0964vw3;
        C0964vw c0964vw4;
        k70 k70Var = this.f6452k;
        C0964vw c0964vw5 = this.f11766b;
        boolean z = c0964vw5.f13588a;
        k90 k90Var = this.f11769e;
        if (z) {
            k90Var.mo4699d(c0964vw5.m8070i());
        }
        boolean z2 = k90Var.f6654j;
        ArrayList arrayList = k90Var.f6655k;
        ArrayList arrayList2 = k90Var.f6656l;
        k70 k70Var2 = this.f11773i;
        k70 k70Var3 = this.f11772h;
        if (!z2) {
            C0964vw c0964vw6 = this.f11766b;
            this.f11768d = c0964vw6.f13617o0[1];
            if (c0964vw6.f13566E) {
                this.f6453l = new C0495jh(this);
            }
            int i = this.f11768d;
            if (i != 3) {
                if (i == 4 && (c0964vw4 = this.f11766b.f13580S) != null && c0964vw4.f13617o0[1] == 1) {
                    int iM8070i = (c0964vw4.m8070i() - this.f11766b.f13570I.m3895d()) - this.f11766b.f13572K.m3895d();
                    s13.m7155b(k70Var3, c0964vw4.f13596e.f11772h, this.f11766b.f13570I.m3895d());
                    s13.m7155b(k70Var2, c0964vw4.f13596e.f11773i, -this.f11766b.f13572K.m3895d());
                    k90Var.mo4699d(iM8070i);
                    return;
                }
                if (i == 1) {
                    k90Var.mo4699d(this.f11766b.m8070i());
                }
            }
        } else if (this.f11768d == 4 && (c0964vw2 = (c0964vw = this.f11766b).f13580S) != null && c0964vw2.f13617o0[1] == 1) {
            s13.m7155b(k70Var3, c0964vw2.f13596e.f11772h, c0964vw.f13570I.m3895d());
            s13.m7155b(k70Var2, c0964vw2.f13596e.f11773i, -this.f11766b.f13572K.m3895d());
            return;
        }
        boolean z3 = k90Var.f6654j;
        if (z3) {
            C0964vw c0964vw7 = this.f11766b;
            if (c0964vw7.f13588a) {
                C0438hw[] c0438hwArr = c0964vw7.f13577P;
                C0438hw c0438hw = c0438hwArr[2];
                C0438hw c0438hw2 = c0438hw.f5256f;
                if (c0438hw2 != null && c0438hwArr[3].f5256f != null) {
                    boolean zM8082w = c0964vw7.m8082w();
                    C0964vw c0964vw8 = this.f11766b;
                    if (zM8082w) {
                        k70Var3.f6650f = c0964vw8.f13577P[2].m3895d();
                        k70Var2.f6650f = -this.f11766b.f13577P[3].m3895d();
                    } else {
                        k70 k70VarM7156h = s13.m7156h(c0964vw8.f13577P[2]);
                        if (k70VarM7156h != null) {
                            s13.m7155b(k70Var3, k70VarM7156h, this.f11766b.f13577P[2].m3895d());
                        }
                        k70 k70VarM7156h2 = s13.m7156h(this.f11766b.f13577P[3]);
                        if (k70VarM7156h2 != null) {
                            s13.m7155b(k70Var2, k70VarM7156h2, -this.f11766b.f13577P[3].m3895d());
                        }
                        k70Var3.f6646b = true;
                        k70Var2.f6646b = true;
                    }
                    C0964vw c0964vw9 = this.f11766b;
                    if (c0964vw9.f13566E) {
                        s13.m7155b(k70Var, k70Var3, c0964vw9.f13587Z);
                        return;
                    }
                    return;
                }
                if (c0438hw2 != null) {
                    k70 k70VarM7156h3 = s13.m7156h(c0438hw);
                    if (k70VarM7156h3 != null) {
                        s13.m7155b(k70Var3, k70VarM7156h3, this.f11766b.f13577P[2].m3895d());
                        s13.m7155b(k70Var2, k70Var3, k90Var.f6651g);
                        C0964vw c0964vw10 = this.f11766b;
                        if (c0964vw10.f13566E) {
                            s13.m7155b(k70Var, k70Var3, c0964vw10.f13587Z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C0438hw c0438hw3 = c0438hwArr[3];
                if (c0438hw3.f5256f != null) {
                    k70 k70VarM7156h4 = s13.m7156h(c0438hw3);
                    if (k70VarM7156h4 != null) {
                        s13.m7155b(k70Var2, k70VarM7156h4, -this.f11766b.f13577P[3].m3895d());
                        s13.m7155b(k70Var3, k70Var2, -k90Var.f6651g);
                    }
                    C0964vw c0964vw11 = this.f11766b;
                    if (c0964vw11.f13566E) {
                        s13.m7155b(k70Var, k70Var3, c0964vw11.f13587Z);
                        return;
                    }
                    return;
                }
                C0438hw c0438hw4 = c0438hwArr[4];
                if (c0438hw4.f5256f != null) {
                    k70 k70VarM7156h5 = s13.m7156h(c0438hw4);
                    if (k70VarM7156h5 != null) {
                        s13.m7155b(k70Var, k70VarM7156h5, 0);
                        s13.m7155b(k70Var3, k70Var, -this.f11766b.f13587Z);
                        s13.m7155b(k70Var2, k70Var3, k90Var.f6651g);
                        return;
                    }
                    return;
                }
                if ((c0964vw7 instanceof C0385gg) || c0964vw7.f13580S == null || c0964vw7.mo8068g(7).f5256f != null) {
                    return;
                }
                C0964vw c0964vw12 = this.f11766b;
                s13.m7155b(k70Var3, c0964vw12.f13580S.f13596e.f11772h, c0964vw12.m8076q());
                s13.m7155b(k70Var2, k70Var3, k90Var.f6651g);
                C0964vw c0964vw13 = this.f11766b;
                if (c0964vw13.f13566E) {
                    s13.m7155b(k70Var, k70Var3, c0964vw13.f13587Z);
                    return;
                }
                return;
            }
        }
        if (z3 || this.f11768d != 3) {
            k90Var.m4697b(this);
        } else {
            C0964vw c0964vw14 = this.f11766b;
            int i2 = c0964vw14.f13621s;
            if (i2 == 2) {
                C0964vw c0964vw15 = c0964vw14.f13580S;
                if (c0964vw15 != null) {
                    k90 k90Var2 = c0964vw15.f13596e.f11769e;
                    arrayList2.add(k90Var2);
                    k90Var2.f6655k.add(k90Var);
                    k90Var.f6646b = true;
                    arrayList.add(k70Var3);
                    arrayList.add(k70Var2);
                }
            } else if (i2 == 3 && !c0964vw14.m8082w()) {
                C0964vw c0964vw16 = this.f11766b;
                if (c0964vw16.f13620r != 3) {
                    k90 k90Var3 = c0964vw16.f13594d.f11769e;
                    arrayList2.add(k90Var3);
                    k90Var3.f6655k.add(k90Var);
                    k90Var.f6646b = true;
                    arrayList.add(k70Var3);
                    arrayList.add(k70Var2);
                }
            }
        }
        C0964vw c0964vw17 = this.f11766b;
        C0438hw[] c0438hwArr2 = c0964vw17.f13577P;
        C0438hw c0438hw5 = c0438hwArr2[2];
        C0438hw c0438hw6 = c0438hw5.f5256f;
        if (c0438hw6 != null && c0438hwArr2[3].f5256f != null) {
            boolean zM8082w2 = c0964vw17.m8082w();
            C0964vw c0964vw18 = this.f11766b;
            if (zM8082w2) {
                k70Var3.f6650f = c0964vw18.f13577P[2].m3895d();
                k70Var2.f6650f = -this.f11766b.f13577P[3].m3895d();
            } else {
                k70 k70VarM7156h6 = s13.m7156h(c0964vw18.f13577P[2]);
                k70 k70VarM7156h7 = s13.m7156h(this.f11766b.f13577P[3]);
                if (k70VarM7156h6 != null) {
                    k70VarM7156h6.m4697b(this);
                }
                if (k70VarM7156h7 != null) {
                    k70VarM7156h7.m4697b(this);
                }
                this.f11774j = 4;
            }
            if (this.f11766b.f13566E) {
                m7158c(k70Var, k70Var3, 1, this.f6453l);
            }
        } else if (c0438hw6 != null) {
            k70 k70VarM7156h8 = s13.m7156h(c0438hw5);
            if (k70VarM7156h8 != null) {
                s13.m7155b(k70Var3, k70VarM7156h8, this.f11766b.f13577P[2].m3895d());
                m7158c(k70Var2, k70Var3, 1, k90Var);
                if (this.f11766b.f13566E) {
                    m7158c(k70Var, k70Var3, 1, this.f6453l);
                }
                if (this.f11768d == 3) {
                    C0964vw c0964vw19 = this.f11766b;
                    if (c0964vw19.f13583V > 0.0f) {
                        n21 n21Var = c0964vw19.f13594d;
                        if (n21Var.f11768d == 3) {
                            n21Var.f11769e.f6655k.add(k90Var);
                            arrayList2.add(this.f11766b.f13594d.f11769e);
                            k90Var.f6645a = this;
                        }
                    }
                }
            }
        } else {
            C0438hw c0438hw7 = c0438hwArr2[3];
            if (c0438hw7.f5256f != null) {
                k70 k70VarM7156h9 = s13.m7156h(c0438hw7);
                if (k70VarM7156h9 != null) {
                    s13.m7155b(k70Var2, k70VarM7156h9, -this.f11766b.f13577P[3].m3895d());
                    m7158c(k70Var3, k70Var2, -1, k90Var);
                    if (this.f11766b.f13566E) {
                        m7158c(k70Var, k70Var3, 1, this.f6453l);
                    }
                }
            } else {
                C0438hw c0438hw8 = c0438hwArr2[4];
                if (c0438hw8.f5256f != null) {
                    k70 k70VarM7156h10 = s13.m7156h(c0438hw8);
                    if (k70VarM7156h10 != null) {
                        s13.m7155b(k70Var, k70VarM7156h10, 0);
                        m7158c(k70Var3, k70Var, -1, this.f6453l);
                        m7158c(k70Var2, k70Var3, 1, k90Var);
                    }
                } else if (!(c0964vw17 instanceof C0385gg) && (c0964vw3 = c0964vw17.f13580S) != null) {
                    s13.m7155b(k70Var3, c0964vw3.f13596e.f11772h, c0964vw17.m8076q());
                    m7158c(k70Var2, k70Var3, 1, k90Var);
                    if (this.f11766b.f13566E) {
                        m7158c(k70Var, k70Var3, 1, this.f6453l);
                    }
                    if (this.f11768d == 3) {
                        C0964vw c0964vw20 = this.f11766b;
                        if (c0964vw20.f13583V > 0.0f) {
                            n21 n21Var2 = c0964vw20.f13594d;
                            if (n21Var2.f11768d == 3) {
                                n21Var2.f11769e.f6655k.add(k90Var);
                                arrayList2.add(this.f11766b.f13594d.f11769e);
                                k90Var.f6645a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            k90Var.f6647c = true;
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: e */
    public final void mo9e() {
        k70 k70Var = this.f11772h;
        if (k70Var.f6654j) {
            this.f11766b.f13586Y = k70Var.f6651g;
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: f */
    public final void mo10f() {
        this.f11767c = null;
        this.f11772h.m4698c();
        this.f11773i.m4698c();
        this.f6452k.m4698c();
        this.f11769e.m4698c();
        this.f11771g = false;
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: k */
    public final boolean mo11k() {
        return this.f11768d != 3 || this.f11766b.f13621s == 0;
    }

    /* JADX INFO: renamed from: m */
    public final void m4614m() {
        this.f11771g = false;
        k70 k70Var = this.f11772h;
        k70Var.m4698c();
        k70Var.f6654j = false;
        k70 k70Var2 = this.f11773i;
        k70Var2.m4698c();
        k70Var2.f6654j = false;
        k70 k70Var3 = this.f6452k;
        k70Var3.m4698c();
        k70Var3.f6654j = false;
        this.f11769e.f6654j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f11766b.f13601g0;
    }
}
