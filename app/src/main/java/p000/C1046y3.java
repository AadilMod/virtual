package p000;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: renamed from: y3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1046y3 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public Object f14702a;

    /* JADX INFO: renamed from: b */
    public Activity f14703b;

    /* JADX INFO: renamed from: c */
    public final int f14704c;

    /* JADX INFO: renamed from: d */
    public boolean f14705d = false;

    /* JADX INFO: renamed from: e */
    public boolean f14706e = false;

    /* JADX INFO: renamed from: f */
    public boolean f14707f = false;

    public C1046y3(Activity activity) {
        this.f14703b = activity;
        this.f14704c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f14703b == activity) {
            this.f14703b = null;
            this.f14706e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f14706e || this.f14707f || this.f14705d) {
            return;
        }
        Object obj = this.f14702a;
        try {
            Object obj2 = AbstractC1083z3.f15227c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f14704c) {
                AbstractC1083z3.f15231g.postAtFrontOfQueue(new RunnableC0592m3(3, AbstractC1083z3.f15226b.get(activity), obj2, false));
                this.f14707f = true;
                this.f14702a = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f14703b == activity) {
            this.f14705d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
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
