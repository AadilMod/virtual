package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n60 extends ye3 {

    /* JADX INFO: renamed from: i */
    public final mh1 f8240i;

    /* JADX INFO: renamed from: j */
    public final ye3 f8241j;

    /* JADX INFO: renamed from: k */
    public volatile boolean f8242k;

    /* JADX INFO: renamed from: l */
    public volatile ak2 f8243l;

    /* JADX INFO: renamed from: m */
    public List f8244m = new ArrayList();

    public n60(mh1 mh1Var, ye3 ye3Var) {
        this.f8240i = mh1Var;
        this.f8241j = ye3Var;
    }

    /* JADX INFO: renamed from: O */
    public final void m5547O(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f8242k) {
                    runnable.run();
                } else {
                    this.f8244m.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: r */
    public final void mo5548r(ak2 ak2Var, fn1 fn1Var) {
        m5547O(new RunnableC0624mz(this, ak2Var, fn1Var, 2, false));
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: u */
    public final void mo5549u(fn1 fn1Var) {
        if (!this.f8242k) {
            m5547O(new RunnableC0592m3(11, this, fn1Var));
            return;
        }
        if (this.f8243l != null) {
            return;
        }
        try {
            this.f8241j.mo5549u(fn1Var);
        } catch (Throwable th) {
            this.f8243l = ak2.f301f.m241g(th).m242h("Failed to read headers");
            this.f8240i.mo3387a("Failed to read headers", th);
        }
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: v */
    public final void mo5550v(Object obj) {
        if (!this.f8242k) {
            m5547O(new RunnableC0592m3(12, this, obj));
            return;
        }
        if (this.f8243l != null) {
            return;
        }
        try {
            this.f8241j.mo5550v(obj);
        } catch (Throwable th) {
            this.f8243l = ak2.f301f.m241g(th).m242h("Failed to read message.");
            this.f8240i.mo3387a("Failed to read message.", th);
        }
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: w */
    public final void mo5551w() {
        if (!this.f8242k) {
            m5547O(new RunnableC0479j1(this, 6));
            return;
        }
        if (this.f8243l != null) {
            return;
        }
        try {
            this.f8241j.mo5551w();
        } catch (Throwable th) {
            this.f8243l = ak2.f301f.m241g(th).m242h("Failed to call onReady.");
            this.f8240i.mo3387a("Failed to call onReady.", th);
        }
    }
}
