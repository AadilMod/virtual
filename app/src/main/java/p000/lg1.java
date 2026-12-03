package p000;

/* JADX INFO: loaded from: classes.dex */
public final class lg1 implements ly1 {

    /* JADX INFO: renamed from: a */
    public final mg1 f7230a;

    /* JADX INFO: renamed from: b */
    public int f7231b;

    /* JADX INFO: renamed from: c */
    public Class f7232c;

    public lg1(mg1 mg1Var) {
        this.f7230a = mg1Var;
    }

    @Override // p000.ly1
    /* JADX INFO: renamed from: a */
    public final void mo5040a() {
        this.f7230a.m5865l(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lg1) {
            lg1 lg1Var = (lg1) obj;
            if (this.f7231b == lg1Var.f7231b && this.f7232c == lg1Var.f7232c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f7231b * 31;
        Class cls = this.f7232c;
        return i + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.f7231b + "array=" + this.f7232c + '}';
    }
}
