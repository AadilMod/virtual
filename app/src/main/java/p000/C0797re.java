package p000;

/* JADX INFO: renamed from: re */
/* JADX INFO: loaded from: classes.dex */
public final class C0797re extends gr1 {

    /* JADX INFO: renamed from: a */
    public final fr1 f11482a;

    /* JADX INFO: renamed from: b */
    public final er1 f11483b;

    public C0797re(fr1 fr1Var, er1 er1Var) {
        this.f11482a = fr1Var;
        this.f11483b = er1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gr1) {
            gr1 gr1Var = (gr1) obj;
            fr1 fr1Var = this.f11482a;
            if (fr1Var != null ? fr1Var.equals(((C0797re) gr1Var).f11482a) : ((C0797re) gr1Var).f11482a == null) {
                er1 er1Var = this.f11483b;
                if (er1Var != null ? er1Var.equals(((C0797re) gr1Var).f11483b) : ((C0797re) gr1Var).f11483b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        fr1 fr1Var = this.f11482a;
        int iHashCode = ((fr1Var == null ? 0 : fr1Var.hashCode()) ^ 1000003) * 1000003;
        er1 er1Var = this.f11483b;
        return iHashCode ^ (er1Var != null ? er1Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f11482a + ", mobileSubtype=" + this.f11483b + "}";
    }
}
