package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class mh1 extends AbstractC0772qq {

    /* JADX INFO: renamed from: q */
    public static final Logger f7791q = Logger.getLogger(mh1.class.getName());

    /* JADX INFO: renamed from: r */
    public static final l60 f7792r = new l60(0);

    /* JADX INFO: renamed from: a */
    public final String f7793a;

    /* JADX INFO: renamed from: b */
    public final ScheduledFuture f7794b;

    /* JADX INFO: renamed from: c */
    public final Executor f7795c;

    /* JADX INFO: renamed from: d */
    public final C0548kx f7796d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f7797e;

    /* JADX INFO: renamed from: f */
    public ye3 f7798f;

    /* JADX INFO: renamed from: g */
    public fn1 f7799g;

    /* JADX INFO: renamed from: h */
    public AbstractC0772qq f7800h;

    /* JADX INFO: renamed from: i */
    public ak2 f7801i;

    /* JADX INFO: renamed from: j */
    public List f7802j;

    /* JADX INFO: renamed from: k */
    public n60 f7803k;

    /* JADX INFO: renamed from: l */
    public final C0548kx f7804l;

    /* JADX INFO: renamed from: m */
    public final pn1 f7805m;

    /* JADX INFO: renamed from: n */
    public final C0499jl f7806n;

    /* JADX INFO: renamed from: o */
    public final long f7807o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ nh1 f7808p;

    public mh1(nh1 nh1Var, C0548kx c0548kx, pn1 pn1Var, C0499jl c0499jl) {
        ScheduledFuture<?> scheduledFutureSchedule;
        this.f7808p = nh1Var;
        qh1 qh1Var = nh1Var.f8480d;
        Logger logger = qh1.f10921e0;
        Executor executor = c0499jl.f6242b;
        executor = executor == null ? qh1Var.f10968j : executor;
        oh1 oh1Var = qh1Var.f10967i;
        d40 d40Var = c0499jl.f6241a;
        this.f7802j = new ArrayList();
        this.f7793a = "name_resolver";
        wx0.m8388l(executor, "callExecutor");
        this.f7795c = executor;
        wx0.m8388l(oh1Var, "scheduler");
        C0548kx c0548kxM4895b = C0548kx.m4895b();
        this.f7796d = c0548kxM4895b;
        c0548kxM4895b.getClass();
        if (d40Var != null) {
            long jM2182a = d40Var.m2182a();
            scheduledFutureSchedule = oh1Var.f9039a.schedule(new j60(this, jM2182a), jM2182a, TimeUnit.NANOSECONDS);
        } else {
            scheduledFutureSchedule = null;
        }
        this.f7794b = scheduledFutureSchedule;
        this.f7804l = c0548kx;
        this.f7805m = pn1Var;
        this.f7806n = c0499jl;
        qh1Var.f10953Y.getClass();
        this.f7807o = System.nanoTime();
    }

    @Override // p000.AbstractC0772qq
    /* JADX INFO: renamed from: a */
    public final void mo3387a(String str, Throwable th) {
        ak2 ak2Var = ak2.f301f;
        ak2 ak2VarM242h = str != null ? ak2Var.m242h(str) : ak2Var.m242h("Call cancelled without message");
        if (th != null) {
            ak2VarM242h = ak2VarM242h.m241g(th);
        }
        m5341f(ak2VarM242h, false);
    }

    @Override // p000.AbstractC0772qq
    /* JADX INFO: renamed from: b */
    public final void mo4979b() {
        m5342g(new k60(this, 0));
    }

    @Override // p000.AbstractC0772qq
    /* JADX INFO: renamed from: c */
    public final void mo4980c(int i) {
        if (this.f7797e) {
            this.f7800h.mo4980c(i);
        } else {
            m5342g(new RunnableC0627n1(i, this, 2));
        }
    }

    @Override // p000.AbstractC0772qq
    /* JADX INFO: renamed from: d */
    public final void mo4981d(kw0 kw0Var) {
        if (this.f7797e) {
            this.f7800h.mo4981d(kw0Var);
        } else {
            m5342g(new RunnableC0592m3(10, this, kw0Var));
        }
    }

    @Override // p000.AbstractC0772qq
    /* JADX INFO: renamed from: e */
    public final void mo3388e(ye3 ye3Var, fn1 fn1Var) {
        ak2 ak2Var;
        boolean z;
        wx0.m8388l(fn1Var, "headers");
        wx0.m8393q("already started", this.f7798f == null);
        synchronized (this) {
            try {
                wx0.m8388l(ye3Var, "listener");
                this.f7798f = ye3Var;
                ak2Var = this.f7801i;
                z = this.f7797e;
                if (!z) {
                    n60 n60Var = new n60(this, ye3Var);
                    this.f7803k = n60Var;
                    this.f7799g = fn1Var;
                    ye3Var = n60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ak2Var != null) {
            this.f7795c.execute(new m60(this, ye3Var, ak2Var));
        } else if (z) {
            this.f7800h.mo3388e(ye3Var, fn1Var);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5341f(ak2 ak2Var, boolean z) {
        boolean z2;
        ye3 ye3Var;
        synchronized (this) {
            try {
                AbstractC0772qq abstractC0772qq = this.f7800h;
                int i = 1;
                if (abstractC0772qq == null) {
                    l60 l60Var = f7792r;
                    z2 = false;
                    wx0.m8392p(abstractC0772qq, "realCall already set to %s", abstractC0772qq == null);
                    ScheduledFuture scheduledFuture = this.f7794b;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f7800h = l60Var;
                    ye3Var = this.f7798f;
                    this.f7801i = ak2Var;
                } else {
                    if (z) {
                        return;
                    }
                    z2 = true;
                    ye3Var = null;
                }
                if (z2) {
                    m5342g(new RunnableC0592m3(9, this, ak2Var));
                } else {
                    if (ye3Var != null) {
                        this.f7795c.execute(new m60(this, ye3Var, ak2Var));
                    }
                    fn1 fn1Var = this.f7799g;
                    this.f7799g = null;
                    C0548kx c0548kx = this.f7796d;
                    C0548kx c0548kxM4896a = c0548kx.m4896a();
                    try {
                        this.f7800h.mo3388e(ye3Var, fn1Var);
                        c0548kx.m4897c(c0548kxM4896a);
                        m5343h();
                    } catch (Throwable th) {
                        c0548kx.m4897c(c0548kxM4896a);
                        throw th;
                    }
                }
                this.f7808p.f8480d.f10973o.execute(new k60(this, i));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5342g(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f7797e) {
                    runnable.run();
                } else {
                    this.f7802j.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5343h() {
        n60 n60Var;
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.f7802j.isEmpty()) {
                    break;
                }
                list = this.f7802j;
                this.f7802j = arrayList;
            }
            if (n60Var != null) {
                this.f7795c.execute(new C0921uq(this, n60Var));
            }
            list.clear();
            arrayList = list;
        }
        this.f7802j = null;
        this.f7797e = true;
        n60Var = this.f7803k;
        if (n60Var != null) {
            this.f7795c.execute(new C0921uq(this, n60Var));
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5344i() {
        int i;
        C0921uq c0921uq;
        C0548kx c0548kxM4896a = this.f7804l.m4896a();
        try {
            C0499jl c0499jl = this.f7806n;
            mg3 mg3Var = ay0.f1040a;
            this.f7808p.f8480d.f10953Y.getClass();
            AbstractC0772qq abstractC0772qqM5626h = this.f7808p.m5626h(this.f7805m, c0499jl.m4496d(mg3Var, Long.valueOf(System.nanoTime() - this.f7807o)));
            this.f7804l.m4897c(c0548kxM4896a);
            synchronized (this) {
                try {
                    AbstractC0772qq abstractC0772qq = this.f7800h;
                    i = 1;
                    c0921uq = null;
                    if (abstractC0772qq == null) {
                        wx0.m8392p(abstractC0772qq, "realCall already set to %s", abstractC0772qq == null);
                        ScheduledFuture scheduledFuture = this.f7794b;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        this.f7800h = abstractC0772qqM5626h;
                        n60 n60Var = this.f7803k;
                        if (n60Var == null) {
                            this.f7802j = null;
                            this.f7797e = true;
                        } else {
                            fn1 fn1Var = this.f7799g;
                            this.f7799g = null;
                            C0548kx c0548kx = this.f7796d;
                            C0548kx c0548kxM4896a2 = c0548kx.m4896a();
                            try {
                                this.f7800h.mo3388e(n60Var, fn1Var);
                                c0548kx.m4897c(c0548kxM4896a2);
                                c0921uq = new C0921uq(this, this.f7796d);
                            } catch (Throwable th) {
                                c0548kx.m4897c(c0548kxM4896a2);
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            qh1 qh1Var = this.f7808p.f8480d;
            if (c0921uq == null) {
                qh1Var.f10973o.execute(new k60(this, i));
                return;
            }
            Executor executor = this.f7806n.f6242b;
            if (executor == null) {
                executor = qh1Var.f10968j;
            }
            executor.execute(new RunnableC0592m3(28, this, c0921uq));
        } catch (Throwable th3) {
            this.f7804l.m4897c(c0548kxM4896a);
            throw th3;
        }
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f7800h, "realCall");
        return y90VarM8980u.toString();
    }
}
