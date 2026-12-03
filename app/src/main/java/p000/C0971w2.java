package p000;

/* JADX INFO: renamed from: w2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0971w2 extends ge0 {

    /* JADX INFO: renamed from: d */
    public final boolean f13690d;

    /* JADX INFO: renamed from: e */
    public final f41 f13691e;

    public C0971w2(iw1 iw1Var, f41 f41Var, boolean z) {
        super(3, su1.f12112d, iw1Var);
        this.f13691e = f41Var;
        this.f13690d = z;
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: p */
    public final ge0 mo1026p(C1067yo c1067yo) {
        iw1 iw1Var = (iw1) this.f4456c;
        boolean zIsEmpty = iw1Var.isEmpty();
        boolean z = this.f13690d;
        f41 f41Var = this.f13691e;
        if (!zIsEmpty) {
            mb1.m5310r("operationForChild called for unrelated child.", iw1Var.m4226v().equals(c1067yo));
            return new C0971w2(iw1Var.m4228y(), f41Var, z);
        }
        if (f41Var.f3778a != null) {
            mb1.m5310r("affectedTree should not have overlapping affected paths.", f41Var.f3779b.isEmpty());
            return this;
        }
        return new C0971w2(iw1.f5843d, f41Var.m2981w(new iw1(c1067yo)), z);
    }

    public final String toString() {
        return "AckUserWrite { path=" + ((iw1) this.f4456c) + ", revert=" + this.f13690d + ", affectedTree=" + this.f13691e + " }";
    }
}
