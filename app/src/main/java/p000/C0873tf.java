package p000;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bumptech.glide.ComponentCallbacks2C0115a;

/* JADX INFO: renamed from: tf */
/* JADX INFO: loaded from: classes.dex */
public final class C0873tf implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12367a = 0;

    public /* synthetic */ C0873tf() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f12367a) {
            case 0:
                activity.getClass();
                AbstractC0910uf.f12764b.incrementAndGet();
                AbstractC0910uf.f12765c.incrementAndGet();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.f12367a) {
            case 0:
                activity.getClass();
                AbstractC0910uf.f12764b.decrementAndGet();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.f12367a) {
            case 0:
                activity.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.f12367a) {
            case 0:
                activity.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f12367a) {
            case 0:
                activity.getClass();
                bundle.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f12367a) {
            case 0:
                activity.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f12367a) {
            case 0:
                activity.getClass();
                break;
        }
    }

    public C0873tf(ComponentCallbacks2C0115a componentCallbacks2C0115a) {
    }

    /* JADX INFO: renamed from: b */
    private final void m7533b(Activity activity) {
    }

    /* JADX INFO: renamed from: c */
    private final void m7534c(Activity activity) {
    }

    /* JADX INFO: renamed from: d */
    private final void m7535d(Activity activity) {
    }

    /* JADX INFO: renamed from: f */
    private final void m7537f(Activity activity) {
    }

    /* JADX INFO: renamed from: g */
    private final void m7538g(Activity activity) {
    }

    /* JADX INFO: renamed from: a */
    private final void m7532a(Activity activity, Bundle bundle) {
    }

    /* JADX INFO: renamed from: e */
    private final void m7536e(Activity activity, Bundle bundle) {
    }
}
