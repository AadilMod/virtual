package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0053b0 extends wx0 {

    /* JADX INFO: renamed from: g */
    public static final AtomicReferenceFieldUpdater f1067g = AtomicReferenceFieldUpdater.newUpdater(C0443i0.class, Thread.class, "a");

    /* JADX INFO: renamed from: h */
    public static final AtomicReferenceFieldUpdater f1068h = AtomicReferenceFieldUpdater.newUpdater(C0443i0.class, C0443i0.class, "b");

    /* JADX INFO: renamed from: i */
    public static final AtomicReferenceFieldUpdater f1069i = AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0478j0.class, C0443i0.class, "c");

    /* JADX INFO: renamed from: j */
    public static final AtomicReferenceFieldUpdater f1070j = AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0478j0.class, C0001a0.class, "b");

    /* JADX INFO: renamed from: k */
    public static final AtomicReferenceFieldUpdater f1071k = AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0478j0.class, Object.class, "a");

    @Override // p000.wx0
    /* JADX INFO: renamed from: A */
    public final C0001a0 mo809A(C0995wq c0995wq) {
        return (C0001a0) f1070j.getAndSet(c0995wq, C0001a0.f1b);
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: B */
    public final C0443i0 mo810B(C0995wq c0995wq) {
        return (C0443i0) f1069i.getAndSet(c0995wq, C0443i0.f5300c);
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: I */
    public final void mo811I(C0443i0 c0443i0, C0443i0 c0443i1) {
        f1068h.lazySet(c0443i0, c0443i1);
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: J */
    public final void mo812J(C0443i0 c0443i0, Thread thread) {
        f1067g.lazySet(c0443i0, thread);
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: c */
    public final boolean mo813c(AbstractFutureC0478j0 abstractFutureC0478j0, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f1071k;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC0478j0, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC0478j0) == obj);
        return false;
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: d */
    public final boolean mo814d(AbstractFutureC0478j0 abstractFutureC0478j0, C0443i0 c0443i0, C0443i0 c0443i1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f1069i;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC0478j0, c0443i0, c0443i1)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC0478j0) == c0443i0);
        return false;
    }
}
