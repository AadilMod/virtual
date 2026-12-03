package p000;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: sf */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C0835sf implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e */
    public static final ComponentCallbacks2C0835sf f11937e = new ComponentCallbacks2C0835sf();

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f11938a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f11939b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    public final ArrayList f11940c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public boolean f11941d = false;

    /* JADX INFO: renamed from: b */
    public static void m7269b(Application application) {
        ComponentCallbacks2C0835sf componentCallbacks2C0835sf = f11937e;
        synchronized (componentCallbacks2C0835sf) {
            try {
                if (!componentCallbacks2C0835sf.f11941d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C0835sf);
                    application.registerComponentCallbacks(componentCallbacks2C0835sf);
                    componentCallbacks2C0835sf.f11941d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7270a(InterfaceC0798rf interfaceC0798rf) {
        synchronized (f11937e) {
            this.f11940c.add(interfaceC0798rf);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7271c(boolean z) {
        synchronized (f11937e) {
            try {
                ArrayList arrayList = this.f11940c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((InterfaceC0798rf) obj).mo3095a(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean zCompareAndSet = this.f11938a.compareAndSet(true, false);
        this.f11939b.set(true);
        if (zCompareAndSet) {
            m7271c(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean zCompareAndSet = this.f11938a.compareAndSet(true, false);
        this.f11939b.set(true);
        if (zCompareAndSet) {
            m7271c(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.f11938a.compareAndSet(false, true)) {
            this.f11939b.set(true);
            m7271c(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
