package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bp1 {

    /* JADX INFO: renamed from: a */
    public Class f1373a;

    /* JADX INFO: renamed from: b */
    public Class f1374b;

    /* JADX INFO: renamed from: c */
    public Class f1375c;

    public bp1(Class cls, Class cls2, Class cls3) {
        this.f1373a = cls;
        this.f1374b = cls2;
        this.f1375c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bp1.class != obj.getClass()) {
            return false;
        }
        bp1 bp1Var = (bp1) obj;
        return this.f1373a.equals(bp1Var.f1373a) && this.f1374b.equals(bp1Var.f1374b) && iw2.m4255d(this.f1375c, bp1Var.f1375c);
    }

    public final int hashCode() {
        int iHashCode = (this.f1374b.hashCode() + (this.f1373a.hashCode() * 31)) * 31;
        Class cls = this.f1375c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f1373a + ", second=" + this.f1374b + '}';
    }
}
