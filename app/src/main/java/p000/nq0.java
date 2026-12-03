package p000;

/* JADX INFO: loaded from: classes.dex */
public final class nq0 extends mq0 {

    /* JADX INFO: renamed from: s */
    public final InterfaceC0739pv f8641s;

    /* JADX INFO: renamed from: t */
    public long f8642t;

    public nq0(InterfaceC0739pv interfaceC0739pv, ad2 ad2Var, int i) {
        super(ad2Var, i);
        this.f8641s = interfaceC0739pv;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7061s(this.f7975e, lm2Var)) {
            this.f7975e = lm2Var;
            if (lm2Var instanceof x22) {
                x22 x22Var = (x22) lm2Var;
                int iMo2989q = x22Var.mo2989q(7);
                if (iMo2989q == 1) {
                    this.f7980p = 1;
                    this.f7976f = x22Var;
                    this.f7978n = true;
                    this.f8641s.mo1796g(this);
                    return;
                }
                if (iMo2989q == 2) {
                    this.f7980p = 2;
                    this.f7976f = x22Var;
                    this.f8641s.mo1796g(this);
                    lm2Var.mo2348d(this.f7972b);
                    return;
                }
            }
            this.f7976f = new yi2(this.f7972b);
            this.f8641s.mo1796g(this);
            lm2Var.mo2348d(this.f7972b);
        }
    }

    @Override // p000.mq0
    /* JADX INFO: renamed from: h */
    public final void mo5411h() {
        InterfaceC0739pv interfaceC0739pv = this.f8641s;
        dh2 dh2Var = this.f7976f;
        long j = this.f7981q;
        long j2 = this.f8642t;
        int iAddAndGet = 1;
        while (true) {
            long j3 = this.f7974d.get();
            while (j != j3) {
                boolean z = this.f7978n;
                try {
                    Object objPoll = dh2Var.poll();
                    boolean z2 = objPoll == null;
                    if (m5410c(z, z2, interfaceC0739pv)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    if (interfaceC0739pv.mo604f(objPoll)) {
                        j++;
                    }
                    j2++;
                    if (j2 == this.f7973c) {
                        this.f7975e.mo2348d(j2);
                        j2 = 0;
                    }
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    this.f7977m = true;
                    this.f7975e.cancel();
                    dh2Var.clear();
                    interfaceC0739pv.onError(th);
                    this.f7971a.mo724c();
                    return;
                }
            }
            if (j == j3 && m5410c(this.f7978n, dh2Var.isEmpty(), interfaceC0739pv)) {
                return;
            }
            int i = get();
            if (iAddAndGet == i) {
                this.f7981q = j;
                this.f8642t = j2;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                iAddAndGet = i;
            }
        }
    }

    @Override // p000.mq0
    /* JADX INFO: renamed from: i */
    public final void mo5412i() {
        int iAddAndGet = 1;
        while (!this.f7977m) {
            boolean z = this.f7978n;
            this.f8641s.mo603e(null);
            if (z) {
                this.f7977m = true;
                Throwable th = this.f7979o;
                InterfaceC0739pv interfaceC0739pv = this.f8641s;
                if (th != null) {
                    interfaceC0739pv.onError(th);
                } else {
                    interfaceC0739pv.mo1794a();
                }
                this.f7971a.mo724c();
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // p000.mq0
    /* JADX INFO: renamed from: j */
    public final void mo5413j() {
        InterfaceC0739pv interfaceC0739pv = this.f8641s;
        dh2 dh2Var = this.f7976f;
        long j = this.f7981q;
        int iAddAndGet = 1;
        while (true) {
            long j2 = this.f7974d.get();
            while (j != j2) {
                try {
                    Object objPoll = dh2Var.poll();
                    if (this.f7977m) {
                        return;
                    }
                    if (objPoll == null) {
                        this.f7977m = true;
                        interfaceC0739pv.mo1794a();
                        this.f7971a.mo724c();
                        return;
                    } else if (interfaceC0739pv.mo604f(objPoll)) {
                        j++;
                    }
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    this.f7977m = true;
                    this.f7975e.cancel();
                    interfaceC0739pv.onError(th);
                    this.f7971a.mo724c();
                    return;
                }
            }
            if (this.f7977m) {
                return;
            }
            if (dh2Var.isEmpty()) {
                this.f7977m = true;
                interfaceC0739pv.mo1794a();
                this.f7971a.mo724c();
                return;
            } else {
                int i = get();
                if (iAddAndGet == i) {
                    this.f7981q = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }
    }

    @Override // p000.dh2
    public final Object poll() {
        Object objPoll = this.f7976f.poll();
        if (objPoll != null && this.f7980p != 1) {
            long j = this.f8642t + 1;
            if (j == this.f7973c) {
                this.f8642t = 0L;
                this.f7975e.mo2348d(j);
                return objPoll;
            }
            this.f8642t = j;
        }
        return objPoll;
    }
}
