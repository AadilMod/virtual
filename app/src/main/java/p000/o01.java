package p000;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o01 extends v41 {

    /* JADX INFO: renamed from: A */
    public v41 f8794A;

    /* JADX INFO: renamed from: B */
    public EnumC0254cw f8795B;

    /* JADX INFO: renamed from: C */
    public se1 f8796C;

    /* JADX INFO: renamed from: D */
    public boolean f8797D;

    /* JADX INFO: renamed from: v */
    public final l01 f8798v;

    /* JADX INFO: renamed from: w */
    public final f40 f8799w;

    /* JADX INFO: renamed from: x */
    public ue1 f8800x;

    /* JADX INFO: renamed from: y */
    public v41 f8801y;

    /* JADX INFO: renamed from: z */
    public ue1 f8802z;

    public o01(f40 f40Var) {
        l01 l01Var = new l01(this);
        this.f8798v = l01Var;
        this.f8801y = l01Var;
        this.f8794A = l01Var;
        this.f8799w = f40Var;
    }

    /* JADX INFO: renamed from: I */
    public static up1 m5751I(List list) {
        ve1 ve1VarM7981a = ve1.m7981a();
        List listM3342I = gf2.m3342I(list);
        if (listM3342I == null || listM3342I.isEmpty()) {
            return new up1(ak2.f309n.m242h("No child LB config specified"));
        }
        up1 up1VarM3336A = gf2.m3336A(listM3342I, ve1VarM7981a);
        ak2 ak2Var = up1VarM3336A.f12912a;
        if (ak2Var != null) {
            return new up1(ak2.f309n.m241g(ak2Var.f314c).m242h(ak2Var.f313b).m239b("Failed to select child config"));
        }
        ff2 ff2Var = (ff2) up1VarM3336A.f12913b;
        return new up1(new n01(ff2Var.f3912a, ff2Var.f3913b));
    }

    /* JADX INFO: renamed from: J */
    public final void m5752J() {
        this.f8799w.mo2973y(this.f8795B, this.f8796C);
        this.f8801y.mo598v();
        this.f8801y = this.f8794A;
        this.f8800x = this.f8802z;
        this.f8794A = this.f8798v;
        this.f8802z = null;
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: b */
    public final ak2 mo596b(re1 re1Var) {
        n01 n01Var = (n01) re1Var.f11488c;
        ue1 ue1Var = n01Var.f8117a;
        wx0.m8388l(ue1Var, "newBalancerFactory");
        ue1 ue1Var2 = this.f8802z;
        l01 l01Var = this.f8798v;
        if (ue1Var != ue1Var2) {
            this.f8794A.mo598v();
            this.f8794A = l01Var;
            this.f8802z = null;
            this.f8795B = EnumC0254cw.f2725a;
            this.f8796C = new oe1(qe1.f10882g);
            if (ue1Var != this.f8800x) {
                m01 m01Var = new m01(this);
                v41 v41VarMo1028b = ue1Var.mo1028b(m01Var);
                m01Var.f7572t = v41VarMo1028b;
                this.f8794A = v41VarMo1028b;
                this.f8802z = ue1Var;
                if (!this.f8797D) {
                    m5752J();
                }
            }
        }
        v41 v41Var = this.f8794A;
        if (v41Var == l01Var) {
            v41Var = this.f8801y;
        }
        s31 s31VarM6979a = re1Var.m6979a();
        s31VarM6979a.f11803d = n01Var.f8118b;
        return v41Var.mo596b(s31VarM6979a.m7204o());
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: o */
    public final void mo597o(ak2 ak2Var) {
        v41 v41Var = this.f8794A;
        if (v41Var == this.f8798v) {
            v41Var = this.f8801y;
        }
        v41Var.mo597o(ak2Var);
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: r */
    public final void mo1015r() {
        v41 v41Var = this.f8794A;
        if (v41Var == this.f8798v) {
            v41Var = this.f8801y;
        }
        v41Var.mo1015r();
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        v41 v41Var = this.f8794A;
        if (v41Var == this.f8798v) {
            v41Var = this.f8801y;
        }
        y90VarM8980u.m8760d(v41Var, "delegate");
        return y90VarM8980u.toString();
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: v */
    public final void mo598v() {
        this.f8794A.mo598v();
        this.f8801y.mo598v();
    }
}
