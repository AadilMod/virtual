package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class cq0 extends AtomicReference implements xq0, ra0 {

    /* JADX INFO: renamed from: a */
    public final long f2530a;

    /* JADX INFO: renamed from: b */
    public final dq0 f2531b;

    /* JADX INFO: renamed from: c */
    public final int f2532c;

    /* JADX INFO: renamed from: d */
    public final int f2533d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f2534e;

    /* JADX INFO: renamed from: f */
    public volatile dh2 f2535f;

    /* JADX INFO: renamed from: m */
    public long f2536m;

    /* JADX INFO: renamed from: n */
    public int f2537n;

    public cq0(dq0 dq0Var, long j) {
        this.f2530a = j;
        this.f2531b = dq0Var;
        int i = dq0Var.f3139d;
        this.f2533d = i;
        this.f2532c = i >> 2;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        this.f2534e = true;
        this.f2531b.m2347c();
    }

    /* JADX INFO: renamed from: b */
    public final void m1795b(long j) {
        if (this.f2537n != 1) {
            long j2 = this.f2536m + j;
            if (j2 < this.f2532c) {
                this.f2536m = j2;
            } else {
                this.f2536m = 0L;
                ((lm2) get()).mo2348d(j2);
            }
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        rm2.m7058a(this);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        int i = this.f2537n;
        dq0 dq0Var = this.f2531b;
        if (i == 2) {
            dq0Var.m2347c();
            return;
        }
        if (dq0Var.get() == 0 && dq0Var.compareAndSet(0, 1)) {
            long j = dq0Var.f3145p.get();
            dh2 yi2Var = this.f2535f;
            if (j == 0 || !(yi2Var == null || yi2Var.isEmpty())) {
                if (yi2Var == null && (yi2Var = this.f2535f) == null) {
                    yi2Var = new yi2(dq0Var.f3139d);
                    this.f2535f = yi2Var;
                }
                if (!yi2Var.offer(obj)) {
                    dq0Var.onError(new xn1("Inner queue full?!"));
                    return;
                }
            } else {
                dq0Var.f3136a.mo603e(obj);
                if (j != Long.MAX_VALUE) {
                    dq0Var.f3145p.decrementAndGet();
                }
                m1795b(1L);
            }
            if (dq0Var.decrementAndGet() == 0) {
                return;
            }
        } else {
            dh2 yi2Var2 = this.f2535f;
            if (yi2Var2 == null) {
                yi2Var2 = new yi2(dq0Var.f3139d);
                this.f2535f = yi2Var2;
            }
            if (!yi2Var2.offer(obj)) {
                dq0Var.onError(new xn1("Inner queue full?!"));
                return;
            } else if (dq0Var.getAndIncrement() != 0) {
                return;
            }
        }
        dq0Var.m2349h();
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7059c(this, lm2Var)) {
            if (lm2Var instanceof x22) {
                x22 x22Var = (x22) lm2Var;
                int iMo2989q = x22Var.mo2989q(7);
                if (iMo2989q == 1) {
                    this.f2537n = iMo2989q;
                    this.f2535f = x22Var;
                    this.f2534e = true;
                    this.f2531b.m2347c();
                    return;
                }
                if (iMo2989q == 2) {
                    this.f2537n = iMo2989q;
                    this.f2535f = x22Var;
                }
            }
            lm2Var.mo2348d(this.f2533d);
        }
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        lazySet(rm2.f11600a);
        dq0 dq0Var = this.f2531b;
        C0455ic c0455ic = dq0Var.f3142m;
        c0455ic.getClass();
        if (!kh0.m4780a(c0455ic, th)) {
            AbstractC0694on.m6246n(th);
            return;
        }
        this.f2534e = true;
        dq0Var.f3146q.cancel();
        for (cq0 cq0Var : (cq0[]) dq0Var.f3144o.getAndSet(dq0.f3135x)) {
            cq0Var.getClass();
            rm2.m7058a(cq0Var);
        }
        dq0Var.m2347c();
    }
}
