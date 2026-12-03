package p000;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class sz1 extends cf0 {
    final /* synthetic */ tz1 this$0;

    /* JADX INFO: renamed from: sz1$a */
    public static final class C0856a extends cf0 {
        final /* synthetic */ tz1 this$0;

        public C0856a(tz1 tz1Var) {
            this.this$0 = tz1Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.m7611a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            tz1 tz1Var = this.this$0;
            int i = tz1Var.f12581a + 1;
            tz1Var.f12581a = i;
            if (i == 1 && tz1Var.f12584d) {
                tz1Var.f12586f.m4448d(vb1.ON_START);
                tz1Var.f12584d = false;
            }
        }
    }

    public sz1(tz1 tz1Var) {
        this.this$0 = tz1Var;
    }

    @Override // p000.cf0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = q72.f10794b;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            fragmentFindFragmentByTag.getClass();
            ((q72) fragmentFindFragmentByTag).f10795a = this.this$0.f12588n;
        }
    }

    @Override // p000.cf0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        tz1 tz1Var = this.this$0;
        int i = tz1Var.f12582b - 1;
        tz1Var.f12582b = i;
        if (i == 0) {
            Handler handler = tz1Var.f12585e;
            handler.getClass();
            handler.postDelayed(tz1Var.f12587m, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        AbstractC0978w9.m8202f(activity, new C0856a(this.this$0));
    }

    @Override // p000.cf0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        tz1 tz1Var = this.this$0;
        int i = tz1Var.f12581a - 1;
        tz1Var.f12581a = i;
        if (i == 0 && tz1Var.f12583c) {
            tz1Var.f12586f.m4448d(vb1.ON_STOP);
            tz1Var.f12584d = true;
        }
    }
}
