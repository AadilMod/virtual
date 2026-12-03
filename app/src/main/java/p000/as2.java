package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class as2 implements Runnable {

    /* JADX INFO: renamed from: f */
    public static final Object f958f = new Object();

    /* JADX INFO: renamed from: m */
    public static Boolean f959m;

    /* JADX INFO: renamed from: n */
    public static Boolean f960n;

    /* JADX INFO: renamed from: a */
    public final Context f961a;

    /* JADX INFO: renamed from: b */
    public final C0291dx f962b;

    /* JADX INFO: renamed from: c */
    public final PowerManager.WakeLock f963c;

    /* JADX INFO: renamed from: d */
    public final yr2 f964d;

    /* JADX INFO: renamed from: e */
    public final long f965e;

    public as2(yr2 yr2Var, Context context, C0291dx c0291dx, long j) {
        this.f964d = yr2Var;
        this.f961a = context;
        this.f965e = j;
        this.f962b = c0291dx;
        this.f963c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m655a(Context context) {
        boolean zBooleanValue;
        synchronized (f958f) {
            try {
                Boolean bool = f960n;
                if (bool == null && bool == null) {
                    zBooleanValue = context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0;
                    if (!zBooleanValue) {
                        Log.isLoggable("FirebaseMessaging", 3);
                    }
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                f960n = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m656b(Context context) {
        boolean zBooleanValue;
        synchronized (f958f) {
            try {
                Boolean bool = f959m;
                if (bool == null && bool == null) {
                    zBooleanValue = context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0;
                    if (!zBooleanValue) {
                        Log.isLoggable("FirebaseMessaging", 3);
                    }
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                f959m = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m657c() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f961a.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    public final void run() {
        yr2 yr2Var = this.f964d;
        Context context = this.f961a;
        boolean zM656b = m656b(context);
        PowerManager.WakeLock wakeLock = this.f963c;
        if (zM656b) {
            wakeLock.acquire(180000L);
        }
        try {
            try {
                try {
                    yr2Var.m8932d(true);
                    if (!this.f962b.m2414h()) {
                        yr2Var.m8932d(false);
                        if (!m656b(context)) {
                            return;
                        }
                    } else {
                        if (!m655a(context) || m657c()) {
                            if (yr2Var.m8934f()) {
                                yr2Var.m8932d(false);
                            } else {
                                yr2Var.m8935g(this.f965e);
                            }
                            if (m656b(context)) {
                                wakeLock.release();
                                return;
                            }
                            return;
                        }
                        zr2 zr2Var = new zr2();
                        zr2Var.f15716a = this;
                        Log.isLoggable("FirebaseMessaging", 3);
                        context.registerReceiver(zr2Var, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        if (!m656b(context)) {
                            return;
                        }
                    }
                    try {
                        wakeLock.release();
                    } catch (RuntimeException unused) {
                    }
                } catch (RuntimeException unused2) {
                }
            } catch (IOException e) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e.getMessage());
                yr2Var.m8932d(false);
                if (m656b(context)) {
                    wakeLock.release();
                }
            }
        } catch (Throwable th) {
            if (m656b(context)) {
                try {
                    wakeLock.release();
                } catch (RuntimeException unused3) {
                }
            }
            throw th;
        }
    }
}
