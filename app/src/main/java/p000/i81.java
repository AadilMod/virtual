package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class i81 extends g91 {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5419o = AtomicIntegerFieldUpdater.newUpdater(i81.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: n */
    public final vt0 f5420n;

    public i81(vt0 vt0Var) {
        this.f5420n = vt0Var;
    }

    @Override // p000.g91
    /* JADX INFO: renamed from: q */
    public final boolean mo2239q() {
        return true;
    }

    @Override // p000.g91
    /* JADX INFO: renamed from: r */
    public final void mo2240r(Throwable th) {
        if (f5419o.compareAndSet(this, 0, 1)) {
            this.f5420n.invoke(th);
        }
    }
}
