package p000;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: e0 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0295e0 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m2485a(Unsafe unsafe, AbstractFutureC0478j0 abstractFutureC0478j0, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractFutureC0478j0, j, obj, obj2)) {
            if (unsafe.getObject(abstractFutureC0478j0, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
