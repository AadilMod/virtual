package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class ee2 extends AbstractC0702ov implements zr1 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3472f = AtomicIntegerFieldUpdater.newUpdater(ee2.class, "cleanedAndPointers$volatile");
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    /* JADX INFO: renamed from: e */
    public final long f3473e;

    public ee2(long j, ee2 ee2Var, int i) {
        super(ee2Var);
        this.f3473e = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // p000.AbstractC0702ov
    /* JADX INFO: renamed from: g */
    public final boolean mo2688g() {
        return f3472f.get(this) == mo2690l() && m6345d() != null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2689k() {
        return f3472f.addAndGet(this, -65536) == mo2690l() && m6345d() != null;
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo2690l();

    /* JADX INFO: renamed from: m */
    public abstract void mo2691m(int i, InterfaceC1113zx interfaceC1113zx);

    /* JADX INFO: renamed from: n */
    public final void m2692n() {
        if (f3472f.incrementAndGet(this) == mo2690l()) {
            m6349i();
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m2693o() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = f3472f;
            i = atomicIntegerFieldUpdater.get(this);
            if (i == mo2690l() && m6345d() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }
}
