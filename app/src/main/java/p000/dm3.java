package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class dm3 extends pm3 {

    /* JADX INFO: renamed from: a */
    public final cm3 f3045a;

    /* JADX INFO: renamed from: b */
    public final bm3 f3046b;

    /* JADX INFO: renamed from: c */
    public final am3 f3047c;

    /* JADX INFO: renamed from: d */
    public final ji3 f3048d;

    public dm3(cm3 cm3Var, bm3 bm3Var, am3 am3Var, ji3 ji3Var) {
        this.f3045a = cm3Var;
        this.f3046b = bm3Var;
        this.f3047c = am3Var;
        this.f3048d = ji3Var;
    }

    /* JADX INFO: renamed from: b */
    public static ya3 m2283b() {
        ya3 ya3Var = new ya3(8);
        ya3Var.f14817c = null;
        ya3Var.f14816b = null;
        ya3Var.f14818d = null;
        ya3Var.f14819e = ji3.f6210m;
        return ya3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f3048d != ji3.f6210m;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dm3)) {
            return false;
        }
        dm3 dm3Var = (dm3) obj;
        return this.f3045a == dm3Var.f3045a && this.f3046b == dm3Var.f3046b && this.f3047c == dm3Var.f3047c && this.f3048d == dm3Var.f3048d;
    }

    public final int hashCode() {
        return Objects.hash(dm3.class, this.f3045a, this.f3046b, this.f3047c, this.f3048d);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f3048d);
        String strValueOf2 = String.valueOf(this.f3045a);
        String strValueOf3 = String.valueOf(this.f3046b);
        String strValueOf4 = String.valueOf(this.f3047c);
        StringBuilder sbM5074o = li2.m5074o("HPKE Parameters (Variant: ", strValueOf, ", KemId: ", strValueOf2, ", KdfId: ");
        sbM5074o.append(strValueOf3);
        sbM5074o.append(", AeadId: ");
        sbM5074o.append(strValueOf4);
        sbM5074o.append(')');
        return sbM5074o.toString();
    }
}
