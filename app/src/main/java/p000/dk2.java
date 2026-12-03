package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class dk2 {

    /* JADX INFO: renamed from: a */
    public final ak2 f3027a;

    /* JADX INFO: renamed from: b */
    public final Object f3028b;

    public dk2(ak2 ak2Var, Object obj) {
        this.f3027a = ak2Var;
        this.f3028b = obj;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2275a() {
        return this.f3027a == null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dk2)) {
            return false;
        }
        dk2 dk2Var = (dk2) obj;
        if (m2275a() != dk2Var.m2275a()) {
            return false;
        }
        return m2275a() ? Objects.equals(this.f3028b, dk2Var.f3028b) : Objects.equals(this.f3027a, dk2Var.f3027a);
    }

    public final int hashCode() {
        return Objects.hash(this.f3027a, this.f3028b);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        ak2 ak2Var = this.f3027a;
        if (ak2Var == null) {
            y90VarM8980u.m8760d(this.f3028b, "value");
        } else {
            y90VarM8980u.m8760d(ak2Var, "error");
        }
        return y90VarM8980u.toString();
    }
}
