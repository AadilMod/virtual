package p000;

/* JADX INFO: loaded from: classes.dex */
public final class wa1 extends xa1 {
    @Override // p000.xa1
    /* JADX INFO: renamed from: d */
    public final xa1 mo7670d(Object obj, Object obj2, va1 va1Var, va1 va1Var2) {
        if (obj == null) {
            obj = this.f14306a;
        }
        if (obj2 == null) {
            obj2 = this.f14307b;
        }
        if (va1Var == null) {
            va1Var = this.f14308c;
        }
        if (va1Var2 == null) {
            va1Var2 = this.f14309d;
        }
        return new wa1(obj, obj2, va1Var, va1Var2);
    }

    @Override // p000.xa1
    /* JADX INFO: renamed from: g */
    public final int mo7671g() {
        return 1;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: i */
    public final boolean mo6545i() {
        return true;
    }

    @Override // p000.va1
    public final int size() {
        return this.f14309d.size() + this.f14308c.size() + 1;
    }
}
