package p000;

/* JADX INFO: loaded from: classes.dex */
public final class zc2 implements ra0, Runnable {

    /* JADX INFO: renamed from: a */
    public final Runnable f15386a;

    /* JADX INFO: renamed from: b */
    public final ad2 f15387b;

    /* JADX INFO: renamed from: c */
    public Thread f15388c;

    public zc2(Runnable runnable, ad2 ad2Var) {
        this.f15386a = runnable;
        this.f15387b = ad2Var;
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        if (this.f15388c == Thread.currentThread()) {
            ad2 ad2Var = this.f15387b;
            if (ad2Var instanceof kr1) {
                kr1 kr1Var = (kr1) ad2Var;
                if (kr1Var.f6914b) {
                    return;
                }
                kr1Var.f6914b = true;
                kr1Var.f6913a.shutdown();
                return;
            }
        }
        this.f15387b.mo724c();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15388c = Thread.currentThread();
        try {
            this.f15386a.run();
        } finally {
            mo724c();
            this.f15388c = null;
        }
    }
}
