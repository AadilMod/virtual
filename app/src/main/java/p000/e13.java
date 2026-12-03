package p000;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e13 extends k61 {

    /* JADX INFO: renamed from: E */
    public final List f3279E;

    /* JADX INFO: renamed from: F */
    public final List f3280F;

    /* JADX INFO: renamed from: G */
    public final jb0 f3281G;

    /* JADX INFO: renamed from: H */
    public final kp1 f3282H;

    public e13(List list, w61 w61Var, jb0 jb0Var, kp1 kp1Var) {
        this.f3279E = list;
        this.f3280F = w61Var;
        this.f3281G = jb0Var;
        this.f3282H = kp1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e13.class == obj.getClass()) {
            e13 e13Var = (e13) obj;
            if (!this.f3279E.equals(e13Var.f3279E) || !this.f3280F.equals(e13Var.f3280F) || !this.f3281G.equals(e13Var.f3281G)) {
                return false;
            }
            kp1 kp1Var = e13Var.f3282H;
            kp1 kp1Var2 = this.f3282H;
            if (kp1Var2 != null) {
                return kp1Var2.equals(kp1Var);
            }
            if (kp1Var == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f3281G.f6106a.hashCode() + ((this.f3280F.hashCode() + (this.f3279E.hashCode() * 31)) * 31)) * 31;
        kp1 kp1Var = this.f3282H;
        return iHashCode + (kp1Var != null ? kp1Var.hashCode() : 0);
    }

    public final String toString() {
        return "DocumentChange{updatedTargetIds=" + this.f3279E + ", removedTargetIds=" + this.f3280F + ", key=" + this.f3281G + ", newDocument=" + this.f3282H + '}';
    }
}
