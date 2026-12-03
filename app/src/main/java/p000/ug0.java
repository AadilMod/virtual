package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ug0 extends rg0 {

    /* JADX INFO: renamed from: d */
    public final gx2 f12781d;

    public ug0(gx2 gx2Var) {
        gx2Var.getClass();
        this.f12781d = gx2Var;
    }

    @Override // p000.rg0
    /* JADX INFO: renamed from: a */
    public final gx2 mo6996a() {
        return this.f12781d;
    }

    @Override // p000.rg0
    /* JADX INFO: renamed from: b */
    public final boolean mo6997b() {
        return false;
    }

    @Override // p000.rg0
    /* JADX INFO: renamed from: c */
    public final boolean mo6998c() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ug0) && mb1.m5298b(this.f12781d, ((ug0) obj).f12781d);
    }

    public final int hashCode() {
        return this.f12781d.hashCode();
    }

    public final String toString() {
        return "EvaluateResultValue(value=" + this.f12781d + ')';
    }
}
