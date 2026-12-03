package p000;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z72 implements ComponentCallbacks2, fc1 {

    /* JADX INFO: renamed from: q */
    public static final c82 f15286q;

    /* JADX INFO: renamed from: a */
    public final ComponentCallbacks2C0115a f15287a;

    /* JADX INFO: renamed from: b */
    public final Context f15288b;

    /* JADX INFO: renamed from: c */
    public final xb1 f15289c;

    /* JADX INFO: renamed from: d */
    public final ph2 f15290d;

    /* JADX INFO: renamed from: e */
    public final b82 f15291e;

    /* JADX INFO: renamed from: f */
    public final mp2 f15292f;

    /* JADX INFO: renamed from: m */
    public final RunnableC0479j1 f15293m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC0085bw f15294n;

    /* JADX INFO: renamed from: o */
    public final CopyOnWriteArrayList f15295o;

    /* JADX INFO: renamed from: p */
    public final c82 f15296p;

    static {
        c82 c82Var = (c82) new c82().m9166c(Bitmap.class);
        c82Var.f15480t = true;
        f15286q = c82Var;
        ((c82) new c82().m9166c(jx0.class)).f15480t = true;
    }

    public z72(ComponentCallbacks2C0115a componentCallbacks2C0115a, xb1 xb1Var, b82 b82Var, Context context) {
        c82 c82Var;
        ph2 ph2Var = new ph2(4);
        w11 w11Var = componentCallbacks2C0115a.f1837f;
        this.f15292f = new mp2();
        RunnableC0479j1 runnableC0479j1 = new RunnableC0479j1(this, 23);
        this.f15293m = runnableC0479j1;
        this.f15287a = componentCallbacks2C0115a;
        this.f15289c = xb1Var;
        this.f15291e = b82Var;
        this.f15290d = ph2Var;
        this.f15288b = context;
        Context applicationContext = context.getApplicationContext();
        y72 y72Var = new y72(this, ph2Var);
        w11Var.getClass();
        boolean z = by0.m1242g(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        Log.isLoggable("ConnectivityMonitor", 3);
        InterfaceC0085bw p40Var = z ? new p40(applicationContext, y72Var) : new os1();
        this.f15294n = p40Var;
        synchronized (componentCallbacks2C0115a.f1838m) {
            if (componentCallbacks2C0115a.f1838m.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            componentCallbacks2C0115a.f1838m.add(this);
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            xb1Var.mo2643p(this);
        } else {
            iw2.m4270u().post(runnableC0479j1);
        }
        xb1Var.mo2643p(p40Var);
        this.f15295o = new CopyOnWriteArrayList(componentCallbacks2C0115a.f1834c.f3708e);
        ey0 ey0Var = componentCallbacks2C0115a.f1834c;
        synchronized (ey0Var) {
            try {
                if (ey0Var.f3713j == null) {
                    ey0Var.f3707d.getClass();
                    c82 c82Var2 = new c82();
                    c82Var2.f15480t = true;
                    ey0Var.f3713j = c82Var2;
                }
                c82Var = ey0Var.f3713j;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this) {
            c82 c82Var3 = (c82) c82Var.clone();
            if (c82Var3.f15480t && !c82Var3.f15482v) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            c82Var3.f15482v = true;
            c82Var3.f15480t = true;
            this.f15296p = c82Var3;
        }
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: c */
    public final synchronized void mo3035c() {
        this.f15292f.mo3035c();
        m9082n();
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: j */
    public final synchronized void mo3036j() {
        m9083o();
        this.f15292f.mo3036j();
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: k */
    public final synchronized void mo3037k() {
        int i;
        this.f15292f.mo3037k();
        synchronized (this) {
            try {
                ArrayList arrayListM4269t = iw2.m4269t(this.f15292f.f7967a);
                int size = arrayListM4269t.size();
                i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayListM4269t.get(i2);
                    i2++;
                    m9081m((dp2) obj);
                }
                this.f15292f.f7967a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        ph2 ph2Var = this.f15290d;
        ArrayList arrayListM4269t2 = iw2.m4269t((Set) ph2Var.f10336c);
        int size2 = arrayListM4269t2.size();
        while (i < size2) {
            Object obj2 = arrayListM4269t2.get(i);
            i++;
            ph2Var.m6486e((r72) obj2);
        }
        ((HashSet) ph2Var.f10337d).clear();
        this.f15289c.mo2642e(this);
        this.f15289c.mo2642e(this.f15294n);
        iw2.m4270u().removeCallbacks(this.f15293m);
        ComponentCallbacks2C0115a componentCallbacks2C0115a = this.f15287a;
        synchronized (componentCallbacks2C0115a.f1838m) {
            if (!componentCallbacks2C0115a.f1838m.contains(this)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            componentCallbacks2C0115a.f1838m.remove(this);
        }
    }

    /* JADX INFO: renamed from: l */
    public final t72 m9080l(Class cls) {
        return new t72(this.f15287a, this, cls, this.f15288b);
    }

    /* JADX INFO: renamed from: m */
    public final void m9081m(dp2 dp2Var) {
        if (dp2Var == null) {
            return;
        }
        boolean zM9084p = m9084p(dp2Var);
        r72 r72VarMo2341a = dp2Var.mo2341a();
        if (zM9084p) {
            return;
        }
        ComponentCallbacks2C0115a componentCallbacks2C0115a = this.f15287a;
        synchronized (componentCallbacks2C0115a.f1838m) {
            try {
                ArrayList arrayList = componentCallbacks2C0115a.f1838m;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((z72) obj).m9084p(dp2Var)) {
                        return;
                    }
                }
                if (r72VarMo2341a != null) {
                    dp2Var.mo2344f(null);
                    r72VarMo2341a.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m9082n() {
        ph2 ph2Var = this.f15290d;
        ph2Var.f10335b = true;
        ArrayList arrayListM4269t = iw2.m4269t((Set) ph2Var.f10336c);
        int size = arrayListM4269t.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM4269t.get(i);
            i++;
            r72 r72Var = (r72) obj;
            if (r72Var.isRunning()) {
                r72Var.pause();
                ((HashSet) ph2Var.f10337d).add(r72Var);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final synchronized void m9083o() {
        ph2 ph2Var = this.f15290d;
        int i = 0;
        ph2Var.f10335b = false;
        ArrayList arrayListM4269t = iw2.m4269t((Set) ph2Var.f10336c);
        int size = arrayListM4269t.size();
        while (i < size) {
            Object obj = arrayListM4269t.get(i);
            i++;
            r72 r72Var = (r72) obj;
            if (!r72Var.mo5053j() && !r72Var.isRunning()) {
                r72Var.mo5052i();
            }
        }
        ((HashSet) ph2Var.f10337d).clear();
    }

    /* JADX INFO: renamed from: p */
    public final synchronized boolean m9084p(dp2 dp2Var) {
        r72 r72VarMo2341a = dp2Var.mo2341a();
        if (r72VarMo2341a == null) {
            return true;
        }
        if (!this.f15290d.m6486e(r72VarMo2341a)) {
            return false;
        }
        this.f15292f.f7967a.remove(dp2Var);
        dp2Var.mo2344f(null);
        return true;
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f15290d + ", treeNode=" + this.f15291e + "}";
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
    }
}
