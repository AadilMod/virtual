package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class tq0 extends AtomicLong implements lm2 {

    /* JADX INFO: renamed from: a */
    public final xq0 f12498a;

    /* JADX INFO: renamed from: b */
    public volatile uq0 f12499b;

    /* JADX INFO: renamed from: c */
    public long f12500c;

    public tq0(xq0 xq0Var) {
        this.f12498a = xq0Var;
    }

    @Override // p000.lm2
    public final void cancel() {
        uq0 uq0Var;
        if (get() == Long.MIN_VALUE || getAndSet(Long.MIN_VALUE) == Long.MIN_VALUE || (uq0Var = this.f12499b) == null) {
            return;
        }
        uq0Var.m7789i(this);
        uq0Var.m7787d();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        long j2;
        if (rm2.m7060q(j)) {
            do {
                j2 = get();
                if (j2 == Long.MIN_VALUE || j2 == Long.MAX_VALUE) {
                    break;
                }
            } while (!compareAndSet(j2, f40.m2923c(j2, j)));
            uq0 uq0Var = this.f12499b;
            if (uq0Var != null) {
                uq0Var.m7787d();
            }
        }
    }
}
