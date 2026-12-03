package p000;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class da2 extends ay0 {

    /* JADX INFO: renamed from: m */
    public final ay0 f2905m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ea2 f2906n;

    public da2(ea2 ea2Var, ay0 ay0Var) {
        this.f2906n = ea2Var;
        this.f2905m = ay0Var;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: B */
    public final ak2 mo759B(vp1 vp1Var) {
        ak2 ak2VarMo759B = this.f2905m.mo759B(vp1Var);
        boolean zM240f = ak2VarMo759B.m240f();
        ea2 ea2Var = this.f2906n;
        C1058yf c1058yf = ea2Var.f3399j;
        if (zM240f) {
            fo2 fo2Var = c1058yf.f14932b;
            fo2Var.m3115d();
            fo2Var.execute(new RunnableC0590m1(c1058yf, 6));
            return ak2VarMo759B;
        }
        RunnableC0479j1 runnableC0479j1 = new RunnableC0479j1(ea2Var, 27);
        c1058yf.f14932b.m3115d();
        if (c1058yf.f14933c == null) {
            c1058yf.f14933c = vg3.m7984s();
        }
        ev1 ev1Var = c1058yf.f14934d;
        if (ev1Var != null) {
            eo2 eo2Var = (eo2) ev1Var.f3682b;
            if (!eo2Var.f3597c && !eo2Var.f3596b) {
                return ak2VarMo759B;
            }
        }
        long jM4484a = c1058yf.f14933c.m4484a();
        c1058yf.f14934d = c1058yf.f14932b.m3114c(runnableC0479j1, jM4484a, TimeUnit.NANOSECONDS, c1058yf.f14931a);
        C1058yf.f14930e.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jM4484a));
        return ak2VarMo759B;
    }
}
