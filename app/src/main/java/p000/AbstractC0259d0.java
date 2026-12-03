package p000;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: d0 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0259d0 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m2142a(Unsafe unsafe, C0995wq c0995wq, long j, Object obj) {
        while (true) {
            Unsafe unsafe2 = unsafe;
            C0995wq c0995wq2 = c0995wq;
            long j2 = j;
            Object obj2 = obj;
            if (unsafe2.compareAndSwapObject(c0995wq2, j2, obj2, C0001a0.f1b)) {
                return true;
            }
            if (unsafe2.getObject(c0995wq2, j2) != obj2) {
                return false;
            }
            unsafe = unsafe2;
            c0995wq = c0995wq2;
            j = j2;
            obj = obj2;
        }
    }
}
