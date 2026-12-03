package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ua1 extends xa1 {

    /* JADX INFO: renamed from: e */
    public int f12716e;

    public ua1(Object obj, Object obj2, va1 va1Var, va1 va1Var2) {
        super(obj, obj2, va1Var, va1Var2);
        this.f12716e = -1;
    }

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
        return new ua1(obj, obj2, va1Var, va1Var2);
    }

    @Override // p000.xa1
    /* JADX INFO: renamed from: g */
    public final int mo7671g() {
        return 2;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: i */
    public final boolean mo6545i() {
        return false;
    }

    @Override // p000.xa1
    /* JADX INFO: renamed from: o */
    public final void mo7672o(xa1 xa1Var) {
        if (this.f12716e == -1) {
            this.f14308c = xa1Var;
        } else {
            C0933v1.m7860g("Can't set left after using size");
        }
    }

    @Override // p000.va1
    public final int size() {
        if (this.f12716e == -1) {
            this.f12716e = this.f14309d.size() + this.f14308c.size() + 1;
        }
        return this.f12716e;
    }
}
