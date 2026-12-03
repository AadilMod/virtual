package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class nm3 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final HashMap f8537a = new HashMap();

    /* JADX INFO: renamed from: b */
    public int f8538b = 2;

    /* JADX INFO: renamed from: c */
    public boolean f8539c;

    /* JADX INFO: renamed from: d */
    public IBinder f8540d;

    /* JADX INFO: renamed from: e */
    public final gm3 f8541e;

    /* JADX INFO: renamed from: f */
    public ComponentName f8542f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ jn3 f8543g;

    public nm3(jn3 jn3Var, gm3 gm3Var) {
        this.f8543g = jn3Var;
        this.f8541e = gm3Var;
    }

    /* JADX INFO: renamed from: a */
    public final C0926uv m5649a(String str, Executor executor) {
        try {
            Intent intentM6723a = qb3.m6723a(this.f8543g.f6286b, this.f8541e);
            this.f8538b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(dg3.m2244a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                jn3 jn3Var = this.f8543g;
                C0777qv c0777qv = jn3Var.f6288d;
                Context context = jn3Var.f6286b;
                gm3 gm3Var = this.f8541e;
                boolean zM6867K = c0777qv.m6867K(context, str, intentM6723a, this, 4225, executor);
                this.f8539c = zM6867K;
                if (zM6867K) {
                    jn3Var.f6287c.sendMessageDelayed(jn3Var.f6287c.obtainMessage(1, gm3Var), jn3Var.f6290f);
                    return C0926uv.f13006f;
                }
                this.f8538b = 2;
                try {
                    jn3Var.f6288d.m6864G(jn3Var.f6286b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new C0926uv(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (ab3 e) {
            return e.f159a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        jn3 jn3Var = this.f8543g;
        synchronized (jn3Var.f6285a) {
            try {
                jn3Var.f6287c.removeMessages(1, this.f8541e);
                this.f8540d = iBinder;
                this.f8542f = componentName;
                Iterator it = this.f8537a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f8538b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        jn3 jn3Var = this.f8543g;
        synchronized (jn3Var.f6285a) {
            try {
                jn3Var.f6287c.removeMessages(1, this.f8541e);
                this.f8540d = null;
                this.f8542f = componentName;
                Iterator it = this.f8537a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f8538b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
