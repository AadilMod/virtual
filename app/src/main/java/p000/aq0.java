package p000;

/* JADX INFO: loaded from: classes.dex */
public final class aq0 extends AbstractC0569lh implements InterfaceC0739pv {

    /* JADX INFO: renamed from: f */
    public final vy1 f926f;

    public aq0(xq0 xq0Var, vy1 vy1Var) {
        super(xq0Var);
        this.f926f = vy1Var;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (mo604f(obj)) {
            return;
        }
        this.f7237b.mo2348d(1L);
    }

    @Override // p000.InterfaceC0739pv
    /* JADX INFO: renamed from: f */
    public final boolean mo604f(Object obj) {
        if (this.f7239d) {
            return false;
        }
        int i = this.f7240e;
        xq0 xq0Var = this.f7236a;
        if (i != 0) {
            xq0Var.mo603e(null);
            return true;
        }
        try {
            boolean zTest = this.f926f.test(obj);
            if (zTest) {
                xq0Var.mo603e(obj);
            }
            return zTest;
        } catch (Throwable th) {
            lt2.m5156N(th);
            this.f7237b.cancel();
            onError(th);
            return true;
        }
    }

    @Override // p000.dh2
    public final Object poll() {
        x22 x22Var = this.f7238c;
        while (true) {
            Object objPoll = x22Var.poll();
            if (objPoll == null) {
                return null;
            }
            if (this.f926f.test(objPoll)) {
                return objPoll;
            }
            if (this.f7240e == 2) {
                x22Var.mo2348d(1L);
            }
        }
    }
}
