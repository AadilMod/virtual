package p000;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class rx1 extends se1 {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f11713a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ sx1 f11714b;

    public rx1(sx1 sx1Var) {
        this.f11714b = sx1Var;
    }

    @Override // p000.se1
    /* JADX INFO: renamed from: a */
    public final qe1 mo5478a(ux1 ux1Var) {
        if (this.f11713a.compareAndSet(false, true)) {
            sx1 sx1Var = this.f11714b;
            sx1Var.f12154v.mo2969n().execute(new RunnableC0590m1(sx1Var, 27));
        }
        return qe1.m6743b("pick_first: requesting connection");
    }
}
