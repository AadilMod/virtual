package p000;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class vq0 extends fp0 {

    /* JADX INFO: renamed from: b */
    public final fp0 f13515b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference f13516c;

    /* JADX INFO: renamed from: d */
    public final int f13517d;

    /* JADX INFO: renamed from: e */
    public final sq0 f13518e;

    public vq0(sq0 sq0Var, fp0 fp0Var, AtomicReference atomicReference, int i) {
        this.f13518e = sq0Var;
        this.f13515b = fp0Var;
        this.f13516c = atomicReference;
        this.f13517d = i;
    }

    @Override // p000.fp0
    /* JADX INFO: renamed from: e */
    public final void mo1150e(xq0 xq0Var) {
        this.f13518e.mo3117a(xq0Var);
    }

    /* JADX INFO: renamed from: f */
    public final void m8029f() {
        uq0 uq0Var;
        loop0: while (true) {
            AtomicReference atomicReference = this.f13516c;
            uq0Var = (uq0) atomicReference.get();
            if (uq0Var != null && !uq0Var.m7788h()) {
                break;
            }
            uq0 uq0Var2 = new uq0(atomicReference, this.f13517d);
            do {
                if (atomicReference.compareAndSet(uq0Var, uq0Var2)) {
                    uq0Var = uq0Var2;
                    break loop0;
                }
            } while (atomicReference.get() == uq0Var);
        }
        AtomicBoolean atomicBoolean = uq0Var.f12929d;
        if (atomicBoolean.get() || !atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        this.f13515b.m3120d(uq0Var);
    }
}
