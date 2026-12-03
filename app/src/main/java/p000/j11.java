package p000;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class j11 implements Runnable, ra0 {

    /* JADX INFO: renamed from: a */
    public final Handler f5932a;

    /* JADX INFO: renamed from: b */
    public final Runnable f5933b;

    public j11(Handler handler, Runnable runnable) {
        this.f5932a = handler;
        this.f5933b = runnable;
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        this.f5932a.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f5933b.run();
        } catch (Throwable th) {
            AbstractC0694on.m6246n(th);
        }
    }
}
