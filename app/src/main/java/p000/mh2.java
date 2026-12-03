package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class mh2 extends ad2 {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f7809a;

    /* JADX INFO: renamed from: b */
    public final C0962vu f7810b = new C0962vu(0);

    /* JADX INFO: renamed from: c */
    public volatile boolean f7811c;

    public mh2(ScheduledExecutorService scheduledExecutorService) {
        this.f7809a = scheduledExecutorService;
    }

    @Override // p000.ad2
    /* JADX INFO: renamed from: a */
    public final ra0 mo148a(Runnable runnable, TimeUnit timeUnit) {
        ff0 ff0Var = ff0.f3909a;
        if (this.f7811c) {
            return ff0Var;
        }
        yc2 yc2Var = new yc2(runnable, this.f7810b);
        this.f7810b.m8040a(yc2Var);
        try {
            yc2Var.m8807a(this.f7809a.submit((Callable) yc2Var));
            return yc2Var;
        } catch (RejectedExecutionException e) {
            mo724c();
            AbstractC0694on.m6246n(e);
            return ff0Var;
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        if (this.f7811c) {
            return;
        }
        this.f7811c = true;
        this.f7810b.mo724c();
    }
}
