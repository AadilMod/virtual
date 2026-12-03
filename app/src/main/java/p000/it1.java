package p000;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class it1 extends AtomicInteger implements v22, Runnable {

    /* JADX INFO: renamed from: a */
    public final jt1 f5814a;

    /* JADX INFO: renamed from: b */
    public final Object f5815b;

    public it1(jt1 jt1Var, Object obj) {
        this.f5814a = jt1Var;
        this.f5815b = obj;
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        set(3);
    }

    @Override // p000.dh2
    public final void clear() {
        lazySet(3);
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return get() != 1;
    }

    @Override // p000.dh2
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p000.dh2
    public final Object poll() {
        if (get() != 1) {
            return null;
        }
        lazySet(3);
        return this.f5815b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            Object obj = this.f5815b;
            jt1 jt1Var = this.f5814a;
            jt1Var.mo725e(obj);
            if (get() == 2) {
                lazySet(3);
                jt1Var.mo722a();
            }
        }
    }
}
