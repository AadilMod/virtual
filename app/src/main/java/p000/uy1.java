package p000;

/* JADX INFO: loaded from: classes.dex */
public final class uy1 {

    /* JADX INFO: renamed from: c */
    public static final uy1 f13055c = new uy1(null, null);

    /* JADX INFO: renamed from: a */
    public final gi2 f13056a;

    /* JADX INFO: renamed from: b */
    public final Boolean f13057b;

    public uy1(gi2 gi2Var, Boolean bool) {
        iw2.m4271v(gi2Var == null || bool == null, "Precondition can specify \"exists\" or \"updateTime\" but not both", new Object[0]);
        this.f13056a = gi2Var;
        this.f13057b = bool;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0024 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public final boolean m7852a(kp1 kp1Var) {
        gi2 gi2Var = this.f13056a;
        if (gi2Var != null) {
            if (kp1Var.m4851d() && kp1Var.f6892c.equals(gi2Var)) {
                return true;
            }
            return false;
        }
        Boolean bool = this.f13057b;
        if (bool == null) {
            iw2.m4271v(gi2Var == null && bool == null, "Precondition should be empty", new Object[0]);
            return true;
        }
        if (bool.booleanValue() == kp1Var.m4851d()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && uy1.class == obj.getClass()) {
            uy1 uy1Var = (uy1) obj;
            gi2 gi2Var = uy1Var.f13056a;
            gi2 gi2Var2 = this.f13056a;
            if (gi2Var2 == null ? gi2Var != null : !gi2Var2.equals(gi2Var)) {
                return false;
            }
            Boolean bool = uy1Var.f13057b;
            Boolean bool2 = this.f13057b;
            if (bool2 != null) {
                return bool2.equals(bool);
            }
            if (bool == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        gi2 gi2Var = this.f13056a;
        int iHashCode = (gi2Var != null ? gi2Var.f4542a.hashCode() : 0) * 31;
        Boolean bool = this.f13057b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.f13057b;
        gi2 gi2Var = this.f13056a;
        if (gi2Var == null && bool == null) {
            return "Precondition{<none>}";
        }
        if (gi2Var != null) {
            return "Precondition{updateTime=" + gi2Var + "}";
        }
        if (bool == null) {
            iw2.m4262l("Invalid Precondition", new Object[0]);
            throw null;
        }
        return "Precondition{exists=" + bool + "}";
    }
}
