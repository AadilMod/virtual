package p000;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class hp0 extends gp0 {

    /* JADX INFO: renamed from: s */
    public final xq0 f5118s;

    /* JADX INFO: renamed from: t */
    public final boolean f5119t;

    public hp0(xq0 xq0Var, o41 o41Var, int i, boolean z) {
        super(o41Var, i);
        this.f5118s = xq0Var;
        this.f5119t = z;
    }

    @Override // p000.gp0
    /* JADX INFO: renamed from: b */
    public final void mo3448b() {
        Object objCall;
        if (getAndIncrement() == 0) {
            while (!this.f4636o) {
                if (!this.f4638q) {
                    boolean z = this.f4635n;
                    if (z && !this.f5119t && ((Throwable) this.f4637p.get()) != null) {
                        xq0 xq0Var = this.f5118s;
                        C0455ic c0455ic = this.f4637p;
                        c0455ic.getClass();
                        xq0Var.onError(kh0.m4781b(c0455ic));
                        return;
                    }
                    try {
                        Object objPoll = this.f4634m.poll();
                        boolean z2 = objPoll == null;
                        if (z && z2) {
                            C0455ic c0455ic2 = this.f4637p;
                            c0455ic2.getClass();
                            Throwable thM4781b = kh0.m4781b(c0455ic2);
                            xq0 xq0Var2 = this.f5118s;
                            if (thM4781b != null) {
                                xq0Var2.onError(thM4781b);
                                return;
                            } else {
                                xq0Var2.mo1794a();
                                return;
                            }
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
                                        objCall = ((Callable) r12Var).call();
                                    } catch (Throwable th) {
                                        lt2.m5156N(th);
                                        C0455ic c0455ic3 = this.f4637p;
                                        c0455ic3.getClass();
                                        kh0.m4780a(c0455ic3, th);
                                        if (!this.f5119t) {
                                            this.f4632e.cancel();
                                            xq0 xq0Var3 = this.f5118s;
                                            C0455ic c0455ic4 = this.f4637p;
                                            c0455ic4.getClass();
                                            xq0Var3.onError(kh0.m4781b(c0455ic4));
                                            return;
                                        }
                                        objCall = null;
                                    }
                                    if (objCall == null) {
                                        continue;
                                    } else if (this.f4628a.f6309m) {
                                        this.f5118s.mo603e(objCall);
                                    } else {
                                        this.f4638q = true;
                                        this.f4628a.m4561i(new kp0(this.f4628a, objCall));
                                    }
                                } else {
                                    this.f4638q = true;
                                    r12Var.mo3117a(this.f4628a);
                                }
                            } catch (Throwable th2) {
                                lt2.m5156N(th2);
                                this.f4632e.cancel();
                                C0455ic c0455ic5 = this.f4637p;
                                c0455ic5.getClass();
                                kh0.m4780a(c0455ic5, th2);
                                xq0 xq0Var4 = this.f5118s;
                                C0455ic c0455ic6 = this.f4637p;
                                c0455ic6.getClass();
                                xq0Var4.onError(kh0.m4781b(c0455ic6));
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        lt2.m5156N(th3);
                        this.f4632e.cancel();
                        C0455ic c0455ic7 = this.f4637p;
                        c0455ic7.getClass();
                        kh0.m4780a(c0455ic7, th3);
                        xq0 xq0Var5 = this.f5118s;
                        C0455ic c0455ic8 = this.f4637p;
                        c0455ic8.getClass();
                        xq0Var5.onError(kh0.m4781b(c0455ic8));
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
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
        if (!this.f5119t) {
            this.f4632e.cancel();
            this.f4635n = true;
        }
        this.f4638q = false;
        mo3448b();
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
        this.f5118s.mo603e(obj);
    }

    @Override // p000.gp0
    /* JADX INFO: renamed from: i */
    public final void mo3451i() {
        this.f5118s.mo1796g(this);
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        C0455ic c0455ic = this.f4637p;
        c0455ic.getClass();
        if (!kh0.m4780a(c0455ic, th)) {
            AbstractC0694on.m6246n(th);
        } else {
            this.f4635n = true;
            mo3448b();
        }
    }
}
