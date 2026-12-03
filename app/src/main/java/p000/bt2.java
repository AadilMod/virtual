package p000;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class bt2 implements at2 {

    /* JADX INFO: renamed from: a */
    public final Set f1444a;

    /* JADX INFO: renamed from: b */
    public final C0104cf f1445b;

    /* JADX INFO: renamed from: c */
    public final dt2 f1446c;

    public bt2(Set set, C0104cf c0104cf, dt2 dt2Var) {
        this.f1444a = set;
        this.f1445b = c0104cf;
        this.f1446c = dt2Var;
    }

    /* JADX INFO: renamed from: a */
    public final ry0 m1197a(String str, uf0 uf0Var, ks2 ks2Var) {
        Set set = this.f1444a;
        if (set.contains(uf0Var)) {
            return new ry0(this.f1445b, str, uf0Var, ks2Var, this.f1446c, 7);
        }
        p41.m6410j("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{uf0Var, set});
        return null;
    }
}
