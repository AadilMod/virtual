package p000;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class q72 extends Fragment {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f10794b = 0;

    /* JADX INFO: renamed from: a */
    public w73 f10795a;

    /* JADX INFO: renamed from: q72$a */
    public static final class C0753a implements Application.ActivityLifecycleCallbacks {
        public static final p72 Companion = new p72();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            activity.getClass();
            activity.registerActivityLifecycleCallbacks(new C0753a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            activity.getClass();
            int i = q72.f10794b;
            o72.m5815a(activity, vb1.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = q72.f10794b;
            o72.m5815a(activity, vb1.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = q72.f10794b;
            o72.m5815a(activity, vb1.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = q72.f10794b;
            o72.m5815a(activity, vb1.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = q72.f10794b;
            o72.m5815a(activity, vb1.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = q72.f10794b;
            o72.m5815a(activity, vb1.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            activity.getClass();
            bundle.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            activity.getClass();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6682a(vb1 vb1Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            o72.m5815a(activity, vb1Var);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m6682a(vb1.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        m6682a(vb1.ON_DESTROY);
        this.f10795a = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        m6682a(vb1.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        w73 w73Var = this.f10795a;
        if (w73Var != null) {
            ((tz1) w73Var.f13766a).m7611a();
        }
        m6682a(vb1.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        w73 w73Var = this.f10795a;
        if (w73Var != null) {
            tz1 tz1Var = (tz1) w73Var.f13766a;
            int i = tz1Var.f12581a + 1;
            tz1Var.f12581a = i;
            if (i == 1 && tz1Var.f12584d) {
                tz1Var.f12586f.m4448d(vb1.ON_START);
                tz1Var.f12584d = false;
            }
        }
        m6682a(vb1.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        m6682a(vb1.ON_STOP);
    }
}
