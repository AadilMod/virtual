package p000;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c70 extends AbstractFutureC0296e1 implements ScheduledFuture {

    /* JADX INFO: renamed from: n */
    public final ScheduledFuture f1586n;

    public c70(b70 b70Var) {
        this.f1586n = b70Var.mo978a(new w73(this));
    }

    @Override // p000.AbstractFutureC0296e1
    /* JADX INFO: renamed from: c */
    public final void mo1315c() {
        ScheduledFuture scheduledFuture = this.f1586n;
        Object obj = this.f3273a;
        scheduledFuture.cancel((obj instanceof C1006x0) && ((C1006x0) obj).f14167a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f1586n.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f1586n.getDelay(timeUnit);
    }
}
