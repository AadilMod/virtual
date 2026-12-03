package p000;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class bo1 extends pg1 {
    @Override // p000.pg1
    /* JADX INFO: renamed from: c */
    public final void mo1120c(Object obj, Object obj2) {
        co1 co1Var = (co1) obj;
        co1Var.getClass();
        ArrayDeque arrayDeque = co1.f1778b;
        synchronized (arrayDeque) {
            arrayDeque.offer(co1Var);
        }
    }
}
