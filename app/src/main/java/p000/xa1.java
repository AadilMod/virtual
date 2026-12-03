package p000;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public abstract class xa1 implements va1 {

    /* JADX INFO: renamed from: a */
    public final Object f14306a;

    /* JADX INFO: renamed from: b */
    public final Object f14307b;

    /* JADX INFO: renamed from: c */
    public va1 f14308c;

    /* JADX INFO: renamed from: d */
    public final va1 f14309d;

    public xa1(Object obj, Object obj2, va1 va1Var, va1 va1Var2) {
        po2 po2Var = po2.f10422e;
        this.f14306a = obj;
        this.f14307b = obj2;
        this.f14308c = va1Var == null ? po2Var : va1Var;
        this.f14309d = va1Var2 == null ? po2Var : va1Var2;
    }

    /* JADX INFO: renamed from: a */
    public final xa1 m8516a() {
        va1 va1Var = this.f14308c;
        va1 va1VarMo6542c = va1Var.mo6542c(va1Var.mo6545i() ? 2 : 1, null, null);
        va1 va1Var2 = this.f14309d;
        return mo6542c(mo6545i() ? 2 : 1, va1VarMo6542c, va1Var2.mo6542c(va1Var2.mo6545i() ? 2 : 1, null, null));
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final xa1 mo6542c(int i, va1 va1Var, va1 va1Var2) {
        if (va1Var == null) {
            va1Var = this.f14308c;
        }
        if (va1Var2 == null) {
            va1Var2 = this.f14309d;
        }
        Object obj = this.f14306a;
        Object obj2 = this.f14307b;
        return i == 1 ? new wa1(obj, obj2, va1Var, va1Var2) : new ua1(obj, obj2, va1Var, va1Var2);
    }

    /* JADX INFO: renamed from: d */
    public abstract xa1 mo7670d(Object obj, Object obj2, va1 va1Var, va1 va1Var2);

    /* JADX INFO: renamed from: e */
    public final xa1 m8518e() {
        va1 va1Var = this.f14309d;
        if (va1Var.mo6545i() && !this.f14308c.mo6545i()) {
            this = (xa1) va1Var.mo6542c(mo7671g(), mo6542c(1, null, ((xa1) va1Var).f14308c), null);
        }
        if (this.f14308c.mo6545i() && ((xa1) this.f14308c).f14308c.mo6545i()) {
            this = this.m8521m();
        }
        return (this.f14308c.mo6545i() && this.f14309d.mo6545i()) ? this.m8516a() : this;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: f */
    public final va1 mo6543f() {
        return this.f14308c;
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo7671g();

    @Override // p000.va1
    public final Object getKey() {
        return this.f14306a;
    }

    @Override // p000.va1
    public final Object getValue() {
        return this.f14307b;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: h */
    public final va1 mo6544h(Object obj, Object obj2, Comparator comparator) {
        xa1 xa1VarMo7670d;
        int iCompare = comparator.compare(obj, this.f14306a);
        if (iCompare < 0) {
            xa1VarMo7670d = mo7670d(null, null, this.f14308c.mo6544h(obj, obj2, comparator), null);
        } else {
            xa1VarMo7670d = iCompare == 0 ? mo7670d(obj, obj2, null, null) : mo7670d(null, null, null, this.f14309d.mo6544h(obj, obj2, comparator));
        }
        return xa1VarMo7670d.m8518e();
    }

    @Override // p000.va1
    public final boolean isEmpty() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final xa1 m8519j() {
        xa1 xa1VarM8516a = m8516a();
        va1 va1Var = xa1VarM8516a.f14309d;
        if (!va1Var.mo6543f().mo6545i()) {
            return xa1VarM8516a;
        }
        xa1 xa1VarMo7670d = xa1VarM8516a.mo7670d(null, null, null, ((xa1) va1Var).m8521m());
        va1 va1Var2 = xa1VarMo7670d.f14309d;
        return ((xa1) va1Var2.mo6542c(xa1VarMo7670d.mo7671g(), xa1VarMo7670d.mo6542c(1, null, ((xa1) va1Var2).f14308c), null)).m8516a();
    }

    /* JADX INFO: renamed from: k */
    public final va1 m8520k() {
        if (this.f14308c.isEmpty()) {
            return po2.f10422e;
        }
        if (!this.f14308c.mo6545i() && !this.f14308c.mo6543f().mo6545i()) {
            this = m8519j();
        }
        return this.mo7670d(null, null, ((xa1) this.f14308c).m8520k(), null).m8518e();
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: l */
    public final va1 mo6547l() {
        return this.f14309d;
    }

    /* JADX INFO: renamed from: m */
    public final xa1 m8521m() {
        return (xa1) this.f14308c.mo6542c(mo7671g(), null, mo6542c(1, ((xa1) this.f14308c).f14309d, null));
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: n */
    public final void mo6548n(xk1 xk1Var) {
        this.f14308c.mo6548n(xk1Var);
        xk1Var.mo590I(this.f14306a, this.f14307b);
        this.f14309d.mo6548n(xk1Var);
    }

    /* JADX INFO: renamed from: o */
    public void mo7672o(xa1 xa1Var) {
        this.f14308c = xa1Var;
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: p */
    public final va1 mo6550p(Object obj, Comparator comparator) {
        xa1 xa1VarMo7670d;
        int iCompare = comparator.compare(obj, this.f14306a);
        va1 va1Var = this.f14308c;
        if (iCompare < 0) {
            if (!va1Var.isEmpty() && !this.f14308c.mo6545i() && !((xa1) this.f14308c).f14308c.mo6545i()) {
                this = m8519j();
            }
            xa1VarMo7670d = this.mo7670d(null, null, this.f14308c.mo6550p(obj, comparator), null);
        } else {
            if (va1Var.mo6545i()) {
                this = m8521m();
            }
            va1 va1Var2 = this.f14309d;
            if (!va1Var2.isEmpty() && !va1Var2.mo6545i() && !((xa1) va1Var2).f14308c.mo6545i()) {
                this = this.m8516a();
                if (this.f14308c.mo6543f().mo6545i()) {
                    this = this.m8521m().m8516a();
                }
            }
            va1 va1Var3 = this.f14309d;
            if (comparator.compare(obj, this.f14306a) == 0) {
                if (va1Var3.isEmpty()) {
                    return po2.f10422e;
                }
                va1 va1VarMo6551v = va1Var3.mo6551v();
                this = this.mo7670d(va1VarMo6551v.getKey(), va1VarMo6551v.getValue(), null, ((xa1) va1Var3).m8520k());
            }
            xa1VarMo7670d = this.mo7670d(null, null, null, this.f14309d.mo6550p(obj, comparator));
        }
        return xa1VarMo7670d.m8518e();
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: v */
    public final va1 mo6551v() {
        return this.f14308c.isEmpty() ? this : this.f14308c.mo6551v();
    }

    @Override // p000.va1
    /* JADX INFO: renamed from: z */
    public final va1 mo6553z() {
        va1 va1Var = this.f14309d;
        return va1Var.isEmpty() ? this : va1Var.mo6553z();
    }
}
