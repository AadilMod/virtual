package p000;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: mb */
/* JADX INFO: loaded from: classes.dex */
public final class C0600mb implements yg0 {

    /* JADX INFO: renamed from: a */
    public final Executor f7691a;

    /* JADX INFO: renamed from: b */
    public final f22 f7692b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f7693c = false;

    public C0600mb(Executor executor, f22 f22Var) {
        this.f7691a = executor;
        this.f7692b = f22Var;
    }

    @Override // p000.yg0
    /* JADX INFO: renamed from: a */
    public final void mo2572a(Object obj, vm0 vm0Var) {
        this.f7691a.execute(new RunnableC0563lb(this, obj, vm0Var, 0));
    }
}
