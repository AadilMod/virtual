package p000;

import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class te3 {

    /* JADX INFO: renamed from: f */
    public static final e31 f12361f = new e31("TokenRefresher", new String[]{"FirebaseAuth:"});

    /* JADX INFO: renamed from: a */
    public final hm0 f12362a;

    /* JADX INFO: renamed from: b */
    public volatile long f12363b;

    /* JADX INFO: renamed from: c */
    public volatile long f12364c;

    /* JADX INFO: renamed from: d */
    public final a73 f12365d;

    /* JADX INFO: renamed from: e */
    public final io1 f12366e;

    public te3(hm0 hm0Var) {
        f12361f.m2580d("Initializing TokenRefresher", new Object[0]);
        do0.m2306i(hm0Var);
        this.f12362a = hm0Var;
        HandlerThread handlerThread = new HandlerThread("TokenRefresher", 10);
        handlerThread.start();
        a73 a73Var = new a73(handlerThread.getLooper());
        Looper.getMainLooper();
        this.f12365d = a73Var;
        hm0Var.m3763b();
        this.f12366e = new io1(this, hm0Var.f5067b);
    }

    /* JADX INFO: renamed from: a */
    public final void m7531a() {
        hm0 hm0Var = this.f12362a;
        e31 e31Var = f12361f;
        long j = this.f12363b;
        gb3.m3328f(hm0Var).getClass();
        e31Var.m2580d(ky2.m4902c("Scheduling refresh for ", j - 300000), new Object[0]);
        this.f12365d.removeCallbacks(this.f12366e);
        long jCurrentTimeMillis = this.f12363b - System.currentTimeMillis();
        ((gb3) hm0Var.m3764c(gb3.class)).getClass();
        this.f12364c = Math.max(jCurrentTimeMillis - 300000, 0L) / 1000;
        this.f12365d.postDelayed(this.f12366e, this.f12364c * 1000);
    }
}
