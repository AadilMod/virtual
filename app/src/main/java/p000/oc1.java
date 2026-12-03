package p000;

/* JADX INFO: loaded from: classes.dex */
public final class oc1 {

    /* JADX INFO: renamed from: a */
    public final nc1 f8937a;

    /* JADX INFO: renamed from: b */
    public final jb0 f8938b;

    public oc1(nc1 nc1Var, jb0 jb0Var) {
        this.f8937a = nc1Var;
        this.f8938b = jb0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oc1)) {
            return false;
        }
        oc1 oc1Var = (oc1) obj;
        return this.f8937a.equals(oc1Var.f8937a) && this.f8938b.equals(oc1Var.f8938b);
    }

    public final int hashCode() {
        return this.f8938b.f6106a.hashCode() + ((this.f8937a.hashCode() + 2077) * 31);
    }
}
