package p000;

import java.util.logging.Logger;

/* JADX INFO: renamed from: q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0744q extends AbstractC0664o1 implements InterfaceC0469ir {

    /* JADX INFO: renamed from: h */
    public static final Logger f10607h = Logger.getLogger(AbstractC0744q.class.getName());

    /* JADX INFO: renamed from: b */
    public final et2 f10608b;

    /* JADX INFO: renamed from: c */
    public final ot0 f10609c;

    /* JADX INFO: renamed from: d */
    public final boolean f10610d;

    /* JADX INFO: renamed from: e */
    public final boolean f10611e;

    /* JADX INFO: renamed from: f */
    public fn1 f10612f;

    /* JADX INFO: renamed from: g */
    public volatile boolean f10613g;

    public AbstractC0744q(eh1 eh1Var, yj2 yj2Var, et2 et2Var, fn1 fn1Var, C0499jl c0499jl, boolean z) {
        wx0.m8388l(fn1Var, "headers");
        wx0.m8388l(et2Var, "transportTracer");
        this.f10608b = et2Var;
        this.f10610d = !Boolean.TRUE.equals(c0499jl.m4494a(x01.f14182n));
        this.f10611e = z;
        if (z) {
            this.f10609c = new C0662o(this, fn1Var, yj2Var);
        } else {
            this.f10609c = new fm1(this, eh1Var, yj2Var);
            this.f10612f = fn1Var;
        }
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: b */
    public final boolean mo3065b() {
        return ((rt1) this).f11674m.m6849i() && !this.f10613g;
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: c */
    public final void mo3066c(int i) {
        this.f10609c.mo3099c(i);
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: d */
    public final void mo3067d(n40 n40Var) {
        qt1 qt1Var = ((rt1) this).f11674m;
        wx0.m8393q("Already called start", qt1Var.f11152k == null);
        wx0.m8388l(n40Var, "decompressorRegistry");
        qt1Var.f11153l = n40Var;
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: f */
    public final void mo3069f(int i) {
        ((rt1) this).f11674m.f11142a.f1739b = i;
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: g */
    public final void mo3070g(ak2 ak2Var) {
        wx0.m8383g("Should not cancel with OK status", !ak2Var.m240f());
        this.f10613g = true;
        C0777qv c0777qv = ((rt1) this).f11675n;
        c0777qv.getClass();
        pw1.m6598c();
        try {
            synchronized (((rt1) c0777qv.f11180b).f11674m.f11164w) {
                ((rt1) c0777qv.f11180b).f11674m.m6845d(ak2Var, true, null);
            }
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

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: h */
    public final void mo2736h(InterfaceC0542kr interfaceC0542kr) {
        rt1 rt1Var = (rt1) this;
        qt1 qt1Var = rt1Var.f11674m;
        wx0.m8393q("Already called setListener", qt1Var.f11152k == null);
        wx0.m8388l(interfaceC0542kr, "listener");
        qt1Var.f11152k = interfaceC0542kr;
        if (this.f10611e) {
            return;
        }
        rt1Var.f11675n.m6865H(this.f10612f, null);
        this.f10612f = null;
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: i */
    public final void mo2737i(c61 c61Var) {
        c61Var.m1311a(((rt1) this).f11676o.f6118a.get(zx0.f15759b), "remote_addr");
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: j */
    public final void mo3071j(d40 d40Var) {
        fn1 fn1Var = this.f10612f;
        an1 an1Var = x01.f14171c;
        fn1Var.m3106a(an1Var);
        this.f10612f.m3111f(an1Var, Long.valueOf(d40Var.m2182a()));
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: m */
    public final void mo3074m() {
        rt1 rt1Var = (rt1) this;
        if (rt1Var.f11674m.f11156o) {
            return;
        }
        rt1Var.f11674m.f11156o = true;
        this.f10609c.close();
    }

    /* JADX INFO: renamed from: n */
    public final void m6616n(du1 du1Var, boolean z, boolean z2, int i) {
        C0802rj c0802rj;
        wx0.m8383g("null frame before EOS", du1Var != null || z);
        C0777qv c0777qv = ((rt1) this).f11675n;
        c0777qv.getClass();
        pw1.m6598c();
        try {
            if (du1Var == null) {
                c0802rj = rt1.f11669q;
            } else {
                c0802rj = du1Var.f3183a;
                int i2 = (int) c0802rj.f11564b;
                if (i2 > 0) {
                    qt1 qt1Var = ((rt1) c0777qv.f11180b).f11674m;
                    synchronized (qt1Var.f11143b) {
                        qt1Var.f11146e += i2;
                    }
                }
            }
            synchronized (((rt1) c0777qv.f11180b).f11674m.f11164w) {
                qt1.m6841b(((rt1) c0777qv.f11180b).f11674m, c0802rj, z, z2);
                et2 et2Var = ((rt1) c0777qv.f11180b).f10608b;
                if (i == 0) {
                    et2Var.getClass();
                } else {
                    et2Var.getClass();
                    et2Var.f3673a.mo7987p();
                }
            }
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
}
