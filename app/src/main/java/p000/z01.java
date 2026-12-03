package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z01 extends C0964vw {

    /* JADX INFO: renamed from: p0 */
    public float f15187p0 = -1.0f;

    /* JADX INFO: renamed from: q0 */
    public int f15188q0 = -1;

    /* JADX INFO: renamed from: r0 */
    public int f15189r0 = -1;

    /* JADX INFO: renamed from: s0 */
    public C0438hw f15190s0 = this.f13570I;

    /* JADX INFO: renamed from: t0 */
    public int f15191t0 = 0;

    /* JADX INFO: renamed from: u0 */
    public boolean f15192u0;

    public z01() {
        this.f13578Q.clear();
        this.f13578Q.add(this.f15190s0);
        int length = this.f13577P.length;
        for (int i = 0; i < length; i++) {
            this.f13577P[i] = this.f15190s0;
        }
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: M */
    public final void mo8063M(ed1 ed1Var, boolean z) {
        if (this.f13580S == null) {
            return;
        }
        C0438hw c0438hw = this.f15190s0;
        ed1Var.getClass();
        int iM2652n = ed1.m2652n(c0438hw);
        if (this.f15191t0 == 1) {
            this.f13585X = iM2652n;
            this.f13586Y = 0;
            m8058H(this.f13580S.m8070i());
            m8061K(0);
            return;
        }
        this.f13585X = 0;
        this.f13586Y = iM2652n;
        m8061K(this.f13580S.m8074o());
        m8058H(0);
    }

    /* JADX INFO: renamed from: N */
    public final void m8989N(int i) {
        this.f15190s0.m3900i(i);
        this.f15192u0 = true;
    }

    /* JADX INFO: renamed from: O */
    public final void m8990O(int i) {
        if (this.f15191t0 == i) {
            return;
        }
        this.f15191t0 = i;
        ArrayList arrayList = this.f13578Q;
        arrayList.clear();
        if (this.f15191t0 == 1) {
            this.f15190s0 = this.f13569H;
        } else {
            this.f15190s0 = this.f13570I;
        }
        arrayList.add(this.f15190s0);
        C0438hw[] c0438hwArr = this.f13577P;
        int length = c0438hwArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            c0438hwArr[i2] = this.f15190s0;
        }
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: b */
    public final void mo3380b(ed1 ed1Var, boolean z) {
        C1001ww c1001ww = (C1001ww) this.f13580S;
        if (c1001ww == null) {
            return;
        }
        Object objMo8068g = c1001ww.mo8068g(2);
        Object objMo8068g2 = c1001ww.mo8068g(4);
        C0964vw c0964vw = this.f13580S;
        boolean z2 = c0964vw != null && c0964vw.f13617o0[0] == 2;
        if (this.f15191t0 == 0) {
            objMo8068g = c1001ww.mo8068g(3);
            objMo8068g2 = c1001ww.mo8068g(5);
            C0964vw c0964vw2 = this.f13580S;
            z2 = c0964vw2 != null && c0964vw2.f13617o0[1] == 2;
        }
        if (this.f15192u0) {
            C0438hw c0438hw = this.f15190s0;
            if (c0438hw.f5253c) {
                mi2 mi2VarM2663k = ed1Var.m2663k(c0438hw);
                ed1Var.m2656d(mi2VarM2663k, this.f15190s0.m3894c());
                if (this.f15188q0 != -1) {
                    if (z2) {
                        ed1Var.m2658f(ed1Var.m2663k(objMo8068g2), mi2VarM2663k, 0, 5);
                    }
                } else if (this.f15189r0 != -1 && z2) {
                    mi2 mi2VarM2663k2 = ed1Var.m2663k(objMo8068g2);
                    ed1Var.m2658f(mi2VarM2663k, ed1Var.m2663k(objMo8068g), 0, 5);
                    ed1Var.m2658f(mi2VarM2663k2, mi2VarM2663k, 0, 5);
                }
                this.f15192u0 = false;
                return;
            }
        }
        if (this.f15188q0 != -1) {
            mi2 mi2VarM2663k3 = ed1Var.m2663k(this.f15190s0);
            ed1Var.m2657e(mi2VarM2663k3, ed1Var.m2663k(objMo8068g), this.f15188q0, 8);
            if (z2) {
                ed1Var.m2658f(ed1Var.m2663k(objMo8068g2), mi2VarM2663k3, 0, 5);
                return;
            }
            return;
        }
        if (this.f15189r0 != -1) {
            mi2 mi2VarM2663k4 = ed1Var.m2663k(this.f15190s0);
            mi2 mi2VarM2663k5 = ed1Var.m2663k(objMo8068g2);
            ed1Var.m2657e(mi2VarM2663k4, mi2VarM2663k5, -this.f15189r0, 8);
            if (z2) {
                ed1Var.m2658f(mi2VarM2663k4, ed1Var.m2663k(objMo8068g), 0, 5);
                ed1Var.m2658f(mi2VarM2663k5, mi2VarM2663k4, 0, 5);
                return;
            }
            return;
        }
        if (this.f15187p0 != -1.0f) {
            mi2 mi2VarM2663k6 = ed1Var.m2663k(this.f15190s0);
            mi2 mi2VarM2663k7 = ed1Var.m2663k(objMo8068g2);
            float f = this.f15187p0;
            C0979wa c0979waM2664l = ed1Var.m2664l();
            c0979waM2664l.f13786d.m5828g(mi2VarM2663k6, -1.0f);
            c0979waM2664l.f13786d.m5828g(mi2VarM2663k7, f);
            ed1Var.m2655c(c0979waM2664l);
        }
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: c */
    public final boolean mo3381c() {
        return true;
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: g */
    public final C0438hw mo8068g(int i) {
        int iM5079t = li2.m5079t(i);
        if (iM5079t != 1) {
            if (iM5079t != 2) {
                if (iM5079t != 3) {
                    if (iM5079t != 4) {
                        return null;
                    }
                }
            }
            if (this.f15191t0 == 0) {
                return this.f15190s0;
            }
            return null;
        }
        if (this.f15191t0 == 1) {
            return this.f15190s0;
        }
        return null;
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: y */
    public final boolean mo3382y() {
        return this.f15192u0;
    }

    @Override // p000.C0964vw
    /* JADX INFO: renamed from: z */
    public final boolean mo3383z() {
        return this.f15192u0;
    }
}
