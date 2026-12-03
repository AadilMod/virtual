package p000;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class kp0 extends AtomicBoolean implements lm2 {

    /* JADX INFO: renamed from: a */
    public final xq0 f6888a;

    /* JADX INFO: renamed from: b */
    public final Object f6889b;

    public kp0(xq0 xq0Var, Object obj) {
        this.f6889b = obj;
        this.f6888a = xq0Var;
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (j <= 0 || !compareAndSet(false, true)) {
            return;
        }
        Object obj = this.f6889b;
        xq0 xq0Var = this.f6888a;
        xq0Var.mo603e(obj);
        xq0Var.mo1794a();
    }

    @Override // p000.lm2
    public final void cancel() {
    }
}
