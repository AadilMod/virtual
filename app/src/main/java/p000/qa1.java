package p000;

/* JADX INFO: loaded from: classes.dex */
public final class qa1 extends e51 {

    /* JADX INFO: renamed from: a */
    public static final qa1 f10821a = new qa1();

    @Override // p000.e51
    /* JADX INFO: renamed from: a */
    public final String mo2589a() {
        return ".key";
    }

    @Override // p000.e51
    /* JADX INFO: renamed from: b */
    public final boolean mo2590b(rr1 rr1Var) {
        return true;
    }

    @Override // p000.e51
    /* JADX INFO: renamed from: c */
    public final zp1 mo2591c(C1067yo c1067yo, rr1 rr1Var) {
        mb1.m5311s(rr1Var instanceof vk2);
        return new zp1(C1067yo.m8899c((String) rr1Var.getValue()), jf0.f6169e);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((zp1) obj).f15691a.compareTo(((zp1) obj2).f15691a);
    }

    @Override // p000.e51
    /* JADX INFO: renamed from: d */
    public final zp1 mo2592d() {
        return zp1.f15690d;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        return obj instanceof qa1;
    }

    public final int hashCode() {
        return 37;
    }

    public final String toString() {
        return "KeyIndex";
    }
}
