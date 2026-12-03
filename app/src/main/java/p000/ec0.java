package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ec0 extends lb1 {

    /* JADX INFO: renamed from: c */
    public final Double f3408c;

    public ec0(Double d, rr1 rr1Var) {
        super(rr1Var);
        this.f3408c = d;
    }

    @Override // p000.lb1
    /* JADX INFO: renamed from: a */
    public final int mo2640a(lb1 lb1Var) {
        return this.f3408c.compareTo(((ec0) lb1Var).f3408c);
    }

    @Override // p000.lb1
    /* JADX INFO: renamed from: d */
    public final int mo2641d() {
        return 3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ec0)) {
            return false;
        }
        ec0 ec0Var = (ec0) obj;
        return this.f3408c.equals(ec0Var.f3408c) && this.f7167a.equals(ec0Var.f7167a);
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: g */
    public final rr1 mo1770g(rr1 rr1Var) {
        mb1.m5311s(cy0.m2060A(rr1Var));
        return new ec0(this.f3408c, rr1Var);
    }

    @Override // p000.rr1
    public final Object getValue() {
        return this.f3408c;
    }

    public final int hashCode() {
        return this.f7167a.hashCode() + this.f3408c.hashCode();
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: i */
    public final String mo1772i(int i) {
        return m5011q(i).concat("number:").concat(mb1.m5303g(this.f3408c.doubleValue()));
    }
}
