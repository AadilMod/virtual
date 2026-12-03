package p000;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class fh1 implements InterfaceC0469ir {

    /* JADX INFO: renamed from: E */
    public static final an1 f3951E;

    /* JADX INFO: renamed from: F */
    public static final an1 f3952F;

    /* JADX INFO: renamed from: G */
    public static final ak2 f3953G;

    /* JADX INFO: renamed from: H */
    public static final Random f3954H;

    /* JADX INFO: renamed from: I */
    public static final boolean f3955I;

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ pn1 f3956A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ C0499jl f3957B;

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ C0548kx f3958C;

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ i12 f3959D;

    /* JADX INFO: renamed from: a */
    public final pn1 f3960a;

    /* JADX INFO: renamed from: b */
    public final Executor f3961b;

    /* JADX INFO: renamed from: c */
    public final fo2 f3962c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f3963d;

    /* JADX INFO: renamed from: e */
    public final fn1 f3964e;

    /* JADX INFO: renamed from: f */
    public final ca2 f3965f;

    /* JADX INFO: renamed from: g */
    public final b21 f3966g;

    /* JADX INFO: renamed from: h */
    public final boolean f3967h;

    /* JADX INFO: renamed from: i */
    public final Object f3968i;

    /* JADX INFO: renamed from: j */
    public final b02 f3969j;

    /* JADX INFO: renamed from: k */
    public final long f3970k;

    /* JADX INFO: renamed from: l */
    public final long f3971l;

    /* JADX INFO: renamed from: m */
    public final y92 f3972m;

    /* JADX INFO: renamed from: n */
    public final c61 f3973n;

    /* JADX INFO: renamed from: o */
    public volatile v92 f3974o;

    /* JADX INFO: renamed from: p */
    public final AtomicBoolean f3975p;

    /* JADX INFO: renamed from: q */
    public final AtomicInteger f3976q;

    /* JADX INFO: renamed from: r */
    public final AtomicInteger f3977r;

    /* JADX INFO: renamed from: s */
    public s31 f3978s;

    /* JADX INFO: renamed from: t */
    public long f3979t;

    /* JADX INFO: renamed from: u */
    public InterfaceC0542kr f3980u;

    /* JADX INFO: renamed from: v */
    public ph2 f3981v;

    /* JADX INFO: renamed from: w */
    public ph2 f3982w;

    /* JADX INFO: renamed from: x */
    public long f3983x;

    /* JADX INFO: renamed from: y */
    public ak2 f3984y;

    /* JADX INFO: renamed from: z */
    public boolean f3985z;

    static {
        eh1 eh1Var = fn1.f4069d;
        BitSet bitSet = cn1.f1766d;
        f3951E = new an1("grpc-previous-rpc-attempts", eh1Var);
        f3952F = new an1("grpc-retry-pushback-ms", eh1Var);
        f3953G = ak2.f301f.m242h("Stream thrown away because RetriableStream committed");
        f3954H = new Random();
        Logger logger = x01.f14169a;
        f3955I = sj0.m7294a("GRPC_EXPERIMENTAL_XDS_RLS_LB", true);
    }

    public fh1(i12 i12Var, pn1 pn1Var, fn1 fn1Var, C0499jl c0499jl, ca2 ca2Var, b21 b21Var, C0548kx c0548kx) {
        this.f3959D = i12Var;
        this.f3956A = pn1Var;
        this.f3957B = c0499jl;
        this.f3958C = c0548kx;
        qh1 qh1Var = (qh1) i12Var.f5332a;
        b02 b02Var = qh1Var.f10949U;
        long j = qh1Var.f10950V;
        long j2 = qh1Var.f10951W;
        Executor executor = c0499jl.f6242b;
        executor = executor == null ? qh1Var.f10968j : executor;
        ScheduledExecutorService scheduledExecutorServiceMo3734o = qh1Var.f10966h.f5030a.mo3734o();
        y92 y92Var = (y92) i12Var.f5333b;
        this.f3962c = new fo2(new k92());
        this.f3968i = new Object();
        this.f3973n = new c61(0);
        this.f3974o = new v92(new ArrayList(8), Collections.EMPTY_LIST, null, null, false, false, false, 0);
        this.f3975p = new AtomicBoolean();
        this.f3976q = new AtomicInteger();
        this.f3977r = new AtomicInteger();
        this.f3960a = pn1Var;
        this.f3969j = b02Var;
        this.f3970k = j;
        this.f3971l = j2;
        this.f3961b = executor;
        this.f3963d = scheduledExecutorServiceMo3734o;
        this.f3964e = fn1Var;
        this.f3965f = ca2Var;
        if (ca2Var != null) {
            this.f3983x = ca2Var.f1632b;
        }
        this.f3966g = b21Var;
        wx0.m8383g("Should not provide both retryPolicy and hedgingPolicy", ca2Var == null || b21Var == null);
        this.f3967h = b21Var != null;
        this.f3972m = y92Var;
    }

    /* JADX INFO: renamed from: n */
    public static void m3063n(fh1 fh1Var, Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            fh1Var.m3079s();
            return;
        }
        synchronized (fh1Var.f3968i) {
            try {
                ph2 ph2Var = fh1Var.f3982w;
                if (ph2Var == null) {
                    return;
                }
                ph2Var.f10335b = true;
                Future future = (Future) ph2Var.f10337d;
                ph2 ph2Var2 = new ph2(fh1Var.f3968i);
                fh1Var.f3982w = ph2Var2;
                if (future != null) {
                    future.cancel(false);
                }
                ph2Var2.m6491l(fh1Var.f3963d.schedule(new io1(6, fh1Var, ph2Var2), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: a */
    public final void mo3064a(InterfaceC0959vr interfaceC0959vr) {
        m3077q(new m92(interfaceC0959vr, 0));
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: b */
    public final boolean mo3065b() {
        Iterator it = this.f3974o.f13219c.iterator();
        while (it.hasNext()) {
            if (((x92) it.next()).f14299a.mo3065b()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: c */
    public final void mo3066c(int i) {
        m3077q(new o92(i, 1));
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: d */
    public final void mo3067d(n40 n40Var) {
        m3077q(new m92(n40Var, 2));
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: e */
    public final void mo3068e(int i) {
        v92 v92Var = this.f3974o;
        if (v92Var.f13217a) {
            v92Var.f13222f.f14299a.mo3068e(i);
        } else {
            m3077q(new o92(i, 2));
        }
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: f */
    public final void mo3069f(int i) {
        m3077q(new o92(i, 0));
    }

    @Override // p000.nk2
    public final void flush() {
        v92 v92Var = this.f3974o;
        if (v92Var.f13217a) {
            v92Var.f13222f.f14299a.flush();
        } else {
            m3077q(new n92(0));
        }
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: g */
    public final void mo3070g(ak2 ak2Var) {
        x92 x92Var;
        x92 x92Var2 = new x92(0);
        x92Var2.f14299a = new xr1();
        l92 l92VarM3075o = m3075o(x92Var2);
        Object obj = this.f3968i;
        if (l92VarM3075o != null) {
            synchronized (obj) {
                this.f3974o = this.f3974o.m7957e(x92Var2);
            }
            l92VarM3075o.run();
            m3081u(ak2Var, EnumC0505jr.f6372a, new fn1());
            return;
        }
        synchronized (obj) {
            try {
                if (this.f3974o.f13219c.contains(this.f3974o.f13222f)) {
                    x92Var = this.f3974o.f13222f;
                } else {
                    this.f3984y = ak2Var;
                    x92Var = null;
                }
                v92 v92Var = this.f3974o;
                this.f3974o = new v92(v92Var.f13218b, v92Var.f13219c, v92Var.f13220d, v92Var.f13222f, true, v92Var.f13217a, v92Var.f13224h, v92Var.f13221e);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (x92Var != null) {
            x92Var.f14299a.mo3070g(ak2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0068 A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:27:0x0047, B:29:0x0057, B:31:0x005b, B:35:0x0068, B:38:0x0074), top: B:50:0x0047 }] */
    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: h */
    public final void mo2736h(InterfaceC0542kr interfaceC0542kr) {
        ak2 ak2Var;
        ph2 ph2Var;
        this.f3980u = interfaceC0542kr;
        if2 if2Var = ((qh1) this.f3959D.f5332a).f10934F;
        synchronized (if2Var.f5506b) {
            try {
                ak2Var = (ak2) if2Var.f5508d;
                ph2Var = null;
                if (ak2Var == null) {
                    ((HashSet) if2Var.f5507c).add(this);
                    ak2Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ak2Var != null) {
            mo3070g(ak2Var);
            return;
        }
        synchronized (this.f3968i) {
            this.f3974o.f13218b.add(new u92(this));
        }
        x92 x92VarM3076p = m3076p(0, false, false);
        if (x92VarM3076p == null) {
            return;
        }
        if (this.f3967h) {
            synchronized (this.f3968i) {
                try {
                    this.f3974o = this.f3974o.m7953a(x92VarM3076p);
                    if (m3080t(this.f3974o)) {
                        y92 y92Var = this.f3972m;
                        if (y92Var == null) {
                            ph2Var = new ph2(this.f3968i);
                            this.f3982w = ph2Var;
                        } else {
                            if (y92Var.f14803d.get() > y92Var.f14801b) {
                                ph2Var = new ph2(this.f3968i);
                                this.f3982w = ph2Var;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (ph2Var != null) {
                ph2Var.m6491l(this.f3963d.schedule(new io1(6, this, ph2Var), this.f3966g.f1110b, TimeUnit.NANOSECONDS));
            }
        }
        m3078r(x92VarM3076p);
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: i */
    public final void mo2737i(c61 c61Var) {
        v92 v92Var;
        synchronized (this.f3968i) {
            c61Var.m1311a(this.f3973n, "closed");
            v92Var = this.f3974o;
        }
        if (v92Var.f13222f != null) {
            c61 c61Var2 = new c61(0);
            v92Var.f13222f.f14299a.mo2737i(c61Var2);
            c61Var.m1311a(c61Var2, "committed");
            return;
        }
        c61 c61Var3 = new c61(0);
        for (x92 x92Var : v92Var.f13219c) {
            c61 c61Var4 = new c61(0);
            x92Var.f14299a.mo2737i(c61Var4);
            c61Var3.f1579b.add(String.valueOf(c61Var4));
        }
        c61Var.m1311a(c61Var3, "open");
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: j */
    public final void mo3071j(d40 d40Var) {
        m3077q(new m92(d40Var, 1));
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: k */
    public final void mo3072k(n02 n02Var) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: l */
    public final void mo3073l() {
        m3077q(new n92(2));
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: m */
    public final void mo3074m() {
        m3077q(new n92(1));
    }

    /* JADX INFO: renamed from: o */
    public final l92 m3075o(x92 x92Var) {
        List list;
        boolean z;
        Collection collectionSingleton;
        Future future;
        Future future2;
        synchronized (this.f3968i) {
            try {
                if (this.f3974o.f13222f != null) {
                    return null;
                }
                Collection collection = this.f3974o.f13219c;
                v92 v92Var = this.f3974o;
                wx0.m8393q("Already committed", v92Var.f13222f == null);
                List list2 = v92Var.f13218b;
                if (v92Var.f13219c.contains(x92Var)) {
                    list = null;
                    collectionSingleton = Collections.singleton(x92Var);
                    z = true;
                } else {
                    list = list2;
                    z = false;
                    collectionSingleton = Collections.EMPTY_LIST;
                }
                this.f3974o = new v92(list, collectionSingleton, v92Var.f13220d, x92Var, v92Var.f13223g, z, v92Var.f13224h, v92Var.f13221e);
                ((AtomicLong) this.f3969j.f1076a).addAndGet(-this.f3979t);
                ph2 ph2Var = this.f3981v;
                boolean z2 = ph2Var != null ? ph2Var.f10335b : false;
                boolean z3 = ph2Var != null;
                if (z3) {
                    ph2Var.f10335b = true;
                    future = (Future) ph2Var.f10337d;
                    this.f3981v = null;
                } else {
                    future = null;
                }
                ph2 ph2Var2 = this.f3982w;
                if (ph2Var2 != null) {
                    ph2Var2.f10335b = true;
                    Future future3 = (Future) ph2Var2.f10337d;
                    this.f3982w = null;
                    future2 = future3;
                } else {
                    future2 = null;
                }
                return new l92(this, collection, x92Var, z3, future, z2, future2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final x92 m3076p(int i, boolean z, boolean z2) {
        AtomicInteger atomicInteger;
        int i2;
        do {
            atomicInteger = this.f3977r;
            i2 = atomicInteger.get();
            if (i2 < 0) {
                return null;
            }
        } while (!atomicInteger.compareAndSet(i2, i2 + 1));
        x92 x92Var = new x92(i);
        q92 q92Var = new q92(new s92(this, x92Var));
        fn1 fn1Var = new fn1();
        fn1Var.m3109d(this.f3964e);
        if (i > 0) {
            fn1Var.m3111f(f3951E, String.valueOf(i));
        }
        C0499jl c0499jl = this.f3957B;
        c0499jl.getClass();
        List list = c0499jl.f6245e;
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(q92Var);
        C0463il c0463ilM4493c = C0499jl.m4493c(c0499jl);
        c0463ilM4493c.f5647e = Collections.unmodifiableList(arrayList);
        C0499jl c0499jl2 = new C0499jl(c0463ilM4493c);
        ay0[] ay0VarArrM8424c = x01.m8424c(c0499jl2, fn1Var, i, z, z2);
        C0548kx c0548kx = this.f3958C;
        C0548kx c0548kxM4896a = c0548kx.m4896a();
        try {
            InterfaceC0469ir interfaceC0469irMo3091e = ((qh1) this.f3959D.f5332a).f10933E.mo3091e(this.f3956A, fn1Var, c0499jl2, ay0VarArrM8424c);
            c0548kx.m4897c(c0548kxM4896a);
            x92Var.f14299a = interfaceC0469irMo3091e;
            return x92Var;
        } catch (Throwable th) {
            c0548kx.m4897c(c0548kxM4896a);
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m3077q(r92 r92Var) {
        Collection collection;
        synchronized (this.f3968i) {
            try {
                if (!this.f3974o.f13217a) {
                    this.f3974o.f13218b.add(r92Var);
                }
                collection = this.f3974o.f13219c;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            r92Var.mo5280a((x92) it.next());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x008d, code lost:
    
        r2 = r3.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0092, code lost:
    
        if (r5 >= r2) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0094, code lost:
    
        r6 = r3.get(r5);
        r5 = r5 + 1;
        r6 = (p000.r92) r6;
        r6.mo5280a(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a1, code lost:
    
        if ((r6 instanceof p000.u92) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a3, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a4, code lost:
    
        r6 = r9.f3974o;
        r8 = r6.f13222f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a8, code lost:
    
        if (r8 == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00aa, code lost:
    
        if (r8 == r10) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00af, code lost:
    
        if (r6.f13223g == false) goto L66;
     */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3078r(x92 x92Var) {
        int iMin;
        boolean z = false;
        RunnableC0479j1 runnableC0479j1 = null;
        int i = 0;
        boolean z2 = false;
        ArrayList arrayList = null;
        while (true) {
            synchronized (this.f3968i) {
                try {
                    v92 v92Var = this.f3974o;
                    x92 x92Var2 = v92Var.f13222f;
                    if (x92Var2 == null || x92Var2 == x92Var) {
                        if (!v92Var.f13223g) {
                            if (i == v92Var.f13218b.size()) {
                                this.f3974o = v92Var.m7957e(x92Var);
                                if (!mo3065b()) {
                                    return;
                                } else {
                                    runnableC0479j1 = new RunnableC0479j1(this, 25);
                                }
                            } else {
                                if (x92Var.f14300b) {
                                    return;
                                }
                                iMin = Math.min(i + 128, v92Var.f13218b.size());
                                if (arrayList == null) {
                                    arrayList = new ArrayList(v92Var.f13218b.subList(i, iMin));
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(v92Var.f13218b.subList(i, iMin));
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i = iMin;
        }
        if (runnableC0479j1 != null) {
            this.f3962c.execute(runnableC0479j1);
            return;
        }
        if (!z2) {
            x92Var.f14299a.mo2736h(new ev1(14, this, x92Var, z));
        }
        x92Var.f14299a.mo3070g(this.f3974o.f13222f == x92Var ? this.f3984y : f3953G);
    }

    /* JADX INFO: renamed from: s */
    public final void m3079s() {
        Future future;
        synchronized (this.f3968i) {
            try {
                ph2 ph2Var = this.f3982w;
                future = null;
                if (ph2Var != null) {
                    ph2Var.f10335b = true;
                    Future future2 = (Future) ph2Var.f10337d;
                    this.f3982w = null;
                    future = future2;
                }
                v92 v92Var = this.f3974o;
                if (!v92Var.f13224h) {
                    v92Var = new v92(v92Var.f13218b, v92Var.f13219c, v92Var.f13220d, v92Var.f13222f, v92Var.f13223g, v92Var.f13217a, true, v92Var.f13221e);
                }
                this.f3974o = v92Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m3080t(v92 v92Var) {
        return v92Var.f13222f == null && v92Var.f13221e < this.f3966g.f1109a && !v92Var.f13224h;
    }

    /* JADX INFO: renamed from: u */
    public final void m3081u(ak2 ak2Var, EnumC0505jr enumC0505jr, fn1 fn1Var) {
        this.f3978s = new s31(ak2Var, enumC0505jr, fn1Var, 17);
        if (this.f3977r.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            this.f3962c.execute(new RunnableC0707p(this, ak2Var, enumC0505jr, fn1Var, 5));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m3082v(kw0 kw0Var) {
        v92 v92Var = this.f3974o;
        if (!v92Var.f13217a) {
            m3077q(new p92(this, kw0Var));
            return;
        }
        InterfaceC0469ir interfaceC0469ir = v92Var.f13222f.f14299a;
        o02 o02Var = (o02) this.f3960a.f10397f;
        o02Var.getClass();
        interfaceC0469ir.mo3072k(new n02(kw0Var, o02Var.f8804a));
    }
}
