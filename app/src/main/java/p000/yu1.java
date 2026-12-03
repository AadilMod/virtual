package p000;

/* JADX INFO: loaded from: classes.dex */
public final class yu1 {

    /* JADX INFO: renamed from: a */
    public final int f15130a;

    /* JADX INFO: renamed from: b */
    public final nk0 f15131b;

    public yu1(int i, nk0 nk0Var) {
        this.f15130a = i;
        this.f15131b = nk0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof yu1)) {
            return false;
        }
        yu1 yu1Var = (yu1) obj;
        return this.f15130a == yu1Var.f15130a && this.f15131b.equals(yu1Var.f15131b);
    }

    public final int hashCode() {
        return this.f15131b.hashCode() + ((li2.m5079t(this.f15130a) + 899) * 31);
    }

    public final String toString() {
        return (this.f15130a == 1 ? "" : "-").concat(this.f15131b.mo5642q());
    }
}
