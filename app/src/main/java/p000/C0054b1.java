package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0054b1 extends zx0 {

    /* JADX INFO: renamed from: j */
    public final AtomicReferenceFieldUpdater f1082j;

    /* JADX INFO: renamed from: k */
    public final AtomicReferenceFieldUpdater f1083k;

    /* JADX INFO: renamed from: l */
    public final AtomicReferenceFieldUpdater f1084l;

    /* JADX INFO: renamed from: m */
    public final AtomicReferenceFieldUpdater f1085m;

    /* JADX INFO: renamed from: n */
    public final AtomicReferenceFieldUpdater f1086n;

    public C0054b1(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f1082j = atomicReferenceFieldUpdater;
        this.f1083k = atomicReferenceFieldUpdater2;
        this.f1084l = atomicReferenceFieldUpdater3;
        this.f1085m = atomicReferenceFieldUpdater4;
        this.f1086n = atomicReferenceFieldUpdater5;
    }

    @Override // p000.zx0
    /* JADX INFO: renamed from: b */
    public final boolean mo831b(AbstractFutureC0296e1 abstractFutureC0296e1, C0002a1 c0002a1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f1085m;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC0296e1, c0002a1, C0002a1.f7b)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC0296e1) == c0002a1);
        return false;
    }

    @Override // p000.zx0
    /* JADX INFO: renamed from: c */
    public final boolean mo832c(AbstractFutureC0296e1 abstractFutureC0296e1, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f1086n;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC0296e1, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC0296e1) == obj);
        return false;
    }

    @Override // p000.zx0
    /* JADX INFO: renamed from: d */
    public final boolean mo833d(AbstractFutureC0296e1 abstractFutureC0296e1, C0260d1 c0260d1, C0260d1 c0260d2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f1084l;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC0296e1, c0260d1, c0260d2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC0296e1) == c0260d1);
        return false;
    }

    @Override // p000.zx0
    /* JADX INFO: renamed from: t */
    public final void mo834t(C0260d1 c0260d1, C0260d1 c0260d2) {
        this.f1083k.lazySet(c0260d1, c0260d2);
    }

    @Override // p000.zx0
    /* JADX INFO: renamed from: u */
    public final void mo835u(C0260d1 c0260d1, Thread thread) {
        this.f1082j.lazySet(c0260d1, thread);
    }
}
