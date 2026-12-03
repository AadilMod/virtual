package p000;

/* JADX INFO: loaded from: classes.dex */
public final class kp2 extends iw2 {

    /* JADX INFO: renamed from: n */
    public final ap2 f6896n;

    public kp2(ap2 ap2Var) {
        ap2Var.getClass();
        this.f6896n = ap2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kp2) && mb1.m5298b(this.f6896n, ((kp2) obj).f6896n);
    }

    public final int hashCode() {
        return this.f6896n.hashCode();
    }

    public final String toString() {
        return "TargetWrapper(target=" + this.f6896n + ')';
    }
}
