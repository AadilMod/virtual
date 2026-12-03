package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class x71 {

    /* JADX INFO: renamed from: a */
    public final String f14272a;

    public x71(String str) {
        this.f14272a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x71) {
            return gf2.m3360n(this.f14272a, ((x71) obj).f14272a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14272a});
    }

    public final String toString() {
        te0 te0Var = new te0(this);
        te0Var.m7515h(this.f14272a, "token");
        return te0Var.toString();
    }
}
