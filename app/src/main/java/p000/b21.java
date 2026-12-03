package p000;

import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b21 {

    /* JADX INFO: renamed from: a */
    public final int f1109a;

    /* JADX INFO: renamed from: b */
    public final long f1110b;

    /* JADX INFO: renamed from: c */
    public final a41 f1111c;

    public b21(int i, long j, Set set) {
        this.f1109a = i;
        this.f1110b = j;
        this.f1111c = a41.m56x(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b21.class != obj.getClass()) {
            return false;
        }
        b21 b21Var = (b21) obj;
        return this.f1109a == b21Var.f1109a && this.f1110b == b21Var.f1110b && Objects.equals(this.f1111c, b21Var.f1111c);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f1109a), Long.valueOf(this.f1110b), this.f1111c);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8763h("maxAttempts", String.valueOf(this.f1109a));
        y90VarM8980u.m8761f("hedgingDelayNanos", this.f1110b);
        y90VarM8980u.m8760d(this.f1111c, "nonFatalStatusCodes");
        return y90VarM8980u.toString();
    }
}
