package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class pq0 extends AbstractC0606mh implements xq0 {

    /* JADX INFO: renamed from: a */
    public final xq0 f10442a;

    /* JADX INFO: renamed from: b */
    public final ch2 f10443b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1008x2 f10444c;

    /* JADX INFO: renamed from: d */
    public lm2 f10445d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f10446e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f10447f;

    /* JADX INFO: renamed from: m */
    public Throwable f10448m;

    /* JADX INFO: renamed from: n */
    public final AtomicLong f10449n = new AtomicLong();

    /* JADX INFO: renamed from: o */
    public boolean f10450o;

    public pq0(xq0 xq0Var, int i, boolean z, ae0 ae0Var) {
        this.f10442a = xq0Var;
        this.f10444c = ae0Var;
        this.f10443b = z ? new zi2(i) : new yi2(i);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        this.f10447f = true;
        if (this.f10450o) {
            this.f10442a.mo1794a();
        } else {
            m6562h();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6561c(boolean z, boolean z2, xq0 xq0Var) {
        if (this.f10446e) {
            this.f10443b.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.f10448m;
        if (th != null) {
            this.f10443b.clear();
            xq0Var.onError(th);
            return true;
        }
        if (!z2) {
            return false;
        }
        xq0Var.mo1794a();
        return true;
    }

    @Override // p000.lm2
    public final void cancel() {
        if (this.f10446e) {
            return;
        }
        this.f10446e = true;
        this.f10445d.cancel();
        if (this.f10450o || getAndIncrement() != 0) {
            return;
        }
        this.f10443b.clear();
    }

    @Override // p000.dh2
    public final void clear() {
        this.f10443b.clear();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (this.f10450o || !rm2.m7060q(j)) {
            return;
        }
        f40.m2921b(this.f10449n, j);
        m6562h();
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (this.f10443b.offer(obj)) {
            if (this.f10450o) {
                this.f10442a.mo603e(null);
                return;
            } else {
                m6562h();
                return;
            }
        }
        this.f10445d.cancel();
        xn1 xn1Var = new xn1("Buffer is full");
        try {
            this.f10444c.run();
        } catch (Throwable th) {
            lt2.m5156N(th);
            xn1Var.initCause(th);
        }
        onError(xn1Var);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7061s(this.f10445d, lm2Var)) {
            this.f10445d = lm2Var;
            this.f10442a.mo1796g(this);
            lm2Var.mo2348d(Long.MAX_VALUE);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m6562h() {
        if (getAndIncrement() == 0) {
            ch2 ch2Var = this.f10443b;
            xq0 xq0Var = this.f10442a;
            int iAddAndGet = 1;
            while (!m6561c(this.f10447f, ch2Var.isEmpty(), xq0Var)) {
                long j = this.f10449n.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.f10447f;
                    Object objPoll = ch2Var.poll();
                    boolean z2 = objPoll == null;
                    if (m6561c(z, z2, xq0Var)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    xq0Var.mo603e(objPoll);
                    j2++;
                }
                if (j2 == j && m6561c(this.f10447f, ch2Var.isEmpty(), xq0Var)) {
                    return;
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.f10449n.addAndGet(-j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return this.f10443b.isEmpty();
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        this.f10448m = th;
        this.f10447f = true;
        if (this.f10450o) {
            this.f10442a.onError(th);
        } else {
            m6562h();
        }
    }

    @Override // p000.dh2
    public final Object poll() {
        return this.f10443b.poll();
    }

    @Override // p000.w22
    /* JADX INFO: renamed from: q */
    public final int mo2989q(int i) {
        this.f10450o = true;
        return 2;
    }
}
