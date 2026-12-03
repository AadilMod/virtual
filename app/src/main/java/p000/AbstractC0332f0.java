package p000;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: f0 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0332f0 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m2873a(Unsafe unsafe, AbstractFutureC0478j0 abstractFutureC0478j0, long j, C0443i0 c0443i0, C0443i0 c0443i1) {
        while (!unsafe.compareAndSwapObject(abstractFutureC0478j0, j, c0443i0, c0443i1)) {
            if (unsafe.getObject(abstractFutureC0478j0, j) != c0443i0) {
                return false;
            }
        }
        return true;
    }
}
