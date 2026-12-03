package p000;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class yr2 {

    /* JADX INFO: renamed from: a */
    public final Context f15101a;

    /* JADX INFO: renamed from: b */
    public final C0291dx f15102b;

    /* JADX INFO: renamed from: c */
    public final s31 f15103c;

    /* JADX INFO: renamed from: e */
    public final ScheduledThreadPoolExecutor f15105e;

    /* JADX INFO: renamed from: g */
    public final wr2 f15107g;

    /* JADX INFO: renamed from: d */
    public final C0942va f15104d = new C0942va(0);

    /* JADX INFO: renamed from: f */
    public boolean f15106f = false;

    public yr2(C0291dx c0291dx, wr2 wr2Var, s31 s31Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f15102b = c0291dx;
        this.f15107g = wr2Var;
        this.f15103c = s31Var;
        this.f15101a = context;
        this.f15105e = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final void m8929a(vr2 vr2Var, IOException iOException) {
        synchronized (this.f15104d) {
            try {
                String str = vr2Var.f13534c;
                if (this.f15104d.containsKey(str)) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f15104d.get(str);
                    TaskCompletionSource taskCompletionSource = (TaskCompletionSource) arrayDeque.poll();
                    if (taskCompletionSource != null) {
                        if (iOException == null) {
                            taskCompletionSource.setResult(null);
                        } else {
                            taskCompletionSource.setException(iOException);
                        }
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f15104d.remove(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8930b(vr2 vr2Var) throws IOException {
        s31 s31Var = this.f15103c;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) s31Var.f11803d;
        mn0 mn0Var = (mn0) s31Var.f11801b;
        try {
            String str = vr2Var.f13533b;
            String str2 = vr2Var.f13532a;
            int iHashCode = str.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && str.equals("U")) {
                    ln0 ln0Var = (ln0) mn0Var;
                    String str3 = ((C0566le) s31.m7174k(ln0Var.m5107d())).f7200a;
                    firebaseMessaging.m1747a();
                    s31Var.m7186N(str2, str3, (String) s31.m7174k(ln0Var.m5106c()), "unsubscribe");
                    Log.isLoggable("FirebaseMessaging", 3);
                    return true;
                }
            } else if (str.equals("S")) {
                ln0 ln0Var2 = (ln0) mn0Var;
                String str4 = ((C0566le) s31.m7174k(ln0Var2.m5107d())).f7200a;
                firebaseMessaging.m1747a();
                s31Var.m7186N(str2, str4, (String) s31.m7174k(ln0Var2.m5106c()), "subscribe");
                Log.isLoggable("FirebaseMessaging", 3);
                return true;
            }
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        } catch (IOException e) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e.getMessage())) {
                if (e.getMessage() != null) {
                    throw e;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Task m8931c(vr2 vr2Var) {
        ArrayDeque arrayDeque;
        wr2 wr2Var = this.f15107g;
        synchronized (wr2Var) {
            ry0 ry0Var = wr2Var.f14030a;
            String str = vr2Var.f13534c;
            ry0Var.getClass();
            if (!TextUtils.isEmpty(str) && !str.contains((String) ry0Var.f11744d)) {
                synchronized (((ArrayDeque) ry0Var.f11745e)) {
                    if (((ArrayDeque) ry0Var.f11745e).add(str)) {
                        ((ScheduledThreadPoolExecutor) ry0Var.f11746f).execute(new kg2(ry0Var, 0));
                    }
                }
            }
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (this.f15104d) {
            try {
                String str2 = vr2Var.f13534c;
                if (this.f15104d.containsKey(str2)) {
                    arrayDeque = (ArrayDeque) this.f15104d.get(str2);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.f15104d.put(str2, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(taskCompletionSource);
            } catch (Throwable th) {
                throw th;
            }
        }
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m8932d(boolean z) {
        this.f15106f = z;
    }

    /* JADX INFO: renamed from: e */
    public final void m8933e() {
        boolean z;
        if (this.f15107g.m8316a() != null) {
            synchronized (this) {
                z = this.f15106f;
            }
            if (z) {
                return;
            }
            m8935g(0L);
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m8934f() {
        while (true) {
            synchronized (this) {
                try {
                    vr2 vr2VarM8316a = this.f15107g.m8316a();
                    if (vr2VarM8316a == null) {
                        Log.isLoggable("FirebaseMessaging", 3);
                        return true;
                    }
                    try {
                        if (!m8930b(vr2VarM8316a)) {
                            return false;
                        }
                        this.f15107g.m8317b(vr2VarM8316a);
                        m8929a(vr2VarM8316a, null);
                    } catch (IOException e) {
                        Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Won't retry Topic operation.");
                        this.f15107g.m8317b(vr2VarM8316a);
                        m8929a(vr2VarM8316a, e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m8935g(long j) {
        this.f15105e.schedule(new as2(this, this.f15101a, this.f15102b, Math.min(Math.max(30L, 2 * j), 28800L)), j, TimeUnit.SECONDS);
        m8932d(true);
    }
}
