package p000;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g60 extends lb1 {

    /* JADX INFO: renamed from: c */
    public final Map f4374c;

    public g60(Map map, rr1 rr1Var) {
        super(rr1Var);
        this.f4374c = map;
    }

    @Override // p000.lb1
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ int mo2640a(lb1 lb1Var) {
        return 0;
    }

    @Override // p000.lb1
    /* JADX INFO: renamed from: d */
    public final int mo2641d() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g60)) {
            return false;
        }
        g60 g60Var = (g60) obj;
        return this.f4374c.equals(g60Var.f4374c) && this.f7167a.equals(g60Var.f7167a);
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: g */
    public final rr1 mo1770g(rr1 rr1Var) {
        mb1.m5311s(cy0.m2060A(rr1Var));
        return new g60(this.f4374c, rr1Var);
    }

    @Override // p000.rr1
    public final Object getValue() {
        return this.f4374c;
    }

    public final int hashCode() {
        return this.f7167a.hashCode() + this.f4374c.hashCode();
    }

    @Override // p000.rr1
    /* JADX INFO: renamed from: i */
    public final String mo1772i(int i) {
        return m5011q(i) + "deferredValue:" + this.f4374c;
    }
}
