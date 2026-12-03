package p000;

/* JADX INFO: loaded from: classes.dex */
public final class r31 extends l41 {

    /* JADX INFO: renamed from: c */
    public n31 f11353c;

    /* JADX INFO: renamed from: d */
    public C1045y2 f11354d;

    @Override // p000.l41
    /* JADX INFO: renamed from: a */
    public final n31 mo589a() {
        return this.f11353c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r31)) {
            return false;
        }
        r31 r31Var = (r31) obj;
        C1045y2 c1045y2 = r31Var.f11354d;
        if (hashCode() != r31Var.hashCode()) {
            return false;
        }
        C1045y2 c1045y3 = this.f11354d;
        return (c1045y3 != null || c1045y2 == null) && (c1045y3 == null || c1045y3.equals(c1045y2)) && this.f11353c.equals(r31Var.f11353c);
    }

    public final int hashCode() {
        C1045y2 c1045y2 = this.f11354d;
        return this.f11353c.f8173a.hashCode() + (c1045y2 != null ? c1045y2.hashCode() : 0);
    }
}
