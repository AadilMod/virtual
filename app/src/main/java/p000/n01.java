package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n01 {

    /* JADX INFO: renamed from: a */
    public final ue1 f8117a;

    /* JADX INFO: renamed from: b */
    public final Object f8118b;

    public n01(ue1 ue1Var, Object obj) {
        wx0.m8388l(ue1Var, "childFactory");
        this.f8117a = ue1Var;
        this.f8118b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n01)) {
            return false;
        }
        n01 n01Var = (n01) obj;
        return Objects.equals(this.f8117a, n01Var.f8117a) && Objects.equals(this.f8118b, n01Var.f8118b);
    }

    public final int hashCode() {
        return Objects.hash(this.f8117a, this.f8118b);
    }

    public final String toString() {
        y90 y90Var = new y90("GracefulSwitchLoadBalancer.Config");
        y90Var.m8760d(this.f8117a, "childFactory");
        y90Var.m8760d(this.f8118b, "childConfig");
        return y90Var.toString();
    }
}
