package p000;

/* JADX INFO: renamed from: c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0090c1 extends zx0 {
    @Override // p000.zx0
    /* JADX INFO: renamed from: b */
    public final boolean mo831b(AbstractFutureC0296e1 abstractFutureC0296e1, C0002a1 c0002a1) {
        C0002a1 c0002a2 = C0002a1.f7b;
        synchronized (abstractFutureC0296e1) {
            try {
                if (abstractFutureC0296e1.f3274b != c0002a1) {
                    return false;
                }
                abstractFutureC0296e1.f3274b = c0002a2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.zx0
    /* JADX INFO: renamed from: c */
    public final boolean mo832c(AbstractFutureC0296e1 abstractFutureC0296e1, Object obj, Object obj2) {
        synchronized (abstractFutureC0296e1) {
            try {
                if (abstractFutureC0296e1.f3273a != obj) {
                    return false;
                }
                abstractFutureC0296e1.f3273a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.zx0
    /* JADX INFO: renamed from: d */
    public final boolean mo833d(AbstractFutureC0296e1 abstractFutureC0296e1, C0260d1 c0260d1, C0260d1 c0260d2) {
        synchronized (abstractFutureC0296e1) {
            try {
                if (abstractFutureC0296e1.f3275c != c0260d1) {
                    return false;
                }
                abstractFutureC0296e1.f3275c = c0260d2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.zx0
    /* JADX INFO: renamed from: t */
    public final void mo834t(C0260d1 c0260d1, C0260d1 c0260d2) {
        c0260d1.f2806b = c0260d2;
    }

    @Override // p000.zx0
    /* JADX INFO: renamed from: u */
    public final void mo835u(C0260d1 c0260d1, Thread thread) {
        c0260d1.f2805a = thread;
    }
}
