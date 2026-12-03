package p000;

/* JADX INFO: loaded from: classes.dex */
public final class sp0 extends AbstractC0569lh {

    /* JADX INFO: renamed from: f */
    public final InterfaceC1112zw f12083f;

    /* JADX INFO: renamed from: m */
    public final InterfaceC1112zw f12084m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC1008x2 f12085n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC1008x2 f12086o;

    public sp0(xq0 xq0Var, qm0 qm0Var, w11 w11Var, ae0 ae0Var, ae0 ae0Var2) {
        super(xq0Var);
        this.f12083f = qm0Var;
        this.f12084m = w11Var;
        this.f12085n = ae0Var;
        this.f12086o = ae0Var2;
    }

    @Override // p000.AbstractC0569lh, p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        if (this.f7239d) {
            return;
        }
        try {
            this.f12085n.run();
            this.f7239d = true;
            this.f7236a.mo1794a();
            try {
                this.f12086o.run();
            } catch (Throwable th) {
                lt2.m5156N(th);
                AbstractC0694on.m6246n(th);
            }
        } catch (Throwable th2) {
            lt2.m5156N(th2);
            this.f7237b.cancel();
            onError(th2);
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (this.f7239d) {
            return;
        }
        int i = this.f7240e;
        xq0 xq0Var = this.f7236a;
        if (i != 0) {
            xq0Var.mo603e(null);
            return;
        }
        try {
            this.f12083f.accept(obj);
            xq0Var.mo603e(obj);
        } catch (Throwable th) {
            lt2.m5156N(th);
            this.f7237b.cancel();
            onError(th);
        }
    }

    @Override // p000.AbstractC0569lh, p000.xq0
    public final void onError(Throwable th) {
        xq0 xq0Var = this.f7236a;
        if (this.f7239d) {
            AbstractC0694on.m6246n(th);
            return;
        }
        this.f7239d = true;
        try {
            this.f12084m.accept(th);
            xq0Var.onError(th);
        } catch (Throwable th2) {
            lt2.m5156N(th2);
            xq0Var.onError(new C1036xu(th, th2));
        }
        try {
            this.f12086o.run();
        } catch (Throwable th3) {
            lt2.m5156N(th3);
            AbstractC0694on.m6246n(th3);
        }
    }

    @Override // p000.dh2
    public final Object poll() throws Exception {
        InterfaceC1112zw interfaceC1112zw = this.f12084m;
        try {
            Object objPoll = this.f7238c.poll();
            InterfaceC1008x2 interfaceC1008x2 = this.f12086o;
            if (objPoll == null) {
                if (this.f7240e == 1) {
                    this.f12085n.run();
                    interfaceC1008x2.run();
                }
                return objPoll;
            }
            try {
                this.f12083f.accept(objPoll);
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
