package p000;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class jp0 extends AtomicInteger implements xq0, lm2 {

    /* JADX INFO: renamed from: a */
    public lm2 f6303a;

    /* JADX INFO: renamed from: b */
    public long f6304b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference f6305c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    public final AtomicLong f6306d = new AtomicLong();

    /* JADX INFO: renamed from: e */
    public final AtomicLong f6307e = new AtomicLong();

    /* JADX INFO: renamed from: f */
    public volatile boolean f6308f;

    /* JADX INFO: renamed from: m */
    public boolean f6309m;

    /* JADX INFO: renamed from: n */
    public final gp0 f6310n;

    /* JADX INFO: renamed from: o */
    public long f6311o;

    public jp0(gp0 gp0Var) {
        this.f6310n = gp0Var;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        long j = this.f6311o;
        if (j != 0) {
            this.f6311o = 0L;
            m4560h(j);
        }
        gp0 gp0Var = this.f6310n;
        gp0Var.f4638q = false;
        gp0Var.mo3448b();
    }

    /* JADX INFO: renamed from: b */
    public final void m4558b() {
        if (getAndIncrement() != 0) {
            return;
        }
        m4559c();
    }

    /* JADX INFO: renamed from: c */
    public final void m4559c() {
        int iAddAndGet = 1;
        long jM2923c = 0;
        lm2 lm2Var = null;
        do {
            lm2 lm2Var2 = (lm2) this.f6305c.get();
            if (lm2Var2 != null) {
                lm2Var2 = (lm2) this.f6305c.getAndSet(null);
            }
            long andSet = this.f6306d.get();
            if (andSet != 0) {
                andSet = this.f6306d.getAndSet(0L);
            }
            long andSet2 = this.f6307e.get();
            if (andSet2 != 0) {
                andSet2 = this.f6307e.getAndSet(0L);
            }
            lm2 lm2Var3 = this.f6303a;
            if (this.f6308f) {
                if (lm2Var3 != null) {
                    lm2Var3.cancel();
                    this.f6303a = null;
                }
                if (lm2Var2 != null) {
                    lm2Var2.cancel();
                }
            } else {
                long jM2923c2 = this.f6304b;
                if (jM2923c2 != Long.MAX_VALUE) {
                    jM2923c2 = f40.m2923c(jM2923c2, andSet);
                    if (jM2923c2 != Long.MAX_VALUE) {
                        jM2923c2 -= andSet2;
                        if (jM2923c2 < 0) {
                            AbstractC0694on.m6246n(new C0885tr(ky2.m4902c("More produced than requested: ", jM2923c2)));
                            jM2923c2 = 0;
                        }
                    }
                    this.f6304b = jM2923c2;
                }
                if (lm2Var2 != null) {
                    this.f6303a = lm2Var2;
                    if (jM2923c2 != 0) {
                        jM2923c = f40.m2923c(jM2923c, jM2923c2);
                        lm2Var = lm2Var2;
                    }
                } else if (lm2Var3 != null && andSet != 0) {
                    jM2923c = f40.m2923c(jM2923c, andSet);
                    lm2Var = lm2Var3;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jM2923c != 0) {
            lm2Var.mo2348d(jM2923c);
        }
    }

    @Override // p000.lm2
    public final void cancel() {
        if (this.f6308f) {
            return;
        }
        this.f6308f = true;
        m4558b();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (!rm2.m7060q(j) || this.f6309m) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            f40.m2921b(this.f6306d, j);
            m4558b();
            return;
        }
        long j2 = this.f6304b;
        if (j2 != Long.MAX_VALUE) {
            long jM2923c = f40.m2923c(j2, j);
            this.f6304b = jM2923c;
            if (jM2923c == Long.MAX_VALUE) {
                this.f6309m = true;
            }
        }
        lm2 lm2Var = this.f6303a;
        if (decrementAndGet() != 0) {
            m4559c();
        }
        if (lm2Var != null) {
            lm2Var.mo2348d(j);
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        this.f6311o++;
        this.f6310n.mo3450h(obj);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        m4561i(lm2Var);
    }

    /* JADX INFO: renamed from: h */
    public final void m4560h(long j) {
        if (this.f6309m) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            f40.m2921b(this.f6307e, j);
            m4558b();
            return;
        }
        long j2 = this.f6304b;
        if (j2 != Long.MAX_VALUE) {
            long j3 = j2 - j;
            if (j3 < 0) {
                AbstractC0694on.m6246n(new C0885tr(ky2.m4902c("More produced than requested: ", j3)));
                j3 = 0;
            }
            this.f6304b = j3;
        }
        if (decrementAndGet() == 0) {
            return;
        }
        m4559c();
    }

    /* JADX INFO: renamed from: i */
    public final void m4561i(lm2 lm2Var) {
        if (this.f6308f) {
            lm2Var.cancel();
            return;
        }
        xk1.m8604v(lm2Var, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            m4558b();
            return;
        }
        this.f6303a = lm2Var;
        long j = this.f6304b;
        if (decrementAndGet() != 0) {
            m4559c();
        }
        if (j != 0) {
            lm2Var.mo2348d(j);
        }
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        long j = this.f6311o;
        if (j != 0) {
            this.f6311o = 0L;
            m4560h(j);
        }
        this.f6310n.mo3449c(th);
    }
}
