package p000;

/* JADX INFO: loaded from: classes.dex */
public final class rp0 extends AbstractC0532kh {

    /* JADX INFO: renamed from: f */
    public final InterfaceC1112zw f11626f;

    /* JADX INFO: renamed from: m */
    public final InterfaceC1112zw f11627m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC1008x2 f11628n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC1008x2 f11629o;

    public rp0(InterfaceC0739pv interfaceC0739pv, qm0 qm0Var, w11 w11Var, ae0 ae0Var, ae0 ae0Var2) {
        super(interfaceC0739pv);
        this.f11626f = qm0Var;
        this.f11627m = w11Var;
        this.f11628n = ae0Var;
        this.f11629o = ae0Var2;
    }

    @Override // p000.AbstractC0532kh, p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        if (this.f6784d) {
            return;
        }
        try {
            this.f11628n.run();
            this.f6784d = true;
            this.f6781a.mo1794a();
            try {
                this.f11629o.run();
            } catch (Throwable th) {
                lt2.m5156N(th);
                AbstractC0694on.m6246n(th);
            }
        } catch (Throwable th2) {
            m4779b(th2);
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (this.f6784d) {
            return;
        }
        int i = this.f6785e;
        InterfaceC0739pv interfaceC0739pv = this.f6781a;
        if (i != 0) {
            interfaceC0739pv.mo603e(null);
            return;
        }
        try {
            this.f11626f.accept(obj);
            interfaceC0739pv.mo603e(obj);
        } catch (Throwable th) {
            m4779b(th);
        }
    }

    @Override // p000.InterfaceC0739pv
    /* JADX INFO: renamed from: f */
    public final boolean mo604f(Object obj) {
        if (this.f6784d) {
            return false;
        }
        try {
            this.f11626f.accept(obj);
            return this.f6781a.mo604f(obj);
        } catch (Throwable th) {
            m4779b(th);
            return false;
        }
    }

    @Override // p000.AbstractC0532kh, p000.xq0
    public final void onError(Throwable th) {
        InterfaceC0739pv interfaceC0739pv = this.f6781a;
        if (this.f6784d) {
            AbstractC0694on.m6246n(th);
            return;
        }
        this.f6784d = true;
        try {
            this.f11627m.accept(th);
            interfaceC0739pv.onError(th);
        } catch (Throwable th2) {
            lt2.m5156N(th2);
            interfaceC0739pv.onError(new C1036xu(th, th2));
        }
        try {
            this.f11629o.run();
        } catch (Throwable th3) {
            lt2.m5156N(th3);
            AbstractC0694on.m6246n(th3);
        }
    }

    @Override // p000.dh2
    public final Object poll() throws Exception {
        InterfaceC1112zw interfaceC1112zw = this.f11627m;
        try {
            Object objPoll = this.f6783c.poll();
            InterfaceC1008x2 interfaceC1008x2 = this.f11629o;
            if (objPoll == null) {
                if (this.f6785e == 1) {
                    this.f11628n.run();
                    interfaceC1008x2.run();
                }
                return objPoll;
            }
            try {
                this.f11626f.accept(objPoll);
                interfaceC1008x2.run();
                return objPoll;
            } catch (Throwable th) {
                try {
                    lt2.m5156N(th);
                    try {
                        interfaceC1112zw.accept(th);
                        C1042y c1042y = kh0.f6786a;
                        if (th instanceof Exception) {
                            throw th;
                        }
                        throw th;
                    } catch (Throwable th2) {
                        throw new C1036xu(th, th2);
                    }
                } catch (Throwable th3) {
                    interfaceC1008x2.run();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            lt2.m5156N(th4);
            try {
                interfaceC1112zw.accept(th4);
                C1042y c1042y2 = kh0.f6786a;
                if (th4 instanceof Exception) {
                    throw th4;
                }
                throw th4;
            } catch (Throwable th5) {
                throw new C1036xu(th4, th5);
            }
        }
    }
}
