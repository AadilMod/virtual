package p000;

/* JADX INFO: loaded from: classes.dex */
public final class sv1 extends ge0 {

    /* JADX INFO: renamed from: d */
    public final rr1 f12126d;

    public sv1(su1 su1Var, iw1 iw1Var, rr1 rr1Var) {
        super(1, su1Var, iw1Var);
        this.f12126d = rr1Var;
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: p */
    public final ge0 mo1026p(C1067yo c1067yo) {
        iw1 iw1Var = (iw1) this.f4456c;
        boolean zIsEmpty = iw1Var.isEmpty();
        su1 su1Var = (su1) this.f4455b;
        rr1 rr1Var = this.f12126d;
        return zIsEmpty ? new sv1(su1Var, iw1.f5843d, rr1Var.mo1768e(c1067yo)) : new sv1(su1Var, iw1Var.m4228y(), rr1Var);
    }

    public final String toString() {
        return String.format("Overwrite { path=%s, source=%s, snapshot=%s }", (iw1) this.f4456c, (su1) this.f4455b, this.f12126d);
    }
}
