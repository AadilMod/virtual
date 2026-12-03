package p000;

/* JADX INFO: loaded from: classes.dex */
public final class wb0 {

    /* JADX INFO: renamed from: a */
    public final vb0 f13806a;

    /* JADX INFO: renamed from: b */
    public final kp1 f13807b;

    public wb0(vb0 vb0Var, kp1 kp1Var) {
        this.f13806a = vb0Var;
        this.f13807b = kp1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wb0)) {
            return false;
        }
        wb0 wb0Var = (wb0) obj;
        return this.f13806a.equals(wb0Var.f13806a) && this.f13807b.equals(wb0Var.f13807b);
    }

    public final int hashCode() {
        int iHashCode = (this.f13806a.hashCode() + 1891) * 31;
        kp1 kp1Var = this.f13807b;
        return kp1Var.f6894e.hashCode() + ((kp1Var.f6890a.f6106a.hashCode() + iHashCode) * 31);
    }

    public final String toString() {
        return "DocumentViewChange(" + this.f13807b + "," + this.f13806a + ")";
    }
}
