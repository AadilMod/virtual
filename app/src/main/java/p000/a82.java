package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a82 implements Handler.Callback {

    /* JADX INFO: renamed from: e */
    public static final vh1 f105e = new vh1(7);

    /* JADX INFO: renamed from: a */
    public volatile z72 f106a;

    /* JADX INFO: renamed from: c */
    public final nt0 f108c;

    /* JADX INFO: renamed from: b */
    public final C0942va f107b = new C0942va(0);

    /* JADX INFO: renamed from: d */
    public final te0 f109d = new te0(f105e);

    public a82() {
        this.f108c = (l11.f7016f && l11.f7015e) ? new go0() : new ae0(17);
    }

    /* JADX INFO: renamed from: a */
    public static Activity m106a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m106a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m107b(List list, C0942va c0942va) {
        Object obj;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hs0 hs0Var = (hs0) it.next();
            if (hs0Var != null && (obj = hs0Var.f5168N) != null) {
                c0942va.put(obj, hs0Var);
                m107b(hs0Var.m3853n().f981c.m4039L(), c0942va);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final z72 m108c(hs0 hs0Var) {
        f40.m2929f(hs0Var.m3854o(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return m110e(hs0Var.m3854o().getApplicationContext());
        }
        if (hs0Var.m3852m() != null) {
            this.f108c.mo162a(hs0Var.m3852m());
        }
        at0 at0VarM3853n = hs0Var.m3853n();
        Context contextM3854o = hs0Var.m3854o();
        return this.f109d.m7504D(contextM3854o, ComponentCallbacks2C0115a.m1489a(contextM3854o.getApplicationContext()), hs0Var.f5177W, at0VarM3853n, hs0Var.m3864y());
    }

    /* JADX INFO: renamed from: d */
    public final z72 m109d(ks0 ks0Var) {
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return m110e(ks0Var.getApplicationContext());
        }
        if (ks0Var.isDestroyed()) {
            pt1.m6581o("You cannot start a load for a destroyed activity");
            return null;
        }
        this.f108c.mo162a(ks0Var);
        Activity activityM106a = m106a(ks0Var);
        return this.f109d.m7504D(ks0Var, ComponentCallbacks2C0115a.m1489a(ks0Var.getApplicationContext()), ks0Var.f7459a, ks0Var.m4864n(), activityM106a == null || !activityM106a.isFinishing());
    }

    /* JADX INFO: renamed from: e */
    public final z72 m110e(Context context) {
        if (context == null) {
            pt1.m6581o("You cannot start a load on a null Context");
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof ks0) {
                return m109d((ks0) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m110e(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f106a == null) {
            synchronized (this) {
                try {
                    if (this.f106a == null) {
                        this.f106a = new z72(ComponentCallbacks2C0115a.m1489a(context.getApplicationContext()), new w11(9), new po2(18), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f106a;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return false;
    }
}
