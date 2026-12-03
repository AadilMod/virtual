package p000;

/* JADX INFO: renamed from: zq */
/* JADX INFO: loaded from: classes.dex */
public final class C1106zq extends ye3 {

    /* JADX INFO: renamed from: i */
    public final C0995wq f15702i;

    /* JADX INFO: renamed from: j */
    public Object f15703j;

    /* JADX INFO: renamed from: k */
    public boolean f15704k = false;

    public C1106zq(C0995wq c0995wq) {
        this.f15702i = c0995wq;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: r */
    public final void mo5548r(ak2 ak2Var, fn1 fn1Var) {
        boolean zM240f = ak2Var.m240f();
        C0995wq c0995wq = this.f15702i;
        if (!zM240f) {
            if (AbstractFutureC0478j0.f5908m.mo813c(c0995wq, null, new C1079z(new fk2(ak2Var, fn1Var)))) {
                C0995wq.m8304d(c0995wq, false);
                return;
            }
            return;
        }
        if (!this.f15704k) {
            if (AbstractFutureC0478j0.f5908m.mo813c(c0995wq, null, new C1079z(new fk2(ak2.f308m.m242h("No value received for unary call"), fn1Var)))) {
                C0995wq.m8304d(c0995wq, false);
            }
        }
        Object obj = this.f15703j;
        if (obj == null) {
            obj = AbstractFutureC0478j0.f5905d;
        }
        if (AbstractFutureC0478j0.f5908m.mo813c(c0995wq, null, obj)) {
            C0995wq.m8304d(c0995wq, false);
        }
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: v */
    public final void mo5550v(Object obj) {
        if (this.f15704k) {
            throw ak2.f308m.m242h("More than one value received for unary call").m238a();
        }
        this.f15703j = obj;
        this.f15704k = true;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: u */
    public final void mo5549u(fn1 fn1Var) {
    }
}
