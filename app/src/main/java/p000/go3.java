package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class go3 extends hg3 {

    /* JADX INFO: renamed from: a */
    public final za3 f4615a;

    public go3(za3 za3Var) {
        this.f4615a = za3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return !((pg3) this.f4615a.f15364d).equals(pg3.f10319e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof go3)) {
            return false;
        }
        za3 za3Var = ((go3) obj).f4615a;
        za3 za3Var2 = this.f4615a;
        return ((pg3) za3Var2.f15364d).equals((pg3) za3Var.f15364d) && ((String) za3Var2.f15363c).equals((String) za3Var.f15363c) && ((hd3) za3Var2.f15362b).equals((hd3) za3Var.f15362b);
    }

    public final int hashCode() {
        za3 za3Var = this.f4615a;
        return Objects.hash((String) za3Var.f15363c, (hd3) za3Var.f15362b, (pg3) za3Var.f15364d);
    }

    public final String toString() {
        za3 za3Var = this.f4615a;
        return "(typeUrl=" + ((String) za3Var.f15363c) + ", outputPrefixType=" + ((pg3) za3Var.f15364d) + ")";
    }
}
