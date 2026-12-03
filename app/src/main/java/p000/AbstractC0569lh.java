package p000;

/* JADX INFO: renamed from: lh */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0569lh implements xq0, x22 {

    /* JADX INFO: renamed from: a */
    public final xq0 f7236a;

    /* JADX INFO: renamed from: b */
    public lm2 f7237b;

    /* JADX INFO: renamed from: c */
    public x22 f7238c;

    /* JADX INFO: renamed from: d */
    public boolean f7239d;

    /* JADX INFO: renamed from: e */
    public int f7240e;

    public AbstractC0569lh(xq0 xq0Var) {
        this.f7236a = xq0Var;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public void mo1794a() {
        if (this.f7239d) {
            return;
        }
        this.f7239d = true;
        this.f7236a.mo1794a();
    }

    @Override // p000.lm2
    public final void cancel() {
        this.f7237b.cancel();
    }

    @Override // p000.dh2
    public final void clear() {
        this.f7238c.clear();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        this.f7237b.mo2348d(j);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7061s(this.f7237b, lm2Var)) {
            this.f7237b = lm2Var;
            if (lm2Var instanceof x22) {
                this.f7238c = (x22) lm2Var;
            }
            this.f7236a.mo1796g(this);
        }
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return this.f7238c.isEmpty();
    }

    @Override // p000.dh2
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p000.xq0
    public void onError(Throwable th) {
        if (this.f7239d) {
            AbstractC0694on.m6246n(th);
        } else {
            this.f7239d = true;
            this.f7236a.onError(th);
        }
    }

    @Override // p000.w22
    /* JADX INFO: renamed from: q */
    public int mo2989q(int i) {
        x22 x22Var = this.f7238c;
        if (x22Var == null || (i & 4) != 0) {
            return 0;
        }
        int iMo2989q = x22Var.mo2989q(i);
        if (iMo2989q == 0) {
            return iMo2989q;
        }
        this.f7240e = iMo2989q;
        return iMo2989q;
    }
}
