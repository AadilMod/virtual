package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ux1 {

    /* JADX INFO: renamed from: a */
    public final C0499jl f13026a;

    /* JADX INFO: renamed from: b */
    public final fn1 f13027b;

    /* JADX INFO: renamed from: c */
    public final pn1 f13028c;

    /* JADX INFO: renamed from: d */
    public final pe1 f13029d;

    public ux1(pn1 pn1Var, fn1 fn1Var, C0499jl c0499jl, pe1 pe1Var) {
        wx0.m8388l(pn1Var, "method");
        this.f13028c = pn1Var;
        wx0.m8388l(fn1Var, "headers");
        this.f13027b = fn1Var;
        wx0.m8388l(c0499jl, "callOptions");
        this.f13026a = c0499jl;
        wx0.m8388l(pe1Var, "pickDetailsConsumer");
        this.f13029d = pe1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ux1.class == obj.getClass()) {
            ux1 ux1Var = (ux1) obj;
            if (this.f13026a == ux1Var.f13026a && this.f13027b == ux1Var.f13027b && this.f13028c == ux1Var.f13028c && Objects.equals(this.f13029d, ux1Var.f13029d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f13026a, this.f13027b, this.f13028c, this.f13029d);
    }

    public final String toString() {
        return "[method=" + this.f13028c + " headers=" + this.f13027b + " callOptions=" + this.f13026a + "]";
    }
}
