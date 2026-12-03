package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class zc0 implements qe2, ad0 {

    /* JADX INFO: renamed from: a */
    public final qe2 f15380a;

    /* JADX INFO: renamed from: b */
    public final int f15381b;

    public zc0(qe2 qe2Var, int i) {
        qe2Var.getClass();
        this.f15380a = qe2Var;
        this.f15381b = i;
        if (i >= 0) {
            return;
        }
        C0933v1.m7855b(i, 46, "count must be non-negative, but was ");
        throw null;
    }

    @Override // p000.ad0
    /* JADX INFO: renamed from: a */
    public final qe2 mo145a(int i) {
        int i2 = this.f15381b + i;
        return i2 < 0 ? new zc0(this, i) : new zc0(this.f15380a, i2);
    }

    @Override // p000.qe2
    public final Iterator iterator() {
        return new C0589m0(this);
    }
}
