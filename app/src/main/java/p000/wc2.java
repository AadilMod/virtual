package p000;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class wc2 extends AtomicInteger implements x22 {

    /* JADX INFO: renamed from: a */
    public final Object f13820a;

    /* JADX INFO: renamed from: b */
    public final xq0 f13821b;

    public wc2(xq0 xq0Var, Object obj) {
        this.f13821b = xq0Var;
        this.f13820a = obj;
    }

    @Override // p000.lm2
    public final void cancel() {
        lazySet(2);
    }

    @Override // p000.dh2
    public final void clear() {
        lazySet(1);
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (rm2.m7060q(j) && compareAndSet(0, 1)) {
            Object obj = this.f13820a;
            xq0 xq0Var = this.f13821b;
            xq0Var.mo603e(obj);
            if (get() != 2) {
                xq0Var.mo1794a();
            }
        }
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return get() != 0;
    }

    @Override // p000.dh2
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p000.dh2
    public final Object poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.f13820a;
    }

    @Override // p000.w22
    /* JADX INFO: renamed from: q */
    public final int mo2989q(int i) {
        return 1;
    }
}
