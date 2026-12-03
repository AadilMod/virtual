package p000;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.internal.ServiceConnectionC0133d;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class jn3 {

    /* JADX INFO: renamed from: g */
    public static final Object f6282g = new Object();

    /* JADX INFO: renamed from: h */
    public static jn3 f6283h;

    /* JADX INFO: renamed from: i */
    public static HandlerThread f6284i;

    /* JADX INFO: renamed from: a */
    public final HashMap f6285a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Context f6286b;

    /* JADX INFO: renamed from: c */
    public volatile a73 f6287c;

    /* JADX INFO: renamed from: d */
    public final C0777qv f6288d;

    /* JADX INFO: renamed from: e */
    public final long f6289e;

    /* JADX INFO: renamed from: f */
    public final long f6290f;

    public jn3(Context context, Looper looper) {
        ox0 ox0Var = new ox0(this, 3);
        this.f6286b = context.getApplicationContext();
        a73 a73Var = new a73(looper, ox0Var);
        Looper.getMainLooper();
        this.f6287c = a73Var;
        this.f6288d = C0777qv.m6859F();
        this.f6289e = 5000L;
        this.f6290f = 300000L;
    }

    /* JADX INFO: renamed from: a */
    public final C0926uv m4552a(gm3 gm3Var, ServiceConnectionC0133d serviceConnectionC0133d, String str) {
        C0926uv c0926uvM5649a;
        HashMap map = this.f6285a;
        synchronized (map) {
            try {
                nm3 nm3Var = (nm3) map.get(gm3Var);
                if (nm3Var == null) {
                    nm3Var = new nm3(this, gm3Var);
                    nm3Var.f8537a.put(serviceConnectionC0133d, serviceConnectionC0133d);
                    c0926uvM5649a = nm3Var.m5649a(str, null);
                    map.put(gm3Var, nm3Var);
                } else {
                    this.f6287c.removeMessages(0, gm3Var);
                    if (nm3Var.f8537a.containsKey(serviceConnectionC0133d)) {
                        String string = gm3Var.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    nm3Var.f8537a.put(serviceConnectionC0133d, serviceConnectionC0133d);
                    int i = nm3Var.f8538b;
                    if (i == 1) {
                        serviceConnectionC0133d.onServiceConnected(nm3Var.f8542f, nm3Var.f8540d);
                    } else if (i == 2) {
                        c0926uvM5649a = nm3Var.m5649a(str, null);
                    }
                    c0926uvM5649a = null;
                }
                if (nm3Var.f8539c) {
                    return C0926uv.f13006f;
                }
                if (c0926uvM5649a == null) {
                    c0926uvM5649a = new C0926uv(-1, null, null);
                }
                return c0926uvM5649a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4553b(String str, ServiceConnection serviceConnection, boolean z) {
        gm3 gm3Var = new gm3(str, z);
        do0.m2307j(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f6285a;
        synchronized (map) {
            try {
                nm3 nm3Var = (nm3) map.get(gm3Var);
                if (nm3Var == null) {
                    String string = gm3Var.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!nm3Var.f8537a.containsKey(serviceConnection)) {
                    String string2 = gm3Var.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                nm3Var.f8537a.remove(serviceConnection);
                if (nm3Var.f8537a.isEmpty()) {
                    this.f6287c.sendMessageDelayed(this.f6287c.obtainMessage(0, gm3Var), this.f6289e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
