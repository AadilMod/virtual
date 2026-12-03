package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ff2 {

    /* JADX INFO: renamed from: a */
    public final ue1 f3912a;

    /* JADX INFO: renamed from: b */
    public final Object f3913b;

    public ff2(ue1 ue1Var, Object obj) {
        wx0.m8388l(ue1Var, "provider");
        this.f3912a = ue1Var;
        this.f3913b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ff2.class == obj.getClass()) {
            ff2 ff2Var = (ff2) obj;
            if (Objects.equals(this.f3912a, ff2Var.f3912a) && Objects.equals(this.f3913b, ff2Var.f3913b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f3912a, this.f3913b);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f3912a, "provider");
        y90VarM8980u.m8760d(this.f3913b, "config");
        return y90VarM8980u.toString();
    }
}
