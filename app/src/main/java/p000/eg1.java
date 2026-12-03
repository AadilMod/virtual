package p000;

/* JADX INFO: loaded from: classes.dex */
public final class eg1 extends lb1 {

    /* JADX INFO: renamed from: c */
    public final long f3490c;

    public eg1(Long l, rr1 rr1Var) {
        super(rr1Var);
        this.f3490c = l.longValue();
    }

    @Override // p000.lb1
    /* JADX INFO: renamed from: a */
    public final int mo2640a(lb1 lb1Var) {
        long j = this.f3490c;
        long j2 = ((eg1) lb1Var).f3490c;
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    @Override // p000.lb1
    /* JADX INFO: renamed from: d */
    public final int mo2641d() {
        return 3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eg1)) {
            return false;
        }
        eg1 eg1Var = (eg1) obj;
        return this.f3490c == eg1Var.f3490c && this.f7167a.equals(eg1Var.f7167a);
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: g */
    public final rr1 mo1770g(rr1 rr1Var) {
        return new eg1(Long.valueOf(this.f3490c), rr1Var);
    }

    @Override // p000.rr1
    public final Object getValue() {
        return Long.valueOf(this.f3490c);
    }

    public final int hashCode() {
        long j = this.f3490c;
        return this.f7167a.hashCode() + ((int) (j ^ (j >>> 32)));
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: i */
    public final String mo1772i(int i) {
        return m5011q(i).concat("number:").concat(mb1.m5303g(this.f3490c));
    }
}
