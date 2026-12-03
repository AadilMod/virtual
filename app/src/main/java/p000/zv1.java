package p000;

/* JADX INFO: loaded from: classes.dex */
public final class zv1 {

    /* JADX INFO: renamed from: a */
    public m72 f15749a;

    /* JADX INFO: renamed from: b */
    public iw1 f15750b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zv1.class != obj.getClass()) {
            return false;
        }
        zv1 zv1Var = (zv1) obj;
        if (this.f15749a.equals(zv1Var.f15749a)) {
            return this.f15750b.equals(zv1Var.f15750b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15750b.hashCode() + (this.f15749a.hashCode() * 31);
    }
}
