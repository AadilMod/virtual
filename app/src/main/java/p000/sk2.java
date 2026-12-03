package p000;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class sk2 extends AtomicInteger implements xq0, lm2 {

    /* JADX INFO: renamed from: a */
    public final xq0 f12031a;

    /* JADX INFO: renamed from: b */
    public final C0455ic f12032b = new C0455ic();

    /* JADX INFO: renamed from: c */
    public final AtomicLong f12033c = new AtomicLong();

    /* JADX INFO: renamed from: d */
    public final AtomicReference f12034d = new AtomicReference();

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f12035e = new AtomicBoolean();

    /* JADX INFO: renamed from: f */
    public volatile boolean f12036f;

    public sk2(xq0 xq0Var) {
        this.f12031a = xq0Var;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        this.f12036f = true;
        xq0 xq0Var = this.f12031a;
        C0455ic c0455ic = this.f12032b;
        if (getAndIncrement() == 0) {
            c0455ic.getClass();
            Throwable thM4781b = kh0.m4781b(c0455ic);
            if (thM4781b != null) {
                xq0Var.onError(thM4781b);
            } else {
                xq0Var.mo1794a();
            }
        }
    }

    @Override // p000.lm2
    public final void cancel() {
        if (this.f12036f) {
            return;
        }
        rm2.m7058a(this.f12034d);
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (j <= 0) {
            cancel();
            onError(new IllegalArgumentException(ky2.m4902c("§3.9 violated: positive request amount required but it was ", j)));
            return;
        }
        AtomicReference atomicReference = this.f12034d;
        lm2 lm2Var = (lm2) atomicReference.get();
        if (lm2Var != null) {
            lm2Var.mo2348d(j);
            return;
        }
        if (rm2.m7060q(j)) {
            AtomicLong atomicLong = this.f12033c;
            f40.m2921b(atomicLong, j);
            lm2 lm2Var2 = (lm2) atomicReference.get();
            if (lm2Var2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    lm2Var2.mo2348d(andSet);
                }
            }
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (get() == 0 && compareAndSet(0, 1)) {
            xq0 xq0Var = this.f12031a;
            xq0Var.mo603e(obj);
            if (decrementAndGet() != 0) {
                C0455ic c0455ic = this.f12032b;
                c0455ic.getClass();
                Throwable thM4781b = kh0.m4781b(c0455ic);
                if (thM4781b != null) {
                    xq0Var.onError(thM4781b);
                } else {
                    xq0Var.mo1794a();
                }
            }
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (!this.f12035e.compareAndSet(false, true)) {
            lm2Var.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
            return;
        }
        this.f12031a.mo1796g(this);
        if (rm2.m7059c(this.f12034d, lm2Var)) {
            long andSet = this.f12033c.getAndSet(0L);
            if (andSet != 0) {
                lm2Var.mo2348d(andSet);
            }
        }
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        this.f12036f = true;
        xq0 xq0Var = this.f12031a;
        C0455ic c0455ic = this.f12032b;
        c0455ic.getClass();
        if (!kh0.m4780a(c0455ic, th)) {
            AbstractC0694on.m6246n(th);
        } else if (getAndIncrement() == 0) {
            xq0Var.onError(kh0.m4781b(c0455ic));
        }
    }
}
