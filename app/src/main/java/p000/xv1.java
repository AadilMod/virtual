package p000;

/* JADX INFO: loaded from: classes.dex */
public final class xv1 {

    /* JADX INFO: renamed from: a */
    public final Object f14599a;

    /* JADX INFO: renamed from: b */
    public final Object f14600b;

    public xv1(Object obj, Object obj2) {
        this.f14599a = obj;
        this.f14600b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xv1.class != obj.getClass()) {
            return false;
        }
        xv1 xv1Var = (xv1) obj;
        Object obj2 = xv1Var.f14599a;
        Object obj3 = this.f14599a;
        if (obj3 == null ? obj2 != null : !obj3.equals(obj2)) {
            return false;
        }
        Object obj4 = xv1Var.f14600b;
        Object obj5 = this.f14600b;
        return obj5 == null ? obj4 == null : obj5.equals(obj4);
    }

    public final int hashCode() {
        Object obj = this.f14599a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f14600b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "Pair(" + this.f14599a + "," + this.f14600b + ")";
    }
}
