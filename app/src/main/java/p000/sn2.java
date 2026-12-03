package p000;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class sn2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12063a;

    /* JADX INFO: renamed from: b */
    public final long f12064b;

    /* JADX INFO: renamed from: c */
    public final Object f12065c;

    /* JADX INFO: renamed from: d */
    public final Object f12066d;

    /* JADX INFO: renamed from: e */
    public final Executor f12067e;

    public sn2(FirebaseMessaging firebaseMessaging, long j) {
        this.f12063a = 0;
        this.f12067e = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new aq1("firebase-iid-executor"));
        this.f12066d = firebaseMessaging;
        this.f12064b = j;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) firebaseMessaging.f2460b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f12065c = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7326a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) ((FirebaseMessaging) this.f12066d).f2460b.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: b */
    public boolean m7327b() throws IOException {
        try {
            if (((FirebaseMessaging) this.f12066d).m1747a() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        } catch (IOException e) {
            String message = e.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                if (e.getMessage() != null) {
                    throw e;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12063a) {
            case 0:
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.f12065c;
                if2 if2VarM4022N = if2.m4022N();
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f12066d;
                if (if2VarM4022N.m4045U(firebaseMessaging.f2460b)) {
                    wakeLock.acquire();
                }
                try {
                    try {
                        synchronized (firebaseMessaging) {
                            firebaseMessaging.f2470l = true;
                        }
                        if (!firebaseMessaging.f2468j.m2414h()) {
                            synchronized (firebaseMessaging) {
                                firebaseMessaging.f2470l = false;
                            }
                            if (!if2.m4022N().m4045U(firebaseMessaging.f2460b)) {
                                return;
                            }
                        } else if (!if2.m4022N().m4044T(firebaseMessaging.f2460b) || m7326a()) {
                            if (m7327b()) {
                                synchronized (firebaseMessaging) {
                                    firebaseMessaging.f2470l = false;
                                }
                            } else {
                                firebaseMessaging.m1751g(this.f12064b);
                            }
                            if (!if2.m4022N().m4045U(firebaseMessaging.f2460b)) {
                                return;
                            }
                        } else {
                            rn2 rn2Var = new rn2();
                            rn2Var.f11611c = this;
                            rn2Var.m7069a();
                            if (!if2.m4022N().m4045U(firebaseMessaging.f2460b)) {
                                return;
                            }
                        }
                    } catch (IOException e) {
                        Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e.getMessage() + ". Won't retry the operation.");
                        synchronized (firebaseMessaging) {
                            firebaseMessaging.f2470l = false;
                            if (!if2.m4022N().m4045U(firebaseMessaging.f2460b)) {
                                return;
                            }
                        }
                    }
                    wakeLock.release();
                    return;
                } catch (Throwable th) {
                    if (if2.m4022N().m4045U(firebaseMessaging.f2460b)) {
                        wakeLock.release();
                    }
                    throw th;
                }
            default:
                ((fo2) this.f12067e).execute((eo2) this.f12065c);
                return;
        }
    }

    public String toString() {
        switch (this.f12063a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append(((RunnableC0624mz) this.f12066d).toString());
                sb.append("(scheduled in SynchronizationContext with delay of ");
                return hl0.m3744i(sb, this.f12064b, ")");
            default:
                return super.toString();
        }
    }

    public sn2(fo2 fo2Var, eo2 eo2Var, RunnableC0624mz runnableC0624mz, long j) {
        this.f12063a = 1;
        this.f12067e = fo2Var;
        this.f12065c = eo2Var;
        this.f12066d = runnableC0624mz;
        this.f12064b = j;
    }
}
