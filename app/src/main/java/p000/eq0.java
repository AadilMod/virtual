package p000;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class eq0 extends AtomicInteger implements xq0, lm2 {

    /* JADX INFO: renamed from: a */
    public final xq0 f3612a;

    /* JADX INFO: renamed from: b */
    public final int f3613b;

    /* JADX INFO: renamed from: m */
    public final ku0 f3618m;

    /* JADX INFO: renamed from: o */
    public lm2 f3620o;

    /* JADX INFO: renamed from: p */
    public volatile boolean f3621p;

    /* JADX INFO: renamed from: c */
    public final AtomicLong f3614c = new AtomicLong();

    /* JADX INFO: renamed from: d */
    public final C0962vu f3615d = new C0962vu(0);

    /* JADX INFO: renamed from: f */
    public final C0455ic f3617f = new C0455ic();

    /* JADX INFO: renamed from: e */
    public final AtomicInteger f3616e = new AtomicInteger(1);

    /* JADX INFO: renamed from: n */
    public final AtomicReference f3619n = new AtomicReference();

    public eq0(xq0 xq0Var, ku0 ku0Var, int i) {
        this.f3612a = xq0Var;
        this.f3618m = ku0Var;
        this.f3613b = i;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        this.f3616e.decrementAndGet();
        m2789c();
    }

    /* JADX INFO: renamed from: b */
    public final void m2788b() {
        zi2 zi2Var = (zi2) this.f3619n.get();
        if (zi2Var != null) {
            zi2Var.clear();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2789c() {
        if (getAndIncrement() == 0) {
            m2790h();
        }
    }

    @Override // p000.lm2
    public final void cancel() {
        this.f3621p = true;
        this.f3620o.cancel();
        this.f3615d.mo724c();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (rm2.m7060q(j)) {
            f40.m2921b(this.f3614c, j);
            m2789c();
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        try {
            Object objApply = this.f3618m.apply(obj);
            xk1.m8604v(objApply, "The mapper returned a null MaybeSource");
            xj1 xj1Var = (xj1) objApply;
            this.f3616e.getAndIncrement();
            zj1 zj1Var = new zj1(this, 1);
            if (this.f3621p || !this.f3615d.m8040a(zj1Var)) {
                return;
            }
            xj1Var.m8564b(zj1Var);
        } catch (Throwable th) {
            lt2.m5156N(th);
            this.f3620o.cancel();
            onError(th);
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7061s(this.f3620o, lm2Var)) {
            this.f3620o = lm2Var;
            this.f3612a.mo1796g(this);
            int i = this.f3613b;
            if (i == Integer.MAX_VALUE) {
                lm2Var.mo2348d(Long.MAX_VALUE);
            } else {
                lm2Var.mo2348d(i);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m2790h() {
        xq0 xq0Var = this.f3612a;
        AtomicInteger atomicInteger = this.f3616e;
        AtomicReference atomicReference = this.f3619n;
        int iAddAndGet = 1;
        do {
            long j = this.f3614c.get();
            long j2 = 0;
            while (true) {
                if (j2 == j) {
                    break;
                }
                if (this.f3621p) {
                    m2788b();
                    return;
                }
                if (((Throwable) this.f3617f.get()) != null) {
                    C0455ic c0455ic = this.f3617f;
                    c0455ic.getClass();
                    Throwable thM4781b = kh0.m4781b(c0455ic);
                    m2788b();
                    xq0Var.onError(thM4781b);
                    return;
                }
                boolean z = atomicInteger.get() == 0;
                zi2 zi2Var = (zi2) atomicReference.get();
                Object objPoll = zi2Var != null ? zi2Var.poll() : null;
                boolean z2 = objPoll == null;
                if (z && z2) {
                    C0455ic c0455ic2 = this.f3617f;
                    c0455ic2.getClass();
                    Throwable thM4781b2 = kh0.m4781b(c0455ic2);
                    if (thM4781b2 != null) {
                        xq0Var.onError(thM4781b2);
                        return;
                    } else {
                        xq0Var.mo1794a();
                        return;
                    }
                }
                if (z2) {
                    break;
                }
                xq0Var.mo603e(objPoll);
                j2++;
            }
            if (j2 == j) {
                if (this.f3621p) {
                    m2788b();
                    return;
                }
                if (((Throwable) this.f3617f.get()) != null) {
                    C0455ic c0455ic3 = this.f3617f;
                    c0455ic3.getClass();
                    Throwable thM4781b3 = kh0.m4781b(c0455ic3);
                    m2788b();
                    xq0Var.onError(thM4781b3);
                    return;
                }
                boolean z3 = atomicInteger.get() == 0;
                zi2 zi2Var2 = (zi2) atomicReference.get();
                boolean z4 = zi2Var2 == null || zi2Var2.isEmpty();
                if (z3 && z4) {
                    C0455ic c0455ic4 = this.f3617f;
                    c0455ic4.getClass();
                    Throwable thM4781b4 = kh0.m4781b(c0455ic4);
                    if (thM4781b4 != null) {
                        xq0Var.onError(thM4781b4);
                        return;
                    } else {
                        xq0Var.mo1794a();
                        return;
                    }
                }
            }
            if (j2 != 0) {
                f40.m2949t(this.f3614c, j2);
                if (this.f3613b != Integer.MAX_VALUE) {
                    this.f3620o.mo2348d(j2);
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    /* JADX INFO: renamed from: i */
    public final zi2 m2791i() {
        while (true) {
            AtomicReference atomicReference = this.f3619n;
            zi2 zi2Var = (zi2) atomicReference.get();
            if (zi2Var != null) {
                return zi2Var;
            }
            zi2 zi2Var2 = new zi2(fp0.f4086a);
            while (!atomicReference.compareAndSet(null, zi2Var2)) {
                if (atomicReference.get() != null) {
                }
            }
            return zi2Var2;
        }
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        this.f3616e.decrementAndGet();
        C0455ic c0455ic = this.f3617f;
        c0455ic.getClass();
        if (!kh0.m4780a(c0455ic, th)) {
            AbstractC0694on.m6246n(th);
        } else {
            this.f3615d.mo724c();
            m2789c();
        }
    }
}
