package p000;

import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ca2 {

    /* JADX INFO: renamed from: a */
    public final int f1631a;

    /* JADX INFO: renamed from: b */
    public final long f1632b;

    /* JADX INFO: renamed from: c */
    public final long f1633c;

    /* JADX INFO: renamed from: d */
    public final double f1634d;

    /* JADX INFO: renamed from: e */
    public final Long f1635e;

    /* JADX INFO: renamed from: f */
    public final a41 f1636f;

    public ca2(int i, long j, long j2, double d, Long l, Set set) {
        this.f1631a = i;
        this.f1632b = j;
        this.f1633c = j2;
        this.f1634d = d;
        this.f1635e = l;
        this.f1636f = a41.m56x(set);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ca2)) {
            return false;
        }
        ca2 ca2Var = (ca2) obj;
        return this.f1631a == ca2Var.f1631a && this.f1632b == ca2Var.f1632b && this.f1633c == ca2Var.f1633c && Double.compare(this.f1634d, ca2Var.f1634d) == 0 && Objects.equals(this.f1635e, ca2Var.f1635e) && Objects.equals(this.f1636f, ca2Var.f1636f);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f1631a), Long.valueOf(this.f1632b), Long.valueOf(this.f1633c), Double.valueOf(this.f1634d), this.f1635e, this.f1636f);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8763h("maxAttempts", String.valueOf(this.f1631a));
        y90VarM8980u.m8761f("initialBackoffNanos", this.f1632b);
        y90VarM8980u.m8761f("maxBackoffNanos", this.f1633c);
        y90VarM8980u.m8763h("backoffMultiplier", String.valueOf(this.f1634d));
        y90VarM8980u.m8760d(this.f1635e, "perAttemptRecvTimeoutNanos");
        y90VarM8980u.m8760d(this.f1636f, "retryableStatusCodes");
        return y90VarM8980u.toString();
    }
}
