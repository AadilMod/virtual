package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class w53 {

    /* JADX INFO: renamed from: a */
    public final C0864t6 f13715a;

    /* JADX INFO: renamed from: b */
    public final rj0 f13716b;

    public /* synthetic */ w53(C0864t6 c0864t6, rj0 rj0Var) {
        this.f13715a = c0864t6;
        this.f13716b = rj0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w53)) {
            return false;
        }
        w53 w53Var = (w53) obj;
        return gf2.m3360n(this.f13715a, w53Var.f13715a) && gf2.m3360n(this.f13716b, w53Var.f13716b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13715a, this.f13716b});
    }

    public final String toString() {
        te0 te0Var = new te0(this);
        te0Var.m7515h(this.f13715a, "key");
        te0Var.m7515h(this.f13716b, "feature");
        return te0Var.toString();
    }
}
