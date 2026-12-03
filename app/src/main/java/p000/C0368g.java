package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.aadil.virtual.helper.AadilGuest;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: g */
/* JADX INFO: loaded from: classes.dex */
public final class C0368g implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4310a;

    /* JADX INFO: renamed from: b */
    public final Object f4311b;

    public C0368g() {
        this.f4310a = 1;
        this.f4311b = new ArrayDeque(10);
    }

    /* JADX INFO: renamed from: a */
    public void m3222a(Intent intent) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f4311b;
        Bundle bundle = null;
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                String string = extras.getString("google.message_id");
                if (string == null) {
                    string = extras.getString("message_id");
                }
                if (!TextUtils.isEmpty(string)) {
                    if (arrayDeque.contains(string)) {
                        return;
                    } else {
                        arrayDeque.add(string);
                    }
                }
                bundle = extras.getBundle("gcm.n.analytics_data");
            }
        } catch (RuntimeException e) {
            Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e);
        }
        if (bundle == null ? false : "1".equals(bundle.getString("google.c.a.e"))) {
            if (bundle != null) {
                if ("1".equals(bundle.getString("google.c.a.tc"))) {
                    j12 j12Var = (j12) hm0.m3758e().m3764c(j12.class);
                    Log.isLoggable("FirebaseMessaging", 3);
                    if (j12Var != null) {
                        String string2 = bundle.getString("google.c.a.c_id");
                        j12Var.m4332c();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("source", "Firebase");
                        bundle2.putString("medium", "notification");
                        bundle2.putString("campaign", string2);
                        j12Var.m4330a();
                    } else {
                        Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
                    }
                } else {
                    Log.isLoggable("FirebaseMessaging", 3);
                }
            }
            wx0.m8371G("_no", bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f4310a) {
            case 0:
                activity.getClass();
                Set set = AadilGuest.f1805a;
                AadilGuest.m1462a((Application) this.f4311b, activity);
                break;
            case 1:
                Intent intent = activity.getIntent();
                if (intent != null) {
                    if (Build.VERSION.SDK_INT > 25) {
                        m3222a(intent);
                    } else {
                        new Handler(Looper.getMainLooper()).post(new RunnableC0553l1(29, this, intent));
                    }
                    break;
                }
                break;
            default:
                activity.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.f4310a) {
            case 0:
                activity.getClass();
                WeakHashMap weakHashMap = ro0.f11617a;
                ro0.m7071b(activity);
                break;
            case 1:
                break;
            default:
                activity.getClass();
                WeakHashMap weakHashMap2 = ro0.f11617a;
                ro0.m7071b(activity);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.f4310a) {
            case 0:
                activity.getClass();
                WeakHashMap weakHashMap = ro0.f11617a;
                ro0.m7071b(activity);
                break;
            case 1:
                break;
            default:
                activity.getClass();
                WeakHashMap weakHashMap2 = ro0.f11617a;
                ro0.m7071b(activity);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.f4310a) {
            case 0:
                activity.getClass();
                Set set = AadilGuest.f1805a;
                AadilGuest.m1462a((Application) this.f4311b, activity);
                File file = AadilGuest.f1808d;
                if (file != null) {
                    WeakHashMap weakHashMap = ro0.f11617a;
                    ro0.m7070a(activity, file);
                }
                break;
            case 1:
                break;
            default:
                activity.getClass();
                WeakHashMap weakHashMap2 = ro0.f11617a;
                File file2 = (File) this.f4311b;
                file2.getClass();
                ro0.m7070a(activity, file2);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f4310a) {
            case 0:
            default:
                activity.getClass();
                bundle.getClass();
                break;
            case 1:
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f4310a) {
            case 0:
                activity.getClass();
                Set set = AadilGuest.f1805a;
                AadilGuest.m1462a((Application) this.f4311b, activity);
                break;
            case 1:
                break;
            default:
                activity.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f4310a) {
            case 0:
                activity.getClass();
                break;
            case 1:
                break;
            default:
                activity.getClass();
                break;
        }
    }

    public /* synthetic */ C0368g(Object obj, int i) {
        this.f4310a = i;
        this.f4311b = obj;
    }

    /* JADX INFO: renamed from: b */
    private final void m3216b(Activity activity) {
    }

    /* JADX INFO: renamed from: c */
    private final void m3217c(Activity activity) {
    }

    /* JADX INFO: renamed from: d */
    private final void m3218d(Activity activity) {
    }

    /* JADX INFO: renamed from: f */
    private final void m3220f(Activity activity) {
    }

    /* JADX INFO: renamed from: g */
    private final void m3221g(Activity activity) {
    }

    /* JADX INFO: renamed from: e */
    private final void m3219e(Activity activity, Bundle bundle) {
    }
}
