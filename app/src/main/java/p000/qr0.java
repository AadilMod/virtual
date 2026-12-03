package p000;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class qr0 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: d */
    public RunnableC0590m1 f11111d;

    /* JADX INFO: renamed from: a */
    public final Handler f11108a = new Handler();

    /* JADX INFO: renamed from: b */
    public boolean f11109b = false;

    /* JADX INFO: renamed from: c */
    public boolean f11110c = true;

    /* JADX INFO: renamed from: e */
    public final C1060yh f11112e = new C1060yh();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f11110c = true;
        RunnableC0590m1 runnableC0590m1 = this.f11111d;
        Handler handler = this.f11108a;
        if (runnableC0590m1 != null) {
            handler.removeCallbacks(runnableC0590m1);
        }
        RunnableC0590m1 runnableC0590m2 = new RunnableC0590m1(this, 18);
        this.f11111d = runnableC0590m2;
        handler.postDelayed(runnableC0590m2, 1000L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f11110c = false;
        boolean z = this.f11109b;
        this.f11109b = true;
        RunnableC0590m1 runnableC0590m1 = this.f11111d;
        if (runnableC0590m1 != null) {
            this.f11108a.removeCallbacks(runnableC0590m1);
        }
        if (z) {
            return;
        }
        zx0.m9301r();
        this.f11112e.mo725e("ON_FOREGROUND");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
