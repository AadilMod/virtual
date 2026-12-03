package p000;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x60 implements b70 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14258a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ a70 f14259b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Runnable f14260c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f14261d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f14262e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TimeUnit f14263f;

    public /* synthetic */ x60(a70 a70Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, int i) {
        this.f14258a = i;
        this.f14259b = a70Var;
        this.f14260c = runnable;
        this.f14261d = j;
        this.f14262e = j2;
        this.f14263f = timeUnit;
    }

    @Override // p000.b70
    /* JADX INFO: renamed from: a */
    public final ScheduledFuture mo978a(w73 w73Var) {
        int i = this.f14258a;
        Runnable runnable = this.f14260c;
        a70 a70Var = this.f14259b;
        switch (i) {
            case 0:
                return a70Var.f91b.scheduleAtFixedRate(new y60(a70Var, runnable, w73Var, 0), this.f14261d, this.f14262e, this.f14263f);
            default:
                return a70Var.f91b.scheduleWithFixedDelay(new y60(a70Var, runnable, w73Var, 2), this.f14261d, this.f14262e, this.f14263f);
        }
    }
}
