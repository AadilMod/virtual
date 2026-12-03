package p000;

/* JADX INFO: loaded from: classes.dex */
public final class zp1 {

    /* JADX INFO: renamed from: c */
    public static final zp1 f15689c = new zp1(C1067yo.f15060b, jf0.f6169e);

    /* JADX INFO: renamed from: d */
    public static final zp1 f15690d = new zp1(C1067yo.f15061c, rr1.f11646i);

    /* JADX INFO: renamed from: a */
    public final C1067yo f15691a;

    /* JADX INFO: renamed from: b */
    public final rr1 f15692b;

    public zp1(C1067yo c1067yo, rr1 rr1Var) {
        this.f15691a = c1067yo;
        this.f15692b = rr1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zp1.class != obj.getClass()) {
            return false;
        }
        zp1 zp1Var = (zp1) obj;
        return this.f15691a.equals(zp1Var.f15691a) && this.f15692b.equals(zp1Var.f15692b);
    }

    public final int hashCode() {
        return this.f15692b.hashCode() + (this.f15691a.f15063a.hashCode() * 31);
    }

    public final String toString() {
        return "NamedNode{name=" + this.f15691a + ", node=" + this.f15692b + '}';
    }
}
