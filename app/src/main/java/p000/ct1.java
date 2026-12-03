package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ct1 implements jt1, v22 {

    /* JADX INFO: renamed from: a */
    public final jt1 f2558a;

    /* JADX INFO: renamed from: b */
    public ra0 f2559b;

    /* JADX INFO: renamed from: c */
    public v22 f2560c;

    /* JADX INFO: renamed from: d */
    public boolean f2561d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f2562e;

    /* JADX INFO: renamed from: f */
    public final Object f2563f;

    public ct1(jt1 jt1Var, Object obj, int i) {
        this.f2562e = i;
        this.f2558a = jt1Var;
        this.f2563f = obj;
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: a */
    public final void mo722a() {
        if (this.f2561d) {
            return;
        }
        this.f2561d = true;
        this.f2558a.mo722a();
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: b */
    public final void mo723b(ra0 ra0Var) {
        if (ua0.m7669t(this.f2559b, ra0Var)) {
            this.f2559b = ra0Var;
            if (ra0Var instanceof v22) {
                this.f2560c = (v22) ra0Var;
            }
            this.f2558a.mo723b(this);
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        this.f2559b.mo724c();
    }

    @Override // p000.dh2
    public final void clear() {
        this.f2560c.clear();
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: e */
    public final void mo725e(Object obj) {
        int i = this.f2562e;
        jt1 jt1Var = this.f2558a;
        Object obj2 = this.f2563f;
        switch (i) {
            case 0:
                try {
                    if (((b42) obj2).test(obj)) {
                        jt1Var.mo725e(obj);
                    }
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    this.f2559b.mo724c();
                    onError(th);
                    return;
                }
                break;
            default:
                if (!this.f2561d) {
                    try {
                        Object objApply = ((ku0) obj2).apply(obj);
                        xk1.m8604v(objApply, "The mapper function returned a null value.");
                        jt1Var.mo725e(objApply);
                    } catch (Throwable th2) {
                        lt2.m5156N(th2);
                        this.f2559b.mo724c();
                        onError(th2);
                    }
                    break;
                }
                break;
        }
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return this.f2560c.isEmpty();
    }

    @Override // p000.dh2
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p000.jt1
    public final void onError(Throwable th) {
        if (this.f2561d) {
            AbstractC0694on.m6246n(th);
        } else {
            this.f2561d = true;
            this.f2558a.onError(th);
        }
    }

    @Override // p000.dh2
    public final Object poll() {
        Object objPoll;
        int i = this.f2562e;
        Object obj = this.f2563f;
        switch (i) {
            case 0:
                break;
            default:
                Object objPoll2 = this.f2560c.poll();
                if (objPoll2 == null) {
                    return null;
                }
                Object objApply = ((ku0) obj).apply(objPoll2);
                xk1.m8604v(objApply, "The mapper function returned a null value.");
                return objApply;
        }
        do {
            objPoll = this.f2560c.poll();
            if (objPoll != null) {
            }
            return objPoll;
        } while (!((b42) obj).test(objPoll));
        return objPoll;
    }
}
