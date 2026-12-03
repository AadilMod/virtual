package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class up1 {

    /* JADX INFO: renamed from: a */
    public final ak2 f12912a;

    /* JADX INFO: renamed from: b */
    public final Object f12913b;

    public up1(ak2 ak2Var) {
        this.f12913b = null;
        wx0.m8388l(ak2Var, "status");
        this.f12912a = ak2Var;
        wx0.m8382f(ak2Var, "cannot use OK status: %s", !ak2Var.m240f());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && up1.class == obj.getClass()) {
            up1 up1Var = (up1) obj;
            if (Objects.equals(this.f12912a, up1Var.f12912a) && Objects.equals(this.f12913b, up1Var.f12913b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f12912a, this.f12913b);
    }

    public final String toString() {
        Object obj = this.f12913b;
        if (obj != null) {
            y90 y90VarM8980u = yx0.m8980u(this);
            y90VarM8980u.m8760d(obj, "config");
            return y90VarM8980u.toString();
        }
        y90 y90VarM8980u2 = yx0.m8980u(this);
        y90VarM8980u2.m8760d(this.f12912a, "error");
        return y90VarM8980u2.toString();
    }

    public up1(Object obj) {
        this.f12913b = obj;
        this.f12912a = null;
    }
}
