package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j21 extends s13 {
    @Override // p000.h70
    /* JADX INFO: renamed from: a */
    public final void mo7a(h70 h70Var) {
        C0385gg c0385gg = (C0385gg) this.f11766b;
        int i = c0385gg.f4488r0;
        k70 k70Var = this.f11772h;
        ArrayList arrayList = k70Var.f6656l;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            int i5 = ((k70) obj).f6651g;
            if (i3 == -1 || i5 < i3) {
                i3 = i5;
            }
            if (i2 < i5) {
                i2 = i5;
            }
        }
        if (i == 0 || i == 2) {
            k70Var.mo4699d(i3 + c0385gg.f4490t0);
        } else {
            k70Var.mo4699d(i2 + c0385gg.f4490t0);
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: d */
    public final void mo8d() {
        C0964vw c0964vw = this.f11766b;
        if (c0964vw instanceof C0385gg) {
            k70 k70Var = this.f11772h;
            k70Var.f6646b = true;
            ArrayList arrayList = k70Var.f6656l;
            C0385gg c0385gg = (C0385gg) c0964vw;
            int i = c0385gg.f4488r0;
            boolean z = c0385gg.f4489s0;
            int i2 = 0;
            if (i == 0) {
                k70Var.f6649e = 4;
                while (i2 < c0385gg.f4487q0) {
                    C0964vw c0964vw2 = c0385gg.f4486p0[i2];
                    if (z || c0964vw2.f13599f0 != 8) {
                        k70 k70Var2 = c0964vw2.f13594d.f11772h;
                        k70Var2.f6655k.add(k70Var);
                        arrayList.add(k70Var2);
                    }
                    i2++;
                }
                m4339m(this.f11766b.f13594d.f11772h);
                m4339m(this.f11766b.f13594d.f11773i);
                return;
            }
            if (i == 1) {
                k70Var.f6649e = 5;
                while (i2 < c0385gg.f4487q0) {
                    C0964vw c0964vw3 = c0385gg.f4486p0[i2];
                    if (z || c0964vw3.f13599f0 != 8) {
                        k70 k70Var3 = c0964vw3.f13594d.f11773i;
                        k70Var3.f6655k.add(k70Var);
                        arrayList.add(k70Var3);
                    }
                    i2++;
                }
                m4339m(this.f11766b.f13594d.f11772h);
                m4339m(this.f11766b.f13594d.f11773i);
                return;
            }
            if (i == 2) {
                k70Var.f6649e = 6;
                while (i2 < c0385gg.f4487q0) {
                    C0964vw c0964vw4 = c0385gg.f4486p0[i2];
                    if (z || c0964vw4.f13599f0 != 8) {
                        k70 k70Var4 = c0964vw4.f13596e.f11772h;
                        k70Var4.f6655k.add(k70Var);
                        arrayList.add(k70Var4);
                    }
                    i2++;
                }
                m4339m(this.f11766b.f13596e.f11772h);
                m4339m(this.f11766b.f13596e.f11773i);
                return;
            }
            if (i != 3) {
                return;
            }
            k70Var.f6649e = 7;
            while (i2 < c0385gg.f4487q0) {
                C0964vw c0964vw5 = c0385gg.f4486p0[i2];
                if (z || c0964vw5.f13599f0 != 8) {
                    k70 k70Var5 = c0964vw5.f13596e.f11773i;
                    k70Var5.f6655k.add(k70Var);
                    arrayList.add(k70Var5);
                }
                i2++;
            }
            m4339m(this.f11766b.f13596e.f11772h);
            m4339m(this.f11766b.f13596e.f11773i);
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: e */
    public final void mo9e() {
        C0964vw c0964vw = this.f11766b;
        if (c0964vw instanceof C0385gg) {
            int i = ((C0385gg) c0964vw).f4488r0;
            k70 k70Var = this.f11772h;
            if (i == 0 || i == 1) {
                c0964vw.f13585X = k70Var.f6651g;
            } else {
                c0964vw.f13586Y = k70Var.f6651g;
            }
        }
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: f */
    public final void mo10f() {
        this.f11767c = null;
        this.f11772h.m4698c();
    }

    @Override // p000.s13
    /* JADX INFO: renamed from: k */
    public final boolean mo11k() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m4339m(k70 k70Var) {
        k70 k70Var2 = this.f11772h;
        k70Var2.f6655k.add(k70Var);
        k70Var.f6656l.add(k70Var2);
    }
}
