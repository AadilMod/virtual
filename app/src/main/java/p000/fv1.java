package p000;

import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class fv1 {

    /* JADX INFO: renamed from: a */
    public kv1 f4227a;

    /* JADX INFO: renamed from: d */
    public Long f4230d;

    /* JADX INFO: renamed from: e */
    public int f4231e;

    /* JADX INFO: renamed from: b */
    public volatile ev1 f4228b = new ev1(0);

    /* JADX INFO: renamed from: c */
    public ev1 f4229c = new ev1(0);

    /* JADX INFO: renamed from: f */
    public final HashSet f4232f = new HashSet();

    public fv1(kv1 kv1Var) {
        this.f4227a = kv1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m3166a(ov1 ov1Var) {
        if (m3169d() && !ov1Var.f9972q) {
            ov1Var.m6352N();
        } else if (!m3169d() && ov1Var.f9972q) {
            ov1Var.f9972q = false;
            C0290dw c0290dw = ov1Var.f9973r;
            if (c0290dw != null) {
                ov1Var.f9974s.mo4278a(c0290dw);
                ov1Var.f9975t.mo6260k(2, "Subchannel unejected: {0}", ov1Var);
            }
        }
        ov1Var.f9971p = this;
        this.f4232f.add(ov1Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m3167b(long j) {
        this.f4230d = Long.valueOf(j);
        this.f4231e++;
        Iterator it = this.f4232f.iterator();
        while (it.hasNext()) {
            ((ov1) it.next()).m6352N();
        }
    }

    /* JADX INFO: renamed from: c */
    public final long m3168c() {
        return ((AtomicLong) this.f4229c.f3683c).get() + ((AtomicLong) this.f4229c.f3682b).get();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3169d() {
        return this.f4230d != null;
    }

    /* JADX INFO: renamed from: e */
    public final void m3170e() {
        wx0.m8393q("not currently ejected", this.f4230d != null);
        this.f4230d = null;
        for (ov1 ov1Var : this.f4232f) {
            ov1Var.f9972q = false;
            C0290dw c0290dw = ov1Var.f9973r;
            if (c0290dw != null) {
                ov1Var.f9974s.mo4278a(c0290dw);
                ov1Var.f9975t.mo6260k(2, "Subchannel unejected: {0}", ov1Var);
            }
        }
    }

    public final String toString() {
        return "EndpointTracker{subchannels=" + this.f4232f + '}';
    }
}
