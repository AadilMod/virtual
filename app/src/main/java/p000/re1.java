package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class re1 {

    /* JADX INFO: renamed from: a */
    public final List f11486a;

    /* JADX INFO: renamed from: b */
    public final C0490jc f11487b;

    /* JADX INFO: renamed from: c */
    public final Object f11488c;

    public re1(List list, C0490jc c0490jc, Object obj) {
        wx0.m8388l(list, "addresses");
        this.f11486a = Collections.unmodifiableList(new ArrayList(list));
        wx0.m8388l(c0490jc, "attributes");
        this.f11487b = c0490jc;
        this.f11488c = obj;
    }

    /* JADX INFO: renamed from: a */
    public final s31 m6979a() {
        s31 s31Var = new s31(6);
        C0490jc c0490jc = C0490jc.f6117b;
        s31Var.f11802c = this.f11486a;
        s31Var.f11801b = this.f11487b;
        s31Var.f11803d = this.f11488c;
        return s31Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof re1)) {
            return false;
        }
        re1 re1Var = (re1) obj;
        return Objects.equals(this.f11486a, re1Var.f11486a) && Objects.equals(this.f11487b, re1Var.f11487b) && Objects.equals(this.f11488c, re1Var.f11488c);
    }

    public final int hashCode() {
        return Objects.hash(this.f11486a, this.f11487b, this.f11488c);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f11486a, "addresses");
        y90VarM8980u.m8760d(this.f11488c, "loadBalancingPolicyConfig");
        y90VarM8980u.m8760d(this.f11487b, "attributes");
        return y90VarM8980u.toString();
    }
}
