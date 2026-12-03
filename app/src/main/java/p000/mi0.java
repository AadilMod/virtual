package p000;

/* JADX INFO: loaded from: classes.dex */
public final class mi0 extends ni0 {

    /* JADX INFO: renamed from: a */
    public final gx2 f7813a;

    public mi0(gx2 gx2Var) {
        gx2Var.getClass();
        this.f7813a = gx2Var;
    }

    @Override // p000.ni0
    /* JADX INFO: renamed from: a */
    public final String mo4133a() {
        return "cst(" + rx2.m7115a(this.f7813a) + ')';
    }

    @Override // p000.ni0
    /* JADX INFO: renamed from: b */
    public final vt0 mo4134b(po2 po2Var) {
        return new C0782r(this, 6);
    }

    @Override // p000.ni0
    /* JADX INFO: renamed from: c */
    public final gx2 mo4135c(z42 z42Var) {
        return this.f7813a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mi0)) {
            return false;
        }
        return mb1.m5298b(this.f7813a, ((mi0) obj).f7813a);
    }

    public final int hashCode() {
        return this.f7813a.hashCode();
    }

    public final String toString() {
        return mo4133a();
    }
}
