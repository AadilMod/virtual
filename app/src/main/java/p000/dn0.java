package p000;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.WindowManager;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplay;
import com.google.firebase.inappmessaging.model.MessageType;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class dn0 implements FirebaseInAppMessagingDisplay, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final xm0 f3050a;

    /* JADX INFO: renamed from: b */
    public final Map f3051b;

    /* JADX INFO: renamed from: c */
    public final dk0 f3052c;

    /* JADX INFO: renamed from: d */
    public final wz1 f3053d;

    /* JADX INFO: renamed from: e */
    public final wz1 f3054e;

    /* JADX INFO: renamed from: f */
    public final fk0 f3055f;

    /* JADX INFO: renamed from: m */
    public final C0107ci f3056m;

    /* JADX INFO: renamed from: n */
    public final Application f3057n;

    /* JADX INFO: renamed from: o */
    public final bk0 f3058o;

    /* JADX INFO: renamed from: p */
    public l41 f3059p;

    /* JADX INFO: renamed from: q */
    public gn0 f3060q;

    /* JADX INFO: renamed from: r */
    public String f3061r;

    public dn0(xm0 xm0Var, Map map, dk0 dk0Var, wz1 wz1Var, wz1 wz1Var2, fk0 fk0Var, Application application, C0107ci c0107ci, bk0 bk0Var) {
        this.f3050a = xm0Var;
        this.f3051b = map;
        this.f3052c = dk0Var;
        this.f3053d = wz1Var;
        this.f3054e = wz1Var2;
        this.f3055f = fk0Var;
        this.f3057n = application;
        this.f3056m = c0107ci;
        this.f3058o = bk0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m2284a(Activity activity) {
        "Pausing activity: ".concat(activity.getClass().getName());
        yx0.m8972m();
    }

    /* JADX INFO: renamed from: b */
    public final void m2285b(Activity activity) {
        "Resumed activity: ".concat(activity.getClass().getName());
        yx0.m8972m();
    }

    /* JADX INFO: renamed from: c */
    public final void m2286c(Activity activity) {
        AbstractC0071bi abstractC0071bi = this.f3055f.f4013a;
        if (abstractC0071bi == null ? false : abstractC0071bi.mo1052d().isShown()) {
            dk0 dk0Var = this.f3052c;
            Class<?> cls = activity.getClass();
            dk0Var.getClass();
            String simpleName = cls.getSimpleName();
            synchronized (simpleName) {
                try {
                    if (dk0Var.f3025b.containsKey(simpleName)) {
                        for (m10 m10Var : (Set) dk0Var.f3025b.get(simpleName)) {
                            if (m10Var != null) {
                                dk0Var.f3024a.m9081m(m10Var);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            fk0 fk0Var = this.f3055f;
            AbstractC0071bi abstractC0071bi2 = fk0Var.f4013a;
            if (abstractC0071bi2 != null ? abstractC0071bi2.mo1052d().isShown() : false) {
                ((WindowManager) activity.getSystemService("window")).removeViewImmediate(fk0Var.f4013a.mo1052d());
                fk0Var.f4013a = null;
            }
            wz1 wz1Var = this.f3053d;
            CountDownTimer countDownTimer = (CountDownTimer) wz1Var.f14159b;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                wz1Var.f14159b = null;
            }
            wz1 wz1Var2 = this.f3054e;
            CountDownTimer countDownTimer2 = (CountDownTimer) wz1Var2.f14159b;
            if (countDownTimer2 != null) {
                countDownTimer2.cancel();
                wz1Var2.f14159b = null;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2287d(Activity activity) {
        Object obj;
        l41 l41Var = this.f3059p;
        if (l41Var == null) {
            yx0.m8973n("No active message found to render");
            return;
        }
        this.f3050a.getClass();
        if (l41Var.f7059a.equals(MessageType.UNSUPPORTED)) {
            yx0.m8973n("The message being triggered is not supported by this version of the sdk.");
            return;
        }
        MessageType messageType = this.f3059p.f7059a;
        String str = null;
        if (this.f3057n.getResources().getConfiguration().orientation == 1) {
            int i = m51.f7636a[messageType.ordinal()];
            if (i == 1) {
                str = "MODAL_PORTRAIT";
            } else if (i == 2) {
                str = "CARD_PORTRAIT";
            } else if (i == 3) {
                str = "IMAGE_ONLY_PORTRAIT";
            } else if (i == 4) {
                str = "BANNER_PORTRAIT";
            }
        } else {
            int i2 = m51.f7636a[messageType.ordinal()];
            if (i2 == 1) {
                str = "MODAL_LANDSCAPE";
            } else if (i2 == 2) {
                str = "CARD_LANDSCAPE";
            } else if (i2 == 3) {
                str = "IMAGE_ONLY_LANDSCAPE";
            } else if (i2 == 4) {
                str = "BANNER_LANDSCAPE";
            }
        }
        m41 m41Var = (m41) ((e12) this.f3051b.get(str)).get();
        int i3 = cn0.f1765a[this.f3059p.f7059a.ordinal()];
        int i4 = 0;
        C0107ci c0107ci = this.f3056m;
        if (i3 == 1) {
            l41 l41Var2 = this.f3059p;
            w73 w73Var = new w73();
            w73Var.f13766a = new o51(l41Var2, m41Var, c0107ci.f1706a, i4);
            obj = (C0105cg) ((c12) w73Var.m8162q().f12999f).get();
        } else if (i3 == 2) {
            l41 l41Var3 = this.f3059p;
            w73 w73Var2 = new w73();
            w73Var2.f13766a = new o51(l41Var3, m41Var, c0107ci.f1706a, i4);
            obj = (zn1) ((c12) w73Var2.m8162q().f12998e).get();
        } else if (i3 == 3) {
            l41 l41Var4 = this.f3059p;
            w73 w73Var3 = new w73();
            w73Var3.f13766a = new o51(l41Var4, m41Var, c0107ci.f1706a, i4);
            obj = (m31) ((c12) w73Var3.m8162q().f12997d).get();
        } else {
            if (i3 != 4) {
                yx0.m8973n("No bindings found for this message type");
                return;
            }
            l41 l41Var5 = this.f3059p;
            w73 w73Var4 = new w73();
            w73Var4.f13766a = new o51(l41Var5, m41Var, c0107ci.f1706a, i4);
            obj = (C0611mm) ((c12) w73Var4.m8162q().f13000m).get();
        }
        activity.findViewById(R.id.content).post(new RunnableC0624mz(this, activity, obj, 3, false));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        "Created activity: ".concat(activity.getClass().getName());
        yx0.m8972m();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        "Destroyed activity: ".concat(activity.getClass().getName());
        yx0.m8972m();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        String str = this.f3061r;
        xm0 xm0Var = this.f3050a;
        if (str != null && str.equals(activity.getLocalClassName())) {
            activity.getLocalClassName();
            Log.isLoggable("FIAM.Display", 4);
            xm0Var.getClass();
            zx0.m9301r();
            xm0Var.f14505c = null;
            m2286c(activity);
            this.f3061r = null;
        }
        t80 t80Var = xm0Var.f14504b;
        t80Var.f12298b.clear();
        t80Var.f12301e.clear();
        t80Var.f12300d.clear();
        t80Var.f12299c.clear();
        m2284a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m2285b(activity);
        String str = this.f3061r;
        if (str == null || !str.equals(activity.getLocalClassName())) {
            activity.getLocalClassName();
            Log.isLoggable("FIAM.Display", 4);
            C0058b5 c0058b5 = new C0058b5(11, this, activity);
            xm0 xm0Var = this.f3050a;
            xm0Var.getClass();
            zx0.m9301r();
            xm0Var.f14505c = c0058b5;
            this.f3061r = activity.getLocalClassName();
        }
        if (this.f3059p != null) {
            m2287d(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        "SavedInstance activity: ".concat(activity.getClass().getName());
        yx0.m8972m();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        "Started activity: ".concat(activity.getClass().getName());
        yx0.m8972m();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        "Stopped activity: ".concat(activity.getClass().getName());
        yx0.m8972m();
    }

    @Override // com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplay
    public final void displayMessage(l41 l41Var, gn0 gn0Var) {
    }
}
