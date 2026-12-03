package p000;

/* JADX INFO: loaded from: classes.dex */
public final class vk2 extends lb1 {

    /* JADX INFO: renamed from: c */
    public final String f13405c;

    public vk2(String str, rr1 rr1Var) {
        super(rr1Var);
        this.f13405c = str;
    }

    @Override // p000.lb1
    /* JADX INFO: renamed from: a */
    public final int mo2640a(lb1 lb1Var) {
        return this.f13405c.compareTo(((vk2) lb1Var).f13405c);
    }

    @Override // p000.lb1
    /* JADX INFO: renamed from: d */
    public final int mo2641d() {
        return 4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vk2)) {
            return false;
        }
        vk2 vk2Var = (vk2) obj;
        return this.f13405c.equals(vk2Var.f13405c) && this.f7167a.equals(vk2Var.f7167a);
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: g */
    public final rr1 mo1770g(rr1 rr1Var) {
        return new vk2(this.f13405c, rr1Var);
    }

    @Override // p000.rr1
    public final Object getValue() {
        return this.f13405c;
    }

    public final int hashCode() {
        return this.f7167a.hashCode() + this.f13405c.hashCode();
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: i */
    public final String mo1772i(int i) {
        int iM5079t = li2.m5079t(i);
        String str = this.f13405c;
        if (iM5079t == 0) {
            return m5011q(i) + "string:" + str;
        }
        if (iM5079t != 1) {
            pt1.m6581o("Invalid hash version for string node: ".concat(hl0.m3748m(i)));
            return null;
        }
        return m5011q(i) + "string:" + mb1.m5318z(str);
    }
}
