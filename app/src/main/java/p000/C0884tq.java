package p000;

import java.util.logging.Level;

/* JADX INFO: renamed from: tq */
/* JADX INFO: loaded from: classes.dex */
public final class C0884tq extends AbstractRunnableC1091zb {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ak2 f12495c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ fn1 f12496d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ o51 f12497e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0884tq(o51 o51Var, ak2 ak2Var, fn1 fn1Var) {
        super(((C0958vq) o51Var.f8861d).f13505e, 1);
        this.f12497e = o51Var;
        this.f12495c = ak2Var;
        this.f12496d = fn1Var;
    }

    @Override // p000.AbstractRunnableC1091zb
    /* JADX INFO: renamed from: b */
    public final void mo5254b() {
        pw1.m6598c();
        try {
            pw1.m6596a();
            g41 g41Var = pw1.f10539a;
            g41Var.getClass();
            m7578c();
            g41Var.getClass();
        } catch (Throwable th) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7578c() {
        fn1 fn1Var;
        o51 o51Var = this.f12497e;
        C0958vq c0958vq = (C0958vq) o51Var.f8861d;
        c0958vq.f13506f.m7074b();
        ak2 ak2Var = (ak2) o51Var.f8860c;
        if (ak2Var != null) {
            fn1Var = new fn1();
        } else {
            ak2Var = this.f12495c;
            fn1Var = this.f12496d;
        }
        try {
            try {
                ((ye3) o51Var.f8859b).mo5548r(ak2Var, fn1Var);
            } catch (RuntimeException e) {
                C0958vq.f13499o.log(Level.WARNING, "Exception thrown by onClose() in ClientCall", (Throwable) e);
            }
            if2 if2Var = c0958vq.f13504d;
            if (ak2Var.m240f()) {
                ((cg1) if2Var.f5508d).mo99l();
            } else {
                ((cg1) if2Var.f5509e).mo99l();
            }
        } catch (Throwable th) {
            if2 if2Var2 = c0958vq.f13504d;
            if (ak2Var.m240f()) {
                ((cg1) if2Var2.f5508d).mo99l();
            } else {
                ((cg1) if2Var2.f5509e).mo99l();
            }
            throw th;
        }
    }
}
