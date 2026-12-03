package p000;

/* JADX INFO: loaded from: classes.dex */
public final class vu1 implements d12 {

    /* JADX INFO: renamed from: c */
    public static final pt1 f13549c = new pt1(1);

    /* JADX INFO: renamed from: d */
    public static final C0850su f13550d = new C0850su(5);

    /* JADX INFO: renamed from: a */
    public c60 f13551a;

    /* JADX INFO: renamed from: b */
    public volatile d12 f13552b;

    public vu1(pt1 pt1Var, d12 d12Var) {
        this.f13551a = pt1Var;
        this.f13552b = d12Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m8043a(c60 c60Var) {
        d12 d12Var;
        d12 d12Var2;
        d12 d12Var3 = this.f13552b;
        C0850su c0850su = f13550d;
        if (d12Var3 != c0850su) {
            c60Var.mo918a(d12Var3);
            return;
        }
        synchronized (this) {
            d12Var = this.f13552b;
            if (d12Var != c0850su) {
                d12Var2 = d12Var;
            } else {
                this.f13551a = new C0058b5(22, this.f13551a, c60Var);
                d12Var2 = null;
            }
        }
        if (d12Var2 != null) {
            c60Var.mo918a(d12Var);
        }
    }

    @Override // p000.d12
    public final Object get() {
        return this.f13552b.get();
    }
}
