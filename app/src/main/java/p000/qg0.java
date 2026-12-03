package p000;

/* JADX INFO: loaded from: classes.dex */
public final class qg0 implements u72, r72 {

    /* JADX INFO: renamed from: a */
    public final Object f10901a;

    /* JADX INFO: renamed from: b */
    public final u72 f10902b;

    /* JADX INFO: renamed from: c */
    public volatile r72 f10903c;

    /* JADX INFO: renamed from: d */
    public volatile r72 f10904d;

    /* JADX INFO: renamed from: e */
    public int f10905e = 3;

    /* JADX INFO: renamed from: f */
    public int f10906f = 3;

    public qg0(Object obj, u72 u72Var) {
        this.f10901a = obj;
        this.f10902b = u72Var;
    }

    @Override // p000.u72, p000.r72
    /* JADX INFO: renamed from: a */
    public final boolean mo5044a() {
        boolean z;
        synchronized (this.f10901a) {
            try {
                z = this.f10903c.mo5044a() || this.f10904d.mo5044a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: b */
    public final boolean mo5045b(r72 r72Var) {
        if (r72Var instanceof qg0) {
            qg0 qg0Var = (qg0) r72Var;
            if (this.f10903c.mo5045b(qg0Var.f10903c) && this.f10904d.mo5045b(qg0Var.f10904d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: c */
    public final boolean mo6744c(r72 r72Var) {
        boolean z;
        synchronized (this.f10901a) {
            u72 u72Var = this.f10902b;
            z = (u72Var == null || u72Var.mo6744c(this)) && r72Var.equals(this.f10903c);
        }
        return z;
    }

    @Override // p000.r72
    public final void clear() {
        synchronized (this.f10901a) {
            try {
                this.f10905e = 3;
                this.f10903c.clear();
                if (this.f10906f != 3) {
                    this.f10906f = 3;
                    this.f10904d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: d */
    public final boolean mo6745d(r72 r72Var) {
        boolean z;
        boolean zEquals;
        int i;
        synchronized (this.f10901a) {
            u72 u72Var = this.f10902b;
            z = false;
            if (u72Var == null || u72Var.mo6745d(this)) {
                if (this.f10905e != 5) {
                    zEquals = r72Var.equals(this.f10903c);
                } else {
                    zEquals = r72Var.equals(this.f10904d) && ((i = this.f10906f) == 4 || i == 5);
                }
                if (zEquals) {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: e */
    public final void mo6746e(r72 r72Var) {
        synchronized (this.f10901a) {
            try {
                if (r72Var.equals(this.f10904d)) {
                    this.f10906f = 5;
                    u72 u72Var = this.f10902b;
                    if (u72Var != null) {
                        u72Var.mo6746e(this);
                    }
                    return;
                }
                this.f10905e = 5;
                if (this.f10906f != 1) {
                    this.f10906f = 1;
                    this.f10904d.mo5052i();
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
        synchronized (this.f10901a) {
            u72 u72Var = this.f10902b;
            z = u72Var == null || u72Var.mo6747f(this);
        }
        return z;
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: g */
    public final void mo6748g(r72 r72Var) {
        synchronized (this.f10901a) {
            try {
                if (r72Var.equals(this.f10903c)) {
                    this.f10905e = 4;
                } else if (r72Var.equals(this.f10904d)) {
                    this.f10906f = 4;
                }
                u72 u72Var = this.f10902b;
                if (u72Var != null) {
                    u72Var.mo6748g(this);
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
        synchronized (this.f10901a) {
            try {
                u72 u72Var = this.f10902b;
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
        synchronized (this.f10901a) {
            try {
                z = this.f10905e == 3 && this.f10906f == 3;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: i */
    public final void mo5052i() {
        synchronized (this.f10901a) {
            try {
                if (this.f10905e != 1) {
                    this.f10905e = 1;
                    this.f10903c.mo5052i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.r72
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f10901a) {
            try {
                z = true;
                if (this.f10905e != 1 && this.f10906f != 1) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: j */
    public final boolean mo5053j() {
        boolean z;
        synchronized (this.f10901a) {
            try {
                z = this.f10905e == 4 || this.f10906f == 4;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p000.r72
    public final void pause() {
        synchronized (this.f10901a) {
            try {
                if (this.f10905e == 1) {
                    this.f10905e = 2;
                    this.f10903c.pause();
                }
                if (this.f10906f == 1) {
                    this.f10906f = 2;
                    this.f10904d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
