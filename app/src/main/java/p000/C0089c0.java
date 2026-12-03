package p000;

/* JADX INFO: renamed from: c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0089c0 extends wx0 {
    @Override // p000.wx0
    /* JADX INFO: renamed from: A */
    public final C0001a0 mo809A(C0995wq c0995wq) {
        C0001a0 c0001a0;
        C0001a0 c0001a1 = C0001a0.f1b;
        synchronized (c0995wq) {
            try {
                c0001a0 = c0995wq.f5910b;
                if (c0001a0 != c0001a1) {
                    c0995wq.f5910b = c0001a1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0001a0;
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: B */
    public final C0443i0 mo810B(C0995wq c0995wq) {
        C0443i0 c0443i0;
        C0443i0 c0443i1 = C0443i0.f5300c;
        synchronized (c0995wq) {
            try {
                c0443i0 = c0995wq.f5911c;
                if (c0443i0 != c0443i1) {
                    c0995wq.f5911c = c0443i1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0443i0;
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: I */
    public final void mo811I(C0443i0 c0443i0, C0443i0 c0443i1) {
        c0443i0.f5302b = c0443i1;
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: J */
    public final void mo812J(C0443i0 c0443i0, Thread thread) {
        c0443i0.f5301a = thread;
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: c */
    public final boolean mo813c(AbstractFutureC0478j0 abstractFutureC0478j0, Object obj, Object obj2) {
        synchronized (abstractFutureC0478j0) {
            try {
                if (abstractFutureC0478j0.f5909a != obj) {
                    return false;
                }
                abstractFutureC0478j0.f5909a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: d */
    public final boolean mo814d(AbstractFutureC0478j0 abstractFutureC0478j0, C0443i0 c0443i0, C0443i0 c0443i1) {
        synchronized (abstractFutureC0478j0) {
            try {
                if (abstractFutureC0478j0.f5911c != c0443i0) {
                    return false;
                }
                abstractFutureC0478j0.f5911c = c0443i1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
