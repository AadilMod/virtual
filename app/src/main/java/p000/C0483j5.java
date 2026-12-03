package p000;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: j5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0483j5 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicBoolean f6003a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0097c8 f6004b;

    public C0483j5(C0097c8 c0097c8, AtomicBoolean atomicBoolean) {
        this.f6004b = c0097c8;
        this.f6003a = atomicBoolean;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.f6003a.compareAndSet(true, false)) {
            this.f6004b.m1346x();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (this.f6003a.compareAndSet(true, false)) {
            this.f6004b.m1346x();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f6003a.compareAndSet(true, false)) {
            this.f6004b.m1346x();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
