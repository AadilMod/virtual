package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class f60 extends AbstractC0606mh {

    /* JADX INFO: renamed from: a */
    public final xq0 f3800a;

    /* JADX INFO: renamed from: b */
    public Object f3801b;

    public f60(xq0 xq0Var) {
        this.f3800a = xq0Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m2988c(Object obj) {
        int i = get();
        do {
            xq0 xq0Var = this.f3800a;
            if (i == 8) {
                this.f3801b = obj;
                lazySet(16);
                xq0Var.mo603e(obj);
                if (get() != 4) {
                    xq0Var.mo1794a();
                    return;
                }
                return;
            }
            if ((i & (-3)) != 0) {
                return;
            }
            if (i == 2) {
                lazySet(3);
                xq0Var.mo603e(obj);
                if (get() != 4) {
                    xq0Var.mo1794a();
                    return;
                }
                return;
            }
            this.f3801b = obj;
            if (compareAndSet(0, 1)) {
                return;
            } else {
                i = get();
            }
        } while (i != 4);
        this.f3801b = null;
    }

    @Override // p000.dh2
    public final void clear() {
        lazySet(32);
        this.f3801b = null;
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        Object obj;
        if (rm2.m7060q(j)) {
            do {
                int i = get();
                if ((i & (-2)) != 0) {
                    return;
                }
                if (i == 1) {
                    if (!compareAndSet(1, 3) || (obj = this.f3801b) == null) {
                        return;
                    }
                    this.f3801b = null;
                    xq0 xq0Var = this.f3800a;
                    xq0Var.mo603e(obj);
                    if (get() != 4) {
                        xq0Var.mo1794a();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return get() != 16;
    }

    public void onSuccess(Object obj) {
        m2988c(obj);
    }

    @Override // p000.dh2
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        Object obj = this.f3801b;
        this.f3801b = null;
        return obj;
    }

    @Override // p000.w22
    /* JADX INFO: renamed from: q */
    public final int mo2989q(int i) {
        lazySet(8);
        return 2;
    }
}
