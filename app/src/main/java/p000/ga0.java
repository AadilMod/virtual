package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class ga0 extends td2 {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4412m = AtomicIntegerFieldUpdater.newUpdater(ga0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // p000.td2, p000.q91
    /* JADX INFO: renamed from: f */
    public final void mo3302f(Object obj) throws ea0 {
        mo739g(obj);
    }

    @Override // p000.td2, p000.q91
    /* JADX INFO: renamed from: g */
    public final void mo739g(Object obj) throws ea0 {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f4412m;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1) {
                    gf2.m3366x(xx0.m8681j(this.f12353f), do0.m2318z(obj));
                    return;
                } else {
                    C0933v1.m7860g("Already resumed");
                    return;
                }
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
