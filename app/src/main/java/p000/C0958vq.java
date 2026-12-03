package p000;

import java.nio.charset.Charset;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: vq */
/* JADX INFO: loaded from: classes.dex */
public final class C0958vq extends AbstractC0772qq {

    /* JADX INFO: renamed from: o */
    public static final Logger f13499o = Logger.getLogger(C0958vq.class.getName());

    /* JADX INFO: renamed from: p */
    public static final double f13500p;

    /* JADX INFO: renamed from: a */
    public final pn1 f13501a;

    /* JADX INFO: renamed from: b */
    public final Executor f13502b;

    /* JADX INFO: renamed from: c */
    public final boolean f13503c;

    /* JADX INFO: renamed from: d */
    public final if2 f13504d;

    /* JADX INFO: renamed from: e */
    public final C0548kx f13505e;

    /* JADX INFO: renamed from: f */
    public RunnableC0809rq f13506f;

    /* JADX INFO: renamed from: g */
    public final boolean f13507g;

    /* JADX INFO: renamed from: h */
    public C0499jl f13508h;

    /* JADX INFO: renamed from: i */
    public InterfaceC0469ir f13509i;

    /* JADX INFO: renamed from: j */
    public boolean f13510j;

    /* JADX INFO: renamed from: k */
    public boolean f13511k;

    /* JADX INFO: renamed from: l */
    public final i12 f13512l;

    /* JADX INFO: renamed from: m */
    public final ScheduledExecutorService f13513m;

    /* JADX INFO: renamed from: n */
    public n40 f13514n = n40.f8201d;

    static {
        "gzip".getBytes(Charset.forName("US-ASCII"));
        f13500p = 1.0E9d;
    }

    public C0958vq(pn1 pn1Var, Executor executor, C0499jl c0499jl, i12 i12Var, ScheduledExecutorService scheduledExecutorService, if2 if2Var) {
        C0400gv c0400gv = C0400gv.f4697b;
        this.f13501a = pn1Var;
        Object obj = pn1Var.f10395d;
        System.identityHashCode(this);
        pw1.f10539a.getClass();
        if (executor == l90.f7146a) {
            this.f13502b = new we2();
            this.f13503c = true;
        } else {
            this.f13502b = new ze2(executor);
            this.f13503c = false;
        }
        this.f13504d = if2Var;
        this.f13505e = C0548kx.m4895b();
        on1 on1Var = (on1) pn1Var.f10394c;
        this.f13507g = on1Var == on1.f9877a || on1Var == on1.f9878b;
        this.f13508h = c0499jl;
        this.f13512l = i12Var;
        this.f13513m = scheduledExecutorService;
    }

    @Override // p000.AbstractC0772qq
    /* JADX INFO: renamed from: a */
    public final void mo3387a(String str, Throwable th) {
        pw1.m6598c();
        try {
            pw1.m6596a();
            m8026f(str, th);
            pw1.f10539a.getClass();
        } catch (Throwable th2) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // p000.AbstractC0772qq
    /* JADX INFO: renamed from: b */
    public final void mo4979b() {
        pw1.m6598c();
        try {
            pw1.m6596a();
            wx0.m8393q("Not started", this.f13509i != null);
            wx0.m8393q("call was cancelled", !this.f13510j);
            wx0.m8393q("call already half-closed", !this.f13511k);
            this.f13511k = true;
            this.f13509i.mo3074m();
            pw1.f10539a.getClass();
        } catch (Throwable th) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.AbstractC0772qq
    /* JADX INFO: renamed from: c */
    public final void mo4980c(int i) {
        pw1.m6598c();
        try {
            pw1.m6596a();
            wx0.m8393q("Not started", this.f13509i != null);
            wx0.m8383g("Number requested must be non-negative", i >= 0);
            this.f13509i.mo3068e(i);
            pw1.f10539a.getClass();
        } catch (Throwable th) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.AbstractC0772qq
    /* JADX INFO: renamed from: d */
    public final void mo4981d(kw0 kw0Var) {
        pw1.m6598c();
        try {
            pw1.m6596a();
            m8027g(kw0Var);
            pw1.f10539a.getClass();
        } catch (Throwable th) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.AbstractC0772qq
    /* JADX INFO: renamed from: e */
    public final void mo3388e(ye3 ye3Var, fn1 fn1Var) {
        pw1.m6598c();
        try {
            pw1.m6596a();
            m8028h(ye3Var, fn1Var);
            pw1.f10539a.getClass();
        } catch (Throwable th) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m8026f(String str, Throwable th) {
        if (str == null && th == null) {
            th = new CancellationException("Cancelled without a message or cause");
            f13499o.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th);
        }
        if (this.f13510j) {
            return;
        }
        this.f13510j = true;
        try {
            if (this.f13509i != null) {
                ak2 ak2Var = ak2.f301f;
                ak2 ak2VarM242h = str != null ? ak2Var.m242h(str) : ak2Var.m242h("Call cancelled without message");
                if (th != null) {
                    ak2VarM242h = ak2VarM242h.m241g(th);
                }
                this.f13509i.mo3070g(ak2VarM242h);
            }
        } finally {
            RunnableC0809rq runnableC0809rq = this.f13506f;
            if (runnableC0809rq != null) {
                runnableC0809rq.m7074b();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m8027g(kw0 kw0Var) {
        wx0.m8393q("Not started", this.f13509i != null);
        wx0.m8393q("call was cancelled", !this.f13510j);
        wx0.m8393q("call was half-closed", !this.f13511k);
        try {
            InterfaceC0469ir interfaceC0469ir = this.f13509i;
            if (interfaceC0469ir instanceof fh1) {
                ((fh1) interfaceC0469ir).m3082v(kw0Var);
            } else {
                o02 o02Var = (o02) this.f13501a.f10397f;
                o02Var.getClass();
                interfaceC0469ir.mo3072k(new n02(kw0Var, o02Var.f8804a));
            }
            if (this.f13507g) {
                return;
            }
            this.f13509i.flush();
        } catch (Error e) {
            this.f13509i.mo3070g(ak2.f301f.m242h("Client sendMessage() failed with Error"));
            throw e;
        } catch (RuntimeException e2) {
            this.f13509i.mo3070g(ak2.f301f.m241g(e2).m242h("Failed to stream message"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008c  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a0  */
    /* JADX INFO: renamed from: h */
    public final void m8028h(ye3 ye3Var, fn1 fn1Var) {
        boolean z;
        InterfaceC0469ir fh1Var;
        ScheduledExecutorService scheduledExecutorService;
        C0499jl c0499jl;
        po2 po2Var = po2.f10419b;
        wx0.m8393q("Already started", this.f13509i == null);
        wx0.m8393q("call was cancelled", !this.f13510j);
        wx0.m8388l(ye3Var, "observer");
        wx0.m8388l(fn1Var, "headers");
        this.f13505e.getClass();
        C0499jl c0499jl2 = this.f13508h;
        mg3 mg3Var = xh1.f14415g;
        xh1 xh1Var = (xh1) c0499jl2.m4494a(mg3Var);
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (xh1Var != null) {
            Integer num = xh1Var.f14419d;
            Integer num2 = xh1Var.f14418c;
            Long l = xh1Var.f14416a;
            if (l != null) {
                long jLongValue = l.longValue();
                Objects.requireNonNull(timeUnit, "units");
                d40 d40Var = new d40(jLongValue);
                d40 d40Var2 = this.f13508h.f6241a;
                if (d40Var2 == null) {
                    C0499jl c0499jl3 = this.f13508h;
                    c0499jl3.getClass();
                    C0463il c0463ilM4493c = C0499jl.m4493c(c0499jl3);
                    c0463ilM4493c.f5643a = d40Var;
                    this.f13508h = new C0499jl(c0463ilM4493c);
                } else {
                    vg3 vg3Var = d40Var.f2846a;
                    if (vg3Var != d40Var2.f2846a) {
                        StringBuilder sb = new StringBuilder("Tickers (");
                        sb.append(vg3Var);
                        vg3 vg3Var2 = d40Var2.f2846a;
                        sb.append(" and ");
                        sb.append(vg3Var2);
                        sb.append(") don't match. Custom Ticker should only be used in tests!");
                        throw new AssertionError(sb.toString());
                    }
                    if (Long.compare(d40Var.f2847b, d40Var2.f2847b) < 0) {
                        C0499jl c0499jl4 = this.f13508h;
                        c0499jl4.getClass();
                        C0463il c0463ilM4493c2 = C0499jl.m4493c(c0499jl4);
                        c0463ilM4493c2.f5643a = d40Var;
                        this.f13508h = new C0499jl(c0463ilM4493c2);
                    }
                }
            }
            Boolean bool = xh1Var.f14417b;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                C0499jl c0499jl5 = this.f13508h;
                c0499jl5.getClass();
                if (zBooleanValue) {
                    C0463il c0463ilM4493c3 = C0499jl.m4493c(c0499jl5);
                    c0463ilM4493c3.f5648f = Boolean.TRUE;
                    c0499jl = new C0499jl(c0463ilM4493c3);
                } else {
                    C0463il c0463ilM4493c4 = C0499jl.m4493c(c0499jl5);
                    c0463ilM4493c4.f5648f = Boolean.FALSE;
                    c0499jl = new C0499jl(c0463ilM4493c4);
                }
                this.f13508h = c0499jl;
            }
            if (num2 != null) {
                C0499jl c0499jl6 = this.f13508h;
                Integer num3 = c0499jl6.f6247g;
                if (num3 != null) {
                    int iMin = Math.min(num3.intValue(), num2.intValue());
                    wx0.m8381e(iMin, "invalid maxsize %s", iMin >= 0);
                    C0463il c0463ilM4493c5 = C0499jl.m4493c(c0499jl6);
                    c0463ilM4493c5.f5649g = Integer.valueOf(iMin);
                    this.f13508h = new C0499jl(c0463ilM4493c5);
                } else {
                    int iIntValue = num2.intValue();
                    wx0.m8381e(iIntValue, "invalid maxsize %s", iIntValue >= 0);
                    C0463il c0463ilM4493c6 = C0499jl.m4493c(c0499jl6);
                    c0463ilM4493c6.f5649g = num2;
                    this.f13508h = new C0499jl(c0463ilM4493c6);
                }
            }
            if (num != null) {
                C0499jl c0499jl7 = this.f13508h;
                Integer num4 = c0499jl7.f6248h;
                if (num4 != null) {
                    int iMin2 = Math.min(num4.intValue(), num.intValue());
                    wx0.m8381e(iMin2, "invalid maxsize %s", iMin2 >= 0);
                    C0463il c0463ilM4493c7 = C0499jl.m4493c(c0499jl7);
                    c0463ilM4493c7.f5650h = Integer.valueOf(iMin2);
                    this.f13508h = new C0499jl(c0463ilM4493c7);
                } else {
                    int iIntValue2 = num.intValue();
                    wx0.m8381e(iIntValue2, "invalid maxsize %s", iIntValue2 >= 0);
                    C0463il c0463ilM4493c8 = C0499jl.m4493c(c0499jl7);
                    c0463ilM4493c8.f5650h = num;
                    this.f13508h = new C0499jl(c0463ilM4493c8);
                }
            }
        }
        this.f13508h.getClass();
        n40 n40Var = this.f13514n;
        fn1Var.m3106a(x01.f14176h);
        fn1Var.m3106a(x01.f14172d);
        cn1 cn1Var = x01.f14173e;
        fn1Var.m3106a(cn1Var);
        byte[] bArr = n40Var.f8203b;
        if (bArr.length != 0) {
            fn1Var.m3111f(cn1Var, bArr);
        }
        fn1Var.m3106a(x01.f14174f);
        fn1Var.m3106a(x01.f14175g);
        d40 d40Var3 = this.f13508h.f6241a;
        this.f13505e.getClass();
        d40 d40Var4 = d40Var3 == null ? null : d40Var3;
        if (d40Var4 != null) {
            this.f13505e.getClass();
            if (d40Var4.equals(null)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        RunnableC0809rq runnableC0809rq = new RunnableC0809rq(this, d40Var4, z);
        this.f13506f = runnableC0809rq;
        if (d40Var4 == null || runnableC0809rq.f11636c > 0) {
            b21 b21Var = null;
            i12 i12Var = this.f13512l;
            pn1 pn1Var = this.f13501a;
            C0499jl c0499jl8 = this.f13508h;
            C0548kx c0548kx = this.f13505e;
            qh1 qh1Var = (qh1) i12Var.f5332a;
            if (qh1Var.f10952X) {
                xh1 xh1Var2 = (xh1) c0499jl8.m4494a(mg3Var);
                ca2 ca2Var = xh1Var2 == null ? null : xh1Var2.f14420e;
                if (xh1Var2 != null) {
                    b21Var = xh1Var2.f14421f;
                }
                fh1Var = new fh1(i12Var, pn1Var, fn1Var, c0499jl8, ca2Var, b21Var, c0548kx);
            } else {
                ay0[] ay0VarArrM8424c = x01.m8424c(c0499jl8, fn1Var, 0, false, false);
                C0548kx c0548kxM4896a = c0548kx.m4896a();
                try {
                    fh1Var = qh1Var.f10933E.mo3091e(pn1Var, fn1Var, c0499jl8, ay0VarArrM8424c);
                    c0548kx.m4897c(c0548kxM4896a);
                } catch (Throwable th) {
                    c0548kx.m4897c(c0548kxM4896a);
                    throw th;
                }
            }
            this.f13509i = fh1Var;
        } else {
            ay0[] ay0VarArrM8424c2 = x01.m8424c(this.f13508h, fn1Var, 0, false, false);
            String str = z ? "Context" : "CallOptions";
            Long l2 = (Long) this.f13508h.m4494a(ay0.f1040a);
            double d = this.f13506f.f11636c;
            double d2 = f13500p;
            this.f13509i = new ej0(ak2.f303h.m242h(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str, Double.valueOf(d / d2), Double.valueOf(l2 == null ? 0.0d : l2.longValue() / d2))), EnumC0505jr.f6372a, ay0VarArrM8424c2);
        }
        if (this.f13503c) {
            this.f13509i.mo3073l();
        }
        this.f13508h.getClass();
        Integer num5 = this.f13508h.f6247g;
        if (num5 != null) {
            this.f13509i.mo3069f(num5.intValue());
        }
        Integer num6 = this.f13508h.f6248h;
        if (num6 != null) {
            this.f13509i.mo3066c(num6.intValue());
        }
        if (d40Var4 != null) {
            this.f13509i.mo3071j(d40Var4);
        }
        this.f13509i.mo3064a(po2Var);
        this.f13509i.mo3067d(this.f13514n);
        if2 if2Var = this.f13504d;
        ((cg1) if2Var.f5507c).mo99l();
        ((vq2) if2Var.f5506b).mo7987p();
        this.f13509i.mo2736h(new o51(this, ye3Var));
        RunnableC0809rq runnableC0809rq2 = this.f13506f;
        if (runnableC0809rq2.f11638e) {
            return;
        }
        if (runnableC0809rq2.f11635b && !runnableC0809rq2.f11634a && (scheduledExecutorService = runnableC0809rq2.f11639f.f13513m) != null) {
            runnableC0809rq2.f11637d = scheduledExecutorService.schedule(new pf1(runnableC0809rq2), runnableC0809rq2.f11636c, timeUnit);
        }
        runnableC0809rq2.f11639f.f13505e.getClass();
        Logger logger = C0548kx.f6986a;
        if (runnableC0809rq2.f11638e) {
            runnableC0809rq2.m7074b();
        }
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f13501a, "method");
        return y90VarM8980u.toString();
    }
}
