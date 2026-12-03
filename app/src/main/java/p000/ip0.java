package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ip0 extends gp0 {

    /* JADX INFO: renamed from: s */
    public final xq0 f5710s;

    /* JADX INFO: renamed from: t */
    public final AtomicInteger f5711t;

    public ip0(xq0 xq0Var, o41 o41Var, int i) {
        super(o41Var, i);
        this.f5710s = xq0Var;
        this.f5711t = new AtomicInteger();
    }

    @Override // p000.gp0
    /* JADX INFO: renamed from: b */
    public final void mo3448b() {
        if (this.f5711t.getAndIncrement() == 0) {
            while (!this.f4636o) {
                if (!this.f4638q) {
                    boolean z = this.f4635n;
                    try {
                        Object objPoll = this.f4634m.poll();
                        boolean z2 = objPoll == null;
                        if (z && z2) {
                            this.f5710s.mo1794a();
                            return;
                        }
                        if (!z2) {
                            try {
                                Object objApply = this.f4629b.apply(objPoll);
                                xk1.m8604v(objApply, "The mapper returned a null Publisher");
                                r12 r12Var = (r12) objApply;
                                if (this.f4639r != 1) {
                                    int i = this.f4633f + 1;
                                    if (i == this.f4631d) {
                                        this.f4633f = 0;
                                        this.f4632e.mo2348d(i);
                                    } else {
                                        this.f4633f = i;
                                    }
                                }
                                if (r12Var instanceof Callable) {
                                    try {
                                        Object objCall = ((Callable) r12Var).call();
                                        if (objCall == null) {
                                            continue;
                                        } else if (!this.f4628a.f6309m) {
                                            this.f4638q = true;
                                            this.f4628a.m4561i(new kp0(this.f4628a, objCall));
                                        } else if (get() == 0 && compareAndSet(0, 1)) {
                                            this.f5710s.mo603e(objCall);
                                            if (!compareAndSet(1, 0)) {
                                                xq0 xq0Var = this.f5710s;
                                                C0455ic c0455ic = this.f4637p;
                                                c0455ic.getClass();
                                                xq0Var.onError(kh0.m4781b(c0455ic));
                                                return;
                                            }
                                        }
                                    } catch (Throwable th) {
                                        lt2.m5156N(th);
                                        this.f4632e.cancel();
                                        C0455ic c0455ic2 = this.f4637p;
                                        c0455ic2.getClass();
                                        kh0.m4780a(c0455ic2, th);
                                        xq0 xq0Var2 = this.f5710s;
                                        C0455ic c0455ic3 = this.f4637p;
                                        c0455ic3.getClass();
                                        xq0Var2.onError(kh0.m4781b(c0455ic3));
                                        return;
                                    }
                                } else {
                                    this.f4638q = true;
                                    r12Var.mo3117a(this.f4628a);
                                }
                            } catch (Throwable th2) {
                                lt2.m5156N(th2);
                                this.f4632e.cancel();
                                C0455ic c0455ic4 = this.f4637p;
                                c0455ic4.getClass();
                                kh0.m4780a(c0455ic4, th2);
                                xq0 xq0Var3 = this.f5710s;
                                C0455ic c0455ic5 = this.f4637p;
                                c0455ic5.getClass();
                                xq0Var3.onError(kh0.m4781b(c0455ic5));
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        lt2.m5156N(th3);
                        this.f4632e.cancel();
                        C0455ic c0455ic6 = this.f4637p;
                        c0455ic6.getClass();
                        kh0.m4780a(c0455ic6, th3);
                        xq0 xq0Var4 = this.f5710s;
                        C0455ic c0455ic7 = this.f4637p;
                        c0455ic7.getClass();
                        xq0Var4.onError(kh0.m4781b(c0455ic7));
                        return;
                    }
                }
                if (this.f5711t.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // p000.gp0
    /* JADX INFO: renamed from: c */
    public final void mo3449c(Throwable th) {
        C0455ic c0455ic = this.f4637p;
        c0455ic.getClass();
        if (!kh0.m4780a(c0455ic, th)) {
            AbstractC0694on.m6246n(th);
            return;
        }
        this.f4632e.cancel();
        if (getAndIncrement() == 0) {
            this.f5710s.onError(kh0.m4781b(c0455ic));
        }
    }

    @Override // p000.lm2
    public final void cancel() {
        if (this.f4636o) {
            return;
        }
        this.f4636o = true;
        this.f4628a.cancel();
        this.f4632e.cancel();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        this.f4628a.mo2348d(j);
    }

    @Override // p000.gp0
    /* JADX INFO: renamed from: h */
    public final void mo3450h(Object obj) {
        if (get() == 0 && compareAndSet(0, 1)) {
            xq0 xq0Var = this.f5710s;
            xq0Var.mo603e(obj);
            if (compareAndSet(1, 0)) {
                return;
            }
            C0455ic c0455ic = this.f4637p;
            c0455ic.getClass();
            xq0Var.onError(kh0.m4781b(c0455ic));
        }
    }

    @Override // p000.gp0
    /* JADX INFO: renamed from: i */
    public final void mo3451i() {
        this.f5710s.mo1796g(this);
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        C0455ic c0455ic = this.f4637p;
        c0455ic.getClass();
        if (!kh0.m4780a(c0455ic, th)) {
            AbstractC0694on.m6246n(th);
            return;
        }
        this.f4628a.cancel();
        if (getAndIncrement() == 0) {
            c0455ic.getClass();
            this.f5710s.onError(kh0.m4781b(c0455ic));
        }
    }
}
