package p000;

/* JADX INFO: loaded from: classes.dex */
public final class lq0 extends AbstractC0569lh {

    /* JADX INFO: renamed from: f */
    public final ku0 f7417f;

    public lq0(xq0 xq0Var, w73 w73Var) {
        super(xq0Var);
        this.f7417f = w73Var;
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
            Object objApply = this.f7417f.apply(obj);
            xk1.m8604v(objApply, "The mapper function returned a null value.");
            xq0Var.mo603e(objApply);
        } catch (Throwable th) {
            lt2.m5156N(th);
            this.f7237b.cancel();
            onError(th);
        }
    }

    @Override // p000.dh2
    public final Object poll() {
        Object objPoll = this.f7238c.poll();
        if (objPoll == null) {
            return null;
        }
        Object objApply = this.f7417f.apply(objPoll);
        xk1.m8604v(objApply, "The mapper function returned a null value.");
        return objApply;
    }
}
