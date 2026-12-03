package p000;

/* JADX INFO: loaded from: classes.dex */
public final class a11 extends s13 {
    @Override // p000.h70
    /* JADX INFO: renamed from: a */
    public final void mo7a(h70 h70Var) {
        k70 k70Var = this.f11772h;
        if (k70Var.f6647c && !k70Var.f6654j) {
            k70Var.mo4699d((int) ((((k70) k70Var.f6656l.get(0)).f6651g * ((z01) this.f11766b).f15187p0) + 0.5f));
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: d */
    public final void mo8d() {
        C0964vw c0964vw = this.f11766b;
        z01 z01Var = (z01) c0964vw;
        int i = z01Var.f15188q0;
        int i2 = z01Var.f15189r0;
        int i3 = z01Var.f15191t0;
        k70 k70Var = this.f11772h;
        if (i3 == 1) {
            if (i != -1) {
                k70Var.f6656l.add(c0964vw.f13580S.f13594d.f11772h);
                this.f11766b.f13580S.f13594d.f11772h.f6655k.add(k70Var);
                k70Var.f6650f = i;
            } else if (i2 != -1) {
                k70Var.f6656l.add(c0964vw.f13580S.f13594d.f11773i);
                this.f11766b.f13580S.f13594d.f11773i.f6655k.add(k70Var);
                k70Var.f6650f = -i2;
            } else {
                k70Var.f6646b = true;
                k70Var.f6656l.add(c0964vw.f13580S.f13594d.f11773i);
                this.f11766b.f13580S.f13594d.f11773i.f6655k.add(k70Var);
            }
            m12m(this.f11766b.f13594d.f11772h);
            m12m(this.f11766b.f13594d.f11773i);
            return;
        }
        if (i != -1) {
            k70Var.f6656l.add(c0964vw.f13580S.f13596e.f11772h);
            this.f11766b.f13580S.f13596e.f11772h.f6655k.add(k70Var);
            k70Var.f6650f = i;
        } else if (i2 != -1) {
            k70Var.f6656l.add(c0964vw.f13580S.f13596e.f11773i);
            this.f11766b.f13580S.f13596e.f11773i.f6655k.add(k70Var);
            k70Var.f6650f = -i2;
        } else {
            k70Var.f6646b = true;
            k70Var.f6656l.add(c0964vw.f13580S.f13596e.f11773i);
            this.f11766b.f13580S.f13596e.f11773i.f6655k.add(k70Var);
        }
        m12m(this.f11766b.f13596e.f11772h);
        m12m(this.f11766b.f13596e.f11773i);
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: e */
    public final void mo9e() {
        C0964vw c0964vw = this.f11766b;
        int i = ((z01) c0964vw).f15191t0;
        k70 k70Var = this.f11772h;
        if (i == 1) {
            c0964vw.f13585X = k70Var.f6651g;
        } else {
            c0964vw.f13586Y = k70Var.f6651g;
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: f */
    public final void mo10f() {
        this.f11772h.m4698c();
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: k */
    public final boolean mo11k() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m12m(k70 k70Var) {
        k70 k70Var2 = this.f11772h;
        k70Var2.f6655k.add(k70Var);
        k70Var.f6656l.add(k70Var2);
    }
}
