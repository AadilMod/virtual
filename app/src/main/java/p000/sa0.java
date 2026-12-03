package p000;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public final class sa0 implements ta0 {

    /* JADX INFO: renamed from: a */
    public final ScheduledFuture f11882a;

    public sa0(ScheduledFuture scheduledFuture) {
        this.f11882a = scheduledFuture;
    }

    @Override // p000.ta0
    /* JADX INFO: renamed from: c */
    public final void mo1391c() {
        this.f11882a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f11882a + ']';
    }
}
