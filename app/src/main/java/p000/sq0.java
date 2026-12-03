package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class sq0 implements r12 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f12093a;

    /* JADX INFO: renamed from: b */
    public final int f12094b;

    public sq0(AtomicReference atomicReference, int i) {
        this.f12093a = atomicReference;
        this.f12094b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.r12
    /* JADX INFO: renamed from: a */
    public final void mo3117a(xq0 xq0Var) {
        uq0 uq0Var;
        tq0 tq0Var = new tq0(xq0Var);
        xq0Var.mo1796g(tq0Var);
        loop0: while (true) {
            uq0 uq0Var2 = (uq0) this.f12093a.get();
            if (uq0Var2 == null || uq0Var2.m7788h()) {
                uq0 uq0Var3 = new uq0(this.f12093a, this.f12094b);
                AtomicReference atomicReference = this.f12093a;
                while (true) {
                    if (atomicReference.compareAndSet(uq0Var2, uq0Var3)) {
                        uq0Var = uq0Var3;
                    } else if (atomicReference.get() != uq0Var2) {
                    }
                }
            } else {
                uq0Var = uq0Var2;
            }
            AtomicReference atomicReference2 = uq0Var.f12928c;
            while (true) {
                tq0[] tq0VarArr = (tq0[]) atomicReference2.get();
                if (tq0VarArr == uq0.f12925p) {
                    break;
                }
                int length = tq0VarArr.length;
                tq0[] tq0VarArr2 = new tq0[length + 1];
                System.arraycopy(tq0VarArr, 0, tq0VarArr2, 0, length);
                tq0VarArr2[length] = tq0Var;
                do {
                    if (atomicReference2.compareAndSet(tq0VarArr, tq0VarArr2)) {
                        break loop0;
                    }
                } while (atomicReference2.get() == tq0VarArr);
            }
        }
        if (tq0Var.get() == Long.MIN_VALUE) {
            uq0Var.m7789i(tq0Var);
        } else {
            tq0Var.f12499b = uq0Var;
        }
        uq0Var.m7787d();
    }
}
