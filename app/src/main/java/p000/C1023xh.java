package p000;

/* JADX INFO: renamed from: xh */
/* JADX INFO: loaded from: classes.dex */
public final class C1023xh implements ra0, vy1 {

    /* JADX INFO: renamed from: a */
    public final jt1 f14405a;

    /* JADX INFO: renamed from: b */
    public final C1060yh f14406b;

    /* JADX INFO: renamed from: c */
    public boolean f14407c;

    /* JADX INFO: renamed from: d */
    public boolean f14408d;

    /* JADX INFO: renamed from: e */
    public d10 f14409e;

    /* JADX INFO: renamed from: f */
    public boolean f14410f;

    /* JADX INFO: renamed from: m */
    public volatile boolean f14411m;

    /* JADX INFO: renamed from: n */
    public long f14412n;

    public C1023xh(jt1 jt1Var, C1060yh c1060yh) {
        this.f14405a = jt1Var;
        this.f14406b = c1060yh;
    }

    /* JADX INFO: renamed from: a */
    public final void m8557a(Object obj, long j) {
        if (this.f14411m) {
            return;
        }
        if (!this.f14410f) {
            synchronized (this) {
                try {
                    if (this.f14411m) {
                        return;
                    }
                    if (this.f14412n == j) {
                        return;
                    }
                    if (this.f14408d) {
                        d10 d10Var = this.f14409e;
                        int i = 0;
                        if (d10Var == null) {
                            d10Var = new d10(3, (byte) 0);
                            this.f14409e = d10Var;
                        }
                        int i2 = d10Var.f2809b;
                        if (i2 == 4) {
                            Object[] objArr = new Object[5];
                            ((Object[]) d10Var.f2811d)[4] = objArr;
                            d10Var.f2811d = objArr;
                        } else {
                            i = i2;
                        }
                        ((Object[]) d10Var.f2811d)[i] = obj;
                        d10Var.f2809b = i + 1;
                        return;
                    }
                    this.f14407c = true;
                    this.f14410f = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        test(obj);
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        if (this.f14411m) {
            return;
        }
        this.f14411m = true;
        this.f14406b.m8862Q(this);
    }

    @Override // p000.vy1
    public final boolean test(Object obj) {
        if (this.f14411m) {
            return true;
        }
        jt1 jt1Var = this.f14405a;
        if (obj == is1.f5811a) {
            jt1Var.mo722a();
            return true;
        }
        if (obj instanceof hs1) {
            jt1Var.onError(((hs1) obj).f5204a);
            return true;
        }
        jt1Var.mo725e(obj);
        return false;
    }
}
