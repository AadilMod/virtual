package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class ts1 implements gs2 {

    /* JADX INFO: renamed from: a */
    public final gx2 f12517a;

    public ts1(gx2 gx2Var) {
        iw2.m4271v(rx2.m7111H(gx2Var), "NumericTransformOperation expects a numeric operand", new Object[0]);
        this.f12517a = gx2Var;
    }

    @Override // p000.gs2
    /* JADX INFO: renamed from: c */
    public gx2 mo1034c(gx2 gx2Var) {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f12517a.equals(((ts1) obj).f12517a);
    }

    public final int hashCode() {
        return this.f12517a.hashCode() + (getClass().hashCode() * 31);
    }

    @Override // p000.gs2
    /* JADX INFO: renamed from: a */
    public final gx2 mo1032a(gx2 gx2Var, gx2 gx2Var2) {
        return gx2Var2;
    }
}
