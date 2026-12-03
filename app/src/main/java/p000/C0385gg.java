package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: gg */
/* JADX INFO: loaded from: classes.dex */
public final class C0385gg extends C0964vw {

    /* JADX INFO: renamed from: p0 */
    public C0964vw[] f4486p0;

    /* JADX INFO: renamed from: q0 */
    public int f4487q0;

    /* JADX INFO: renamed from: r0 */
    public int f4488r0;

    /* JADX INFO: renamed from: s0 */
    public boolean f4489s0;

    /* JADX INFO: renamed from: t0 */
    public int f4490t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f4491u0;

    /* JADX INFO: renamed from: N */
    public final void m3377N(int i, r13 r13Var, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.f4487q0; i2++) {
            C0964vw c0964vw = this.f4486p0[i2];
            ArrayList arrayList2 = r13Var.f11326a;
            if (!arrayList2.contains(c0964vw)) {
                arrayList2.add(c0964vw);
            }
        }
        for (int i3 = 0; i3 < this.f4487q0; i3++) {
            xk1.m8589g(this.f4486p0[i3], i, arrayList, r13Var);
        }
    }

    /* JADX INFO: renamed from: O */
    public final boolean m3378O() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.f4487q0;
            if (i4 >= i) {
                break;
            }
            C0964vw c0964vw = this.f4486p0[i4];
            if ((this.f4489s0 || c0964vw.mo3381c()) && ((((i2 = this.f4488r0) == 0 || i2 == 1) && !c0964vw.mo3382y()) || (((i3 = this.f4488r0) == 2 || i3 == 3) && !c0964vw.mo3383z()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.f4487q0; i5++) {
            C0964vw c0964vw2 = this.f4486p0[i5];
            if (this.f4489s0 || c0964vw2.mo3381c()) {
                if (!z2) {
                    int i6 = this.f4488r0;
                    if (i6 == 0) {
                        iMax = c0964vw2.mo8068g(2).m3894c();
                    } else if (i6 == 1) {
                        iMax = c0964vw2.mo8068g(4).m3894c();
                    } else if (i6 == 2) {
                        iMax = c0964vw2.mo8068g(3).m3894c();
                    } else if (i6 == 3) {
                        iMax = c0964vw2.mo8068g(5).m3894c();
                    }
                    z2 = true;
                }
                int i7 = this.f4488r0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, c0964vw2.mo8068g(2).m3894c());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, c0964vw2.mo8068g(4).m3894c());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, c0964vw2.mo8068g(3).m3894c());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, c0964vw2.mo8068g(5).m3894c());
                }
            }
        }
        int i8 = iMax + this.f4490t0;
        int i9 = this.f4488r0;
        if (i9 == 0 || i9 == 1) {
            m8056F(i8, i8);
        } else {
            m8057G(i8, i8);
        }
        this.f4491u0 = true;
        return true;
    }

    /* JADX INFO: renamed from: P */
    public final int m3379P() {
        int i = this.f4488r0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: b */
    public final void mo3380b(ed1 ed1Var, boolean z) {
        boolean z2;
        int i;
        int i2;
        C0438hw[] c0438hwArr = this.f13577P;
        C0438hw c0438hw = this.f13569H;
        c0438hwArr[0] = c0438hw;
        int i3 = 2;
        C0438hw c0438hw2 = this.f13570I;
        c0438hwArr[2] = c0438hw2;
        C0438hw c0438hw3 = this.f13571J;
        c0438hwArr[1] = c0438hw3;
        C0438hw c0438hw4 = this.f13572K;
        c0438hwArr[3] = c0438hw4;
        for (C0438hw c0438hw5 : c0438hwArr) {
            c0438hw5.f5259i = ed1Var.m2663k(c0438hw5);
        }
        int i4 = this.f4488r0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        C0438hw c0438hw6 = c0438hwArr[i4];
        if (!this.f4491u0) {
            m3378O();
        }
        if (this.f4491u0) {
            this.f4491u0 = false;
            int i5 = this.f4488r0;
            if (i5 == 0 || i5 == 1) {
                ed1Var.m2656d(c0438hw.f5259i, this.f13585X);
                ed1Var.m2656d(c0438hw3.f5259i, this.f13585X);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    ed1Var.m2656d(c0438hw2.f5259i, this.f13586Y);
                    ed1Var.m2656d(c0438hw4.f5259i, this.f13586Y);
                    return;
                }
                return;
            }
        }
        int i6 = 0;
        while (true) {
            if (i6 >= this.f4487q0) {
                z2 = false;
                break;
            }
            C0964vw c0964vw = this.f4486p0[i6];
            if ((this.f4489s0 || c0964vw.mo3381c()) && ((((i2 = this.f4488r0) == 0 || i2 == 1) && c0964vw.f13617o0[0] == 3 && c0964vw.f13569H.f5256f != null && c0964vw.f13571J.f5256f != null) || ((i2 == 2 || i2 == 3) && c0964vw.f13617o0[1] == 3 && c0964vw.f13570I.f5256f != null && c0964vw.f13572K.f5256f != null))) {
                z2 = true;
                break;
            }
            i6++;
        }
        boolean z3 = c0438hw.m3896e() || c0438hw3.m3896e();
        boolean z4 = c0438hw2.m3896e() || c0438hw4.m3896e();
        int i7 = !(!z2 && (((i = this.f4488r0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.f4487q0) {
            C0964vw c0964vw2 = this.f4486p0[i8];
            if (this.f4489s0 || c0964vw2.mo3381c()) {
                mi2 mi2VarM2663k = ed1Var.m2663k(c0964vw2.f13577P[this.f4488r0]);
                C0438hw[] c0438hwArr2 = c0964vw2.f13577P;
                int i9 = this.f4488r0;
                C0438hw c0438hw7 = c0438hwArr2[i9];
                c0438hw7.f5259i = mi2VarM2663k;
                C0438hw c0438hw8 = c0438hw7.f5256f;
                int i10 = (c0438hw8 == null || c0438hw8.f5254d != this) ? 0 : c0438hw7.f5257g;
                if (i9 == 0 || i9 == i3) {
                    mi2 mi2Var = c0438hw6.f5259i;
                    int i11 = this.f4490t0 - i10;
                    C0979wa c0979waM2664l = ed1Var.m2664l();
                    mi2 mi2VarM2665m = ed1Var.m2665m();
                    mi2VarM2665m.f7819d = 0;
                    c0979waM2664l.m8212c(mi2Var, mi2VarM2663k, mi2VarM2665m, i11);
                    ed1Var.m2655c(c0979waM2664l);
                } else {
                    mi2 mi2Var2 = c0438hw6.f5259i;
                    int i12 = this.f4490t0 + i10;
                    C0979wa c0979waM2664l2 = ed1Var.m2664l();
                    mi2 mi2VarM2665m2 = ed1Var.m2665m();
                    mi2VarM2665m2.f7819d = 0;
                    c0979waM2664l2.m8211b(mi2Var2, mi2VarM2663k, mi2VarM2665m2, i12);
                    ed1Var.m2655c(c0979waM2664l2);
                }
                ed1Var.m2657e(c0438hw6.f5259i, mi2VarM2663k, this.f4490t0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.f4488r0;
        if (i13 == 0) {
            ed1Var.m2657e(c0438hw3.f5259i, c0438hw.f5259i, 0, 8);
            ed1Var.m2657e(c0438hw.f5259i, this.f13580S.f13571J.f5259i, 0, 4);
            ed1Var.m2657e(c0438hw.f5259i, this.f13580S.f13569H.f5259i, 0, 0);
            return;
        }
        if (i13 == 1) {
            ed1Var.m2657e(c0438hw.f5259i, c0438hw3.f5259i, 0, 8);
            ed1Var.m2657e(c0438hw.f5259i, this.f13580S.f13569H.f5259i, 0, 4);
            ed1Var.m2657e(c0438hw.f5259i, this.f13580S.f13571J.f5259i, 0, 0);
        } else if (i13 == 2) {
            ed1Var.m2657e(c0438hw4.f5259i, c0438hw2.f5259i, 0, 8);
            ed1Var.m2657e(c0438hw2.f5259i, this.f13580S.f13572K.f5259i, 0, 4);
            ed1Var.m2657e(c0438hw2.f5259i, this.f13580S.f13570I.f5259i, 0, 0);
        } else if (i13 == 3) {
            ed1Var.m2657e(c0438hw2.f5259i, c0438hw4.f5259i, 0, 8);
            ed1Var.m2657e(c0438hw2.f5259i, this.f13580S.f13570I.f5259i, 0, 4);
            ed1Var.m2657e(c0438hw2.f5259i, this.f13580S.f13572K.f5259i, 0, 0);
        }
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: c */
    public final boolean mo3381c() {
        return true;
    }

    @Override // p000.C0964vw
    public final String toString() {
        String strM5071l = li2.m5071l(new StringBuilder("[Barrier] "), this.f13601g0, " {");
        for (int i = 0; i < this.f4487q0; i++) {
            C0964vw c0964vw = this.f4486p0[i];
            if (i > 0) {
                strM5071l = strM5071l.concat(", ");
            }
            strM5071l = strM5071l + c0964vw.f13601g0;
        }
        return strM5071l.concat("}");
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: y */
    public final boolean mo3382y() {
        return this.f4491u0;
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: z */
    public final boolean mo3383z() {
        return this.f4491u0;
    }
}
