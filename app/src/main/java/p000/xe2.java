package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class xe2 extends by0 {

    /* JADX INFO: renamed from: i */
    public final AtomicIntegerFieldUpdater f14367i;

    public xe2(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f14367i = atomicIntegerFieldUpdater;
    }

    @Override // p000.by0
    /* JADX INFO: renamed from: v */
    public final boolean mo1260v(ze2 ze2Var) {
        return this.f14367i.compareAndSet(ze2Var, 0, -1);
    }

    @Override // p000.by0
    /* JADX INFO: renamed from: w */
    public final void mo1261w(ze2 ze2Var) {
        this.f14367i.set(ze2Var, 0);
    }
}
