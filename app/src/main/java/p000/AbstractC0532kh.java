package p000;

/* JADX INFO: renamed from: kh */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0532kh implements InterfaceC0739pv, x22 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0739pv f6781a;

    /* JADX INFO: renamed from: b */
    public lm2 f6782b;

    /* JADX INFO: renamed from: c */
    public x22 f6783c;

    /* JADX INFO: renamed from: d */
    public boolean f6784d;

    /* JADX INFO: renamed from: e */
    public int f6785e;

    public AbstractC0532kh(InterfaceC0739pv interfaceC0739pv) {
        this.f6781a = interfaceC0739pv;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public void mo1794a() {
        if (this.f6784d) {
            return;
        }
        this.f6784d = true;
        this.f6781a.mo1794a();
    }

    /* JADX INFO: renamed from: b */
    public final void m4779b(Throwable th) {
        lt2.m5156N(th);
        this.f6782b.cancel();
        onError(th);
    }

    @Override // p000.lm2
    public final void cancel() {
        this.f6782b.cancel();
    }

    @Override // p000.dh2
    public final void clear() {
        this.f6783c.clear();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        this.f6782b.mo2348d(j);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7061s(this.f6782b, lm2Var)) {
            this.f6782b = lm2Var;
            if (lm2Var instanceof x22) {
                this.f6783c = (x22) lm2Var;
            }
            this.f6781a.mo1796g(this);
        }
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return this.f6783c.isEmpty();
    }

    @Override // p000.dh2
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p000.xq0
    public void onError(Throwable th) {
        if (this.f6784d) {
            AbstractC0694on.m6246n(th);
        } else {
            this.f6784d = true;
            this.f6781a.onError(th);
        }
    }

    @Override // p000.w22
    /* JADX INFO: renamed from: q */
    public int mo2989q(int i) {
        x22 x22Var = this.f6783c;
        if (x22Var == null || (i & 4) != 0) {
            return 0;
        }
        int iMo2989q = x22Var.mo2989q(i);
        if (iMo2989q == 0) {
            return iMo2989q;
        }
        this.f6785e = iMo2989q;
        return iMo2989q;
    }
}
