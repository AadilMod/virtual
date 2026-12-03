package p000;

/* JADX INFO: loaded from: classes.dex */
public final class rk0 {

    /* JADX INFO: renamed from: a */
    public final nk0 f11578a;

    /* JADX INFO: renamed from: b */
    public final gs2 f11579b;

    public rk0(nk0 nk0Var, gs2 gs2Var) {
        this.f11578a = nk0Var;
        this.f11579b = gs2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rk0.class != obj.getClass()) {
            return false;
        }
        rk0 rk0Var = (rk0) obj;
        if (this.f11578a.equals(rk0Var.f11578a)) {
            return this.f11579b.equals(rk0Var.f11579b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11579b.hashCode() + (this.f11578a.hashCode() * 31);
    }
}
