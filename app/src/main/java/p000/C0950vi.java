package p000;

/* JADX INFO: renamed from: vi */
/* JADX INFO: loaded from: classes.dex */
public final class C0950vi extends lb1 {

    /* JADX INFO: renamed from: c */
    public final boolean f13393c;

    public C0950vi(Boolean bool, rr1 rr1Var) {
        super(rr1Var);
        this.f13393c = bool.booleanValue();
    }

    @Override // p000.lb1
    /* JADX INFO: renamed from: a */
    public final int mo2640a(lb1 lb1Var) {
        boolean z = ((C0950vi) lb1Var).f13393c;
        boolean z2 = this.f13393c;
        if (z2 == z) {
            return 0;
        }
        return z2 ? 1 : -1;
    }

    @Override // p000.lb1
    /* JADX INFO: renamed from: d */
    public final int mo2641d() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0950vi)) {
            return false;
        }
        C0950vi c0950vi = (C0950vi) obj;
        return this.f13393c == c0950vi.f13393c && this.f7167a.equals(c0950vi.f7167a);
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: g */
    public final rr1 mo1770g(rr1 rr1Var) {
        return new C0950vi(Boolean.valueOf(this.f13393c), rr1Var);
    }

    @Override // p000.rr1
    public final Object getValue() {
        return Boolean.valueOf(this.f13393c);
    }

    public final int hashCode() {
        return this.f7167a.hashCode() + (this.f13393c ? 1 : 0);
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: i */
    public final String mo1772i(int i) {
        return m5011q(i) + "boolean:" + this.f13393c;
    }
}
