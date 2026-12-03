package p000;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class gq0 extends AbstractC0606mh implements xq0 {

    /* JADX INFO: renamed from: a */
    public final xq0 f4643a;

    /* JADX INFO: renamed from: b */
    public final ku0 f4644b;

    /* JADX INFO: renamed from: c */
    public final int f4645c;

    /* JADX INFO: renamed from: d */
    public final int f4646d;

    /* JADX INFO: renamed from: f */
    public lm2 f4648f;

    /* JADX INFO: renamed from: m */
    public dh2 f4649m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f4650n;

    /* JADX INFO: renamed from: o */
    public volatile boolean f4651o;

    /* JADX INFO: renamed from: q */
    public Iterator f4653q;

    /* JADX INFO: renamed from: r */
    public int f4654r;

    /* JADX INFO: renamed from: s */
    public int f4655s;

    /* JADX INFO: renamed from: p */
    public final AtomicReference f4652p = new AtomicReference();

    /* JADX INFO: renamed from: e */
    public final AtomicLong f4647e = new AtomicLong();

    public gq0(xq0 xq0Var, po2 po2Var, int i) {
        this.f4643a = xq0Var;
        this.f4644b = po2Var;
        this.f4645c = i;
        this.f4646d = i - (i >> 2);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        if (this.f4650n) {
            return;
        }
        this.f4650n = true;
        m3461h();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3460c(boolean z, boolean z2, xq0 xq0Var, dh2 dh2Var) {
        if (this.f4651o) {
            this.f4653q = null;
            dh2Var.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        if (((Throwable) this.f4652p.get()) == null) {
            if (!z2) {
                return false;
            }
            xq0Var.mo1794a();
            return true;
        }
        Throwable thM4781b = kh0.m4781b(this.f4652p);
        this.f4653q = null;
        dh2Var.clear();
        xq0Var.onError(thM4781b);
        return true;
    }

    @Override // p000.lm2
    public final void cancel() {
        if (this.f4651o) {
            return;
        }
        this.f4651o = true;
        this.f4648f.cancel();
        if (getAndIncrement() == 0) {
            this.f4649m.clear();
        }
    }

    @Override // p000.dh2
    public final void clear() {
        this.f4653q = null;
        this.f4649m.clear();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (rm2.m7060q(j)) {
            f40.m2921b(this.f4647e, j);
            m3461h();
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (this.f4650n) {
            return;
        }
        if (this.f4655s != 0 || this.f4649m.offer(obj)) {
            m3461h();
        } else {
            onError(new xn1("Queue is full?!"));
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7061s(this.f4648f, lm2Var)) {
            this.f4648f = lm2Var;
            if (lm2Var instanceof x22) {
                x22 x22Var = (x22) lm2Var;
                int iMo2989q = x22Var.mo2989q(3);
                if (iMo2989q == 1) {
                    this.f4655s = iMo2989q;
                    this.f4649m = x22Var;
                    this.f4650n = true;
                    this.f4643a.mo1796g(this);
                    return;
                }
                if (iMo2989q == 2) {
                    this.f4655s = iMo2989q;
                    this.f4649m = x22Var;
                    this.f4643a.mo1796g(this);
                    lm2Var.mo2348d(this.f4645c);
                    return;
                }
            }
            this.f4649m = new yi2(this.f4645c);
            this.f4643a.mo1796g(this);
            lm2Var.mo2348d(this.f4645c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final void m3461h() {
        int i;
        if (getAndIncrement() != 0) {
            return;
        }
        xq0 xq0Var = this.f4643a;
        dh2 dh2Var = this.f4649m;
        boolean z = false;
        int i2 = 1;
        Object[] objArr = this.f4655s != 1;
        Iterator it = this.f4653q;
        int iAddAndGet = 1;
        while (true) {
            if (it == null) {
                boolean z2 = this.f4650n;
                try {
                    Object objPoll = dh2Var.poll();
                    if (m3460c(z2, objPoll == null ? i2 : z ? 1 : 0, xq0Var, dh2Var)) {
                        return;
                    }
                    if (objPoll != null) {
                        try {
                            it = ((Iterable) this.f4644b.apply(objPoll)).iterator();
                            if (it.hasNext()) {
                                this.f4653q = it;
                            } else {
                                if (objArr != false) {
                                    int i3 = this.f4654r + i2;
                                    if (i3 == this.f4646d) {
                                        this.f4654r = z ? 1 : 0;
                                        this.f4648f.mo2348d(i3);
                                    } else {
                                        this.f4654r = i3;
                                    }
                                }
                                it = null;
                            }
                        } catch (Throwable th) {
                            lt2.m5156N(th);
                            this.f4648f.cancel();
                            kh0.m4780a(this.f4652p, th);
                            xq0Var.onError(kh0.m4781b(this.f4652p));
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    lt2.m5156N(th2);
                    this.f4648f.cancel();
                    kh0.m4780a(this.f4652p, th2);
                    Throwable thM4781b = kh0.m4781b(this.f4652p);
                    this.f4653q = null;
                    dh2Var.clear();
                    xq0Var.onError(thM4781b);
                    return;
                }
            }
            if (it != null) {
                long j = this.f4647e.get();
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        i = i2;
                        break;
                    }
                    if (m3460c(this.f4650n, z, xq0Var, dh2Var)) {
                        return;
                    }
                    try {
                        Object next = it.next();
                        i = i2;
                        xk1.m8604v(next, "The iterator returned a null value");
                        xq0Var.mo603e(next);
                        if (m3460c(this.f4650n, z, xq0Var, dh2Var)) {
                            return;
                        }
                        j2++;
                        try {
                            if (!it.hasNext()) {
                                if (objArr != false) {
                                    int i4 = this.f4654r + 1;
                                    if (i4 == this.f4646d) {
                                        this.f4654r = z ? 1 : 0;
                                        this.f4648f.mo2348d(i4);
                                    } else {
                                        this.f4654r = i4;
                                    }
                                }
                                this.f4653q = null;
                                it = null;
                                break;
                            }
                            i2 = i;
                        } catch (Throwable th3) {
                            lt2.m5156N(th3);
                            this.f4653q = null;
                            this.f4648f.cancel();
                            kh0.m4780a(this.f4652p, th3);
                            xq0Var.onError(kh0.m4781b(this.f4652p));
                            return;
                        }
                    } catch (Throwable th4) {
                        lt2.m5156N(th4);
                        this.f4653q = null;
                        this.f4648f.cancel();
                        kh0.m4780a(this.f4652p, th4);
                        xq0Var.onError(kh0.m4781b(this.f4652p));
                        return;
                    }
                }
                if (j2 == j) {
                    if (m3460c(this.f4650n, (dh2Var.isEmpty() && it == null) ? i : 0, xq0Var, dh2Var)) {
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.f4647e.addAndGet(-j2);
                }
                if (it != null) {
                }
                i2 = i;
                z = false;
            } else {
                i = i2;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            i2 = i;
            z = false;
        }
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return this.f4653q == null && this.f4649m.isEmpty();
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        if (this.f4650n || !kh0.m4780a(this.f4652p, th)) {
            AbstractC0694on.m6246n(th);
        } else {
            this.f4650n = true;
            m3461h();
        }
    }

    @Override // p000.dh2
    public final Object poll() {
        Iterator it = this.f4653q;
        while (it == null) {
            Object objPoll = this.f4649m.poll();
            if (objPoll != null) {
                it = ((Iterable) this.f4644b.apply(objPoll)).iterator();
                if (it.hasNext()) {
                    this.f4653q = it;
                    break;
                }
                it = null;
            } else {
                return null;
            }
        }
        Object next = it.next();
        xk1.m8604v(next, "The iterator returned a null value");
        if (!it.hasNext()) {
            this.f4653q = null;
        }
        return next;
    }

    @Override // p000.w22
    /* JADX INFO: renamed from: q */
    public final int mo2989q(int i) {
        return this.f4655s == 1 ? 1 : 0;
    }
}
