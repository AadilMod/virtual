package p000;

/* JADX INFO: loaded from: classes.dex */
public final class wl1 extends ge0 {

    /* JADX INFO: renamed from: d */
    public final C0363fv f13960d;

    public wl1(su1 su1Var, iw1 iw1Var, C0363fv c0363fv) {
        super(2, su1Var, iw1Var);
        this.f13960d = c0363fv;
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: p */
    public final ge0 mo1026p(C1067yo c1067yo) {
        su1 su1Var = (su1) this.f4455b;
        iw1 iw1Var = (iw1) this.f4456c;
        boolean zIsEmpty = iw1Var.isEmpty();
        C0363fv c0363fv = this.f13960d;
        if (!zIsEmpty) {
            if (iw1Var.m4226v().equals(c1067yo)) {
                return new wl1(su1Var, iw1Var.m4228y(), c0363fv);
            }
            return null;
        }
        C0363fv c0363fvM3163t = c0363fv.m3163t(new iw1(c1067yo));
        f41 f41Var = c0363fvM3163t.f4220a;
        if (f41Var.isEmpty()) {
            return null;
        }
        Object obj = f41Var.f3778a;
        return ((rr1) obj) != null ? new sv1(su1Var, iw1.f5843d, (rr1) obj) : new wl1(su1Var, iw1.f5843d, c0363fvM3163t);
    }

    public final String toString() {
        return "Merge { path=" + ((iw1) this.f4456c) + ", source=" + ((su1) this.f4455b) + ", children=" + this.f13960d + " }";
    }
}
