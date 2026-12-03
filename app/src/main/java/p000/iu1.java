package p000;

/* JADX INFO: loaded from: classes.dex */
public final class iu1 {

    /* JADX INFO: renamed from: a */
    public final y90 f5817a;

    /* JADX INFO: renamed from: b */
    public final hc1 f5818b;

    public iu1(y90 y90Var, hc1 hc1Var) {
        y90Var.getClass();
        this.f5817a = y90Var;
        this.f5818b = hc1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iu1)) {
            return false;
        }
        iu1 iu1Var = (iu1) obj;
        return mb1.m5298b(this.f5817a, iu1Var.f5817a) && this.f5818b.equals(iu1Var.f5818b);
    }

    public final int hashCode() {
        return this.f5818b.hashCode() + (this.f5817a.hashCode() * 31);
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.f5817a + ", owner=" + this.f5818b + ')';
    }
}
