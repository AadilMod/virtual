package p000;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: loaded from: classes.dex */
public final class fj1 implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ dj1 f4005a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gj1 f4006b;

    public fj1(gj1 gj1Var, dj1 dj1Var) {
        this.f4006b = gj1Var;
        this.f4005a = dj1Var;
    }

    public final void onBackCancelled() {
        if (this.f4006b.f3525a != null) {
            this.f4005a.mo1562d();
        }
    }

    public final void onBackInvoked() {
        this.f4005a.mo1559a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.f4006b.f3525a != null) {
            this.f4005a.mo1560b(new C0604mf(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.f4006b.f3525a != null) {
            this.f4005a.mo1561c(new C0604mf(backEvent));
        }
    }
}
