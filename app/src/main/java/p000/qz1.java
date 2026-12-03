package p000;

/* JADX INFO: loaded from: classes.dex */
public final class qz1 extends e51 {

    /* JADX INFO: renamed from: a */
    public static final qz1 f11298a = new qz1();

    @Override // p000.e51
    /* JADX INFO: renamed from: a */
    public final String mo2589a() {
        throw new IllegalArgumentException("Can't get query definition on priority index!");
    }

    @Override // p000.e51
    /* JADX INFO: renamed from: b */
    public final boolean mo2590b(rr1 rr1Var) {
        return !rr1Var.mo1769f().isEmpty();
    }

    @Override // p000.e51
    /* JADX INFO: renamed from: c */
    public final zp1 mo2591c(C1067yo c1067yo, rr1 rr1Var) {
        return new zp1(c1067yo, new vk2("[PRIORITY-POST]", rr1Var));
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zp1 zp1Var = (zp1) obj;
        zp1 zp1Var2 = (zp1) obj2;
        rr1 rr1VarMo1769f = zp1Var.f15692b.mo1769f();
        rr1 rr1VarMo1769f2 = zp1Var2.f15692b.mo1769f();
        C1067yo c1067yo = zp1Var.f15691a;
        C1067yo c1067yo2 = zp1Var2.f15691a;
        int iCompareTo = rr1VarMo1769f.compareTo(rr1VarMo1769f2);
        return iCompareTo != 0 ? iCompareTo : c1067yo.compareTo(c1067yo2);
    }

    @Override // p000.e51
    /* JADX INFO: renamed from: d */
    public final zp1 mo2592d() {
        return mo2591c(C1067yo.f15061c, rr1.f11646i);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        return obj instanceof qz1;
    }

    public final int hashCode() {
        return 3155577;
    }

    public final String toString() {
        return "PriorityIndex";
    }
}
