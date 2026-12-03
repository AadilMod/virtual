package p000;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class yq0 extends f60 implements xq0, lm2 {

    /* JADX INFO: renamed from: c */
    public lm2 f15086c;

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        m2988c(this.f3801b);
    }

    @Override // p000.lm2
    public final void cancel() {
        set(4);
        this.f3801b = null;
        this.f15086c.cancel();
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        Collection collection = (Collection) this.f3801b;
        if (collection != null) {
            collection.add(obj);
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7061s(this.f15086c, lm2Var)) {
            this.f15086c = lm2Var;
            this.f3800a.mo1796g(this);
            lm2Var.mo2348d(Long.MAX_VALUE);
        }
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        this.f3801b = null;
        this.f3800a.onError(th);
    }
}
