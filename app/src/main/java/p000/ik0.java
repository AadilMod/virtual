package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ik0 extends ni0 {

    /* JADX INFO: renamed from: c */
    public static final ik0 f5630c;

    /* JADX INFO: renamed from: a */
    public final nk0 f5631a;

    /* JADX INFO: renamed from: b */
    public final String f5632b;

    static {
        nk0 nk0Var = nk0.f8512b;
        nk0Var.getClass();
        f5630c = new ik0(nk0Var);
        nk0 nk0Var2 = nk0.f8513c;
        nk0Var2.getClass();
        new ik0(nk0Var2);
        nk0 nk0Var3 = nk0.f8514d;
        nk0Var3.getClass();
        new ik0(nk0Var3);
    }

    public ik0(nk0 nk0Var) {
        nk0Var.getClass();
        this.f5631a = nk0Var;
        this.f5632b = nk0Var.mo5642q();
    }

    @Override // p000.ni0
    /* JADX INFO: renamed from: a */
    public final String mo4133a() {
        return "fld(" + this.f5631a.mo5642q() + ')';
    }

    @Override // p000.ni0
    /* JADX INFO: renamed from: b */
    public final vt0 mo4134b(po2 po2Var) {
        return new C0782r(7, this, po2Var);
    }

    @Override // p000.ni0
    /* JADX INFO: renamed from: c */
    public final gx2 mo4135c(z42 z42Var) {
        fx2 fx2VarM3539b0 = gx2.m3539b0();
        String strMo5642q = this.f5631a.mo5642q();
        fx2VarM3539b0.m3527d();
        gx2.m3533B((gx2) fx2VarM3539b0.f4710b, strMo5642q);
        return (gx2) fx2VarM3539b0.m3525b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ik0)) {
            return false;
        }
        return mb1.m5298b(this.f5631a, ((ik0) obj).f5631a);
    }

    public final int hashCode() {
        return this.f5631a.hashCode();
    }
}
