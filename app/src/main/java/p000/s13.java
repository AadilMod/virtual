package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class s13 implements h70 {

    /* JADX INFO: renamed from: a */
    public int f11765a;

    /* JADX INFO: renamed from: b */
    public C0964vw f11766b;

    /* JADX INFO: renamed from: c */
    public xa2 f11767c;

    /* JADX INFO: renamed from: d */
    public int f11768d;

    /* JADX INFO: renamed from: e */
    public final k90 f11769e = new k90(this);

    /* JADX INFO: renamed from: f */
    public int f11770f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f11771g = false;

    /* JADX INFO: renamed from: h */
    public final k70 f11772h = new k70(this);

    /* JADX INFO: renamed from: i */
    public final k70 f11773i = new k70(this);

    /* JADX INFO: renamed from: j */
    public int f11774j = 1;

    public s13(C0964vw c0964vw) {
        this.f11766b = c0964vw;
    }

    /* JADX INFO: renamed from: b */
    public static void m7155b(k70 k70Var, k70 k70Var2, int i) {
        k70Var.f6656l.add(k70Var2);
        k70Var.f6650f = i;
        k70Var2.f6655k.add(k70Var);
    }

    /* JADX INFO: renamed from: h */
    public static k70 m7156h(C0438hw c0438hw) {
        C0438hw c0438hw2 = c0438hw.f5256f;
        if (c0438hw2 == null) {
            return null;
        }
        C0964vw c0964vw = c0438hw2.f5254d;
        int iM5079t = li2.m5079t(c0438hw2.f5255e);
        if (iM5079t == 1) {
            return c0964vw.f13594d.f11772h;
        }
        if (iM5079t == 2) {
            return c0964vw.f13596e.f11772h;
        }
        if (iM5079t == 3) {
            return c0964vw.f13594d.f11773i;
        }
        if (iM5079t == 4) {
            return c0964vw.f13596e.f11773i;
        }
        if (iM5079t != 5) {
            return null;
        }
        return c0964vw.f13596e.f6452k;
    }

    /* JADX INFO: renamed from: i */
    public static k70 m7157i(C0438hw c0438hw, int i) {
        C0438hw c0438hw2 = c0438hw.f5256f;
        if (c0438hw2 == null) {
            return null;
        }
        C0964vw c0964vw = c0438hw2.f5254d;
        s13 s13Var = i == 0 ? c0964vw.f13594d : c0964vw.f13596e;
        int iM5079t = li2.m5079t(c0438hw2.f5255e);
        if (iM5079t == 1 || iM5079t == 2) {
            return s13Var.f11772h;
        }
        if (iM5079t == 3 || iM5079t == 4) {
            return s13Var.f11773i;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m7158c(k70 k70Var, k70 k70Var2, int i, k90 k90Var) {
        k70Var.f6656l.add(k70Var2);
        k70Var.f6656l.add(this.f11769e);
        k70Var.f6652h = i;
        k70Var.f6653i = k90Var;
        k70Var2.f6655k.add(k70Var);
        k90Var.f6655k.add(k70Var);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo8d();

    /* JADX INFO: renamed from: e */
    public abstract void mo9e();

    /* JADX INFO: renamed from: f */
    public abstract void mo10f();

    /* JADX INFO: renamed from: g */
    public final int m7159g(int i, int i2) {
        C0964vw c0964vw = this.f11766b;
        if (i2 == 0) {
            int i3 = c0964vw.f13624v;
            int iMax = Math.max(c0964vw.f13623u, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            int i4 = c0964vw.f13627y;
            int iMax2 = Math.max(c0964vw.f13626x, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: j */
    public long mo1109j() {
        k90 k90Var = this.f11769e;
        if (k90Var.f6654j) {
            return k90Var.f6651g;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo11k();

    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX INFO: renamed from: l */
    public final void m7160l(C0438hw c0438hw, C0438hw c0438hw2, int i) {
        k90 k90Var;
        float f;
        int i2;
        int i3;
        k70 k70VarM7156h = m7156h(c0438hw);
        k70 k70VarM7156h2 = m7156h(c0438hw2);
        if (k70VarM7156h.f6654j && k70VarM7156h2.f6654j) {
            int iM3895d = c0438hw.m3895d() + k70VarM7156h.f6651g;
            int iM3895d2 = k70VarM7156h2.f6651g - c0438hw2.m3895d();
            int i4 = iM3895d2 - iM3895d;
            k90 k90Var2 = this.f11769e;
            if (!k90Var2.f6654j && this.f11768d == 3) {
                int i5 = this.f11765a;
                if (i5 == 0) {
                    k90Var2.mo4699d(m7159g(i4, i));
                } else if (i5 == 1) {
                    k90Var2.mo4699d(Math.min(m7159g(k90Var2.f6688m, i), i4));
                } else if (i5 == 2) {
                    C0964vw c0964vw = this.f11766b;
                    C0964vw c0964vw2 = c0964vw.f13580S;
                    if (c0964vw2 != null) {
                        k90 k90Var3 = (i == 0 ? c0964vw2.f13594d : c0964vw2.f13596e).f11769e;
                        if (k90Var3.f6654j) {
                            k90Var2.mo4699d(m7159g((int) ((k90Var3.f6651g * (i == 0 ? c0964vw.f13625w : c0964vw.f13628z)) + 0.5f), i));
                        }
                    }
                } else if (i5 == 3) {
                    C0964vw c0964vw3 = this.f11766b;
                    s13 s13Var = c0964vw3.f13594d;
                    if (s13Var.f11768d == 3 && s13Var.f11765a == 3) {
                        jy2 jy2Var = c0964vw3.f13596e;
                        if (jy2Var.f11768d != 3 || jy2Var.f11765a != 3) {
                            if (i == 0) {
                                s13Var = c0964vw3.f13596e;
                            }
                            k90Var = s13Var.f11769e;
                            if (k90Var.f6654j) {
                                f = c0964vw3.f13583V;
                                i2 = k90Var.f6651g;
                                if (i == 1) {
                                    i3 = (int) ((i2 / f) + 0.5f);
                                } else {
                                    i3 = (int) ((f * i2) + 0.5f);
                                }
                                k90Var2.mo4699d(i3);
                            }
                        }
                    } else {
                        if (i == 0) {
                            s13Var = c0964vw3.f13596e;
                        }
                        k90Var = s13Var.f11769e;
                        if (k90Var.f6654j) {
                            f = c0964vw3.f13583V;
                            i2 = k90Var.f6651g;
                            if (i == 1) {
                                i3 = (int) ((i2 / f) + 0.5f);
                            } else {
                                i3 = (int) ((f * i2) + 0.5f);
                            }
                            k90Var2.mo4699d(i3);
                        }
                    }
                }
            }
            if (k90Var2.f6654j) {
                int i6 = k90Var2.f6651g;
                k70 k70Var = this.f11773i;
                k70 k70Var2 = this.f11772h;
                if (i6 == i4) {
                    k70Var2.mo4699d(iM3895d);
                    k70Var.mo4699d(iM3895d2);
                    return;
                }
                C0964vw c0964vw4 = this.f11766b;
                float f2 = i == 0 ? c0964vw4.f13593c0 : c0964vw4.f13595d0;
                if (k70VarM7156h == k70VarM7156h2) {
                    iM3895d = k70VarM7156h.f6651g;
                    iM3895d2 = k70VarM7156h2.f6651g;
                    f2 = 0.5f;
                }
                k70Var2.mo4699d((int) ((((iM3895d2 - iM3895d) - i6) * f2) + iM3895d + 0.5f));
                k70Var.mo4699d(k70Var2.f6651g + k90Var2.f6651g);
            }
        }
    }
}
