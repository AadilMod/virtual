package p000;

/* JADX INFO: loaded from: classes.dex */
public final class uq2 implements u72, r72 {

    /* JADX INFO: renamed from: a */
    public final u72 f12948a;

    /* JADX INFO: renamed from: b */
    public final Object f12949b;

    /* JADX INFO: renamed from: c */
    public volatile lh2 f12950c;

    /* JADX INFO: renamed from: d */
    public volatile r72 f12951d;

    /* JADX INFO: renamed from: e */
    public int f12952e = 3;

    /* JADX INFO: renamed from: f */
    public int f12953f = 3;

    /* JADX INFO: renamed from: g */
    public boolean f12954g;

    public uq2(Object obj, u72 u72Var) {
        this.f12949b = obj;
        this.f12948a = u72Var;
    }

    @Override // p000.u72, p000.r72
    /* JADX INFO: renamed from: a */
    public final boolean mo5044a() {
        boolean z;
        synchronized (this.f12949b) {
            try {
                z = this.f12951d.mo5044a() || this.f12950c.mo5044a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: b */
    public final boolean mo5045b(r72 r72Var) {
        if (!(r72Var instanceof uq2)) {
            return false;
        }
        uq2 uq2Var = (uq2) r72Var;
        if (this.f12950c == null) {
            if (uq2Var.f12950c != null) {
                return false;
            }
        } else if (!this.f12950c.mo5045b(uq2Var.f12950c)) {
            return false;
        }
        if (this.f12951d == null) {
            return uq2Var.f12951d == null;
        }
        return this.f12951d.mo5045b(uq2Var.f12951d);
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: c */
    public final boolean mo6744c(r72 r72Var) {
        boolean z;
        synchronized (this.f12949b) {
            try {
                u72 u72Var = this.f12948a;
                z = (u72Var == null || u72Var.mo6744c(this)) && r72Var.equals(this.f12950c) && this.f12952e != 2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p000.r72
    public final void clear() {
        synchronized (this.f12949b) {
            this.f12954g = false;
            this.f12952e = 3;
            this.f12953f = 3;
            this.f12951d.clear();
            this.f12950c.clear();
        }
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: d */
    public final boolean mo6745d(r72 r72Var) {
        boolean z;
        synchronized (this.f12949b) {
            try {
                u72 u72Var = this.f12948a;
                z = (u72Var == null || u72Var.mo6745d(this)) && r72Var.equals(this.f12950c) && !mo5044a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: e */
    public final void mo6746e(r72 r72Var) {
        synchronized (this.f12949b) {
            try {
                if (!r72Var.equals(this.f12950c)) {
                    this.f12953f = 5;
                    return;
                }
                this.f12952e = 5;
                u72 u72Var = this.f12948a;
                if (u72Var != null) {
                    u72Var.mo6746e(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: f */
    public final boolean mo6747f(r72 r72Var) {
        boolean z;
        synchronized (this.f12949b) {
            try {
                u72 u72Var = this.f12948a;
                z = (u72Var == null || u72Var.mo6747f(this)) && (r72Var.equals(this.f12950c) || this.f12952e != 4);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: g */
    public final void mo6748g(r72 r72Var) {
        synchronized (this.f12949b) {
            try {
                if (r72Var.equals(this.f12951d)) {
                    this.f12953f = 4;
                    return;
                }
                this.f12952e = 4;
                u72 u72Var = this.f12948a;
                if (u72Var != null) {
                    u72Var.mo6748g(this);
                }
                if (!hl0.m3738c(this.f12953f)) {
                    this.f12951d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [u72] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // p000.u72
    public final u72 getRoot() {
        ?? root;
        synchronized (this.f12949b) {
            try {
                u72 u72Var = this.f12948a;
                this = this;
                if (u72Var != null) {
                    root = u72Var.getRoot();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: h */
    public final boolean mo5051h() {
        boolean z;
        synchronized (this.f12949b) {
            z = this.f12952e == 3;
        }
        return z;
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: i */
    public final void mo5052i() {
        synchronized (this.f12949b) {
            try {
                this.f12954g = true;
                try {
                    if (this.f12952e != 4 && this.f12953f != 1) {
                        this.f12953f = 1;
                        this.f12951d.mo5052i();
                    }
                    if (this.f12954g && this.f12952e != 1) {
                        this.f12952e = 1;
                        this.f12950c.mo5052i();
                    }
                    this.f12954g = false;
                } catch (Throwable th) {
                    this.f12954g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p000.r72
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f12949b) {
            z = true;
            if (this.f12952e != 1) {
                z = false;
            }
        }
        return z;
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: j */
    public final boolean mo5053j() {
        boolean z;
        synchronized (this.f12949b) {
            z = this.f12952e == 4;
        }
        return z;
    }

    @Override // p000.r72
    public final void pause() {
        synchronized (this.f12949b) {
            try {
                if (!hl0.m3738c(this.f12953f)) {
                    this.f12953f = 2;
                    this.f12951d.pause();
                }
                if (!hl0.m3738c(this.f12952e)) {
                    this.f12952e = 2;
                    this.f12950c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
