package p000;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ma1 {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f7671a;

    /* JADX INFO: renamed from: b */
    public final hk2 f7672b;

    /* JADX INFO: renamed from: c */
    public final ja2 f7673c;

    /* JADX INFO: renamed from: d */
    public int f7674d;

    /* JADX INFO: renamed from: e */
    public ScheduledFuture f7675e;

    /* JADX INFO: renamed from: f */
    public ScheduledFuture f7676f;

    /* JADX INFO: renamed from: g */
    public final pf1 f7677g;

    /* JADX INFO: renamed from: h */
    public final pf1 f7678h;

    /* JADX INFO: renamed from: i */
    public final long f7679i;

    /* JADX INFO: renamed from: j */
    public final long f7680j;

    public ma1(ja2 ja2Var, ScheduledExecutorService scheduledExecutorService, long j, long j2) {
        hk2 hk2Var = new hk2();
        this.f7674d = 1;
        this.f7677g = new pf1(new ka1(this, 0));
        this.f7678h = new pf1(new ka1(this, 1));
        this.f7673c = ja2Var;
        wx0.m8388l(scheduledExecutorService, "scheduler");
        this.f7671a = scheduledExecutorService;
        this.f7672b = hk2Var;
        this.f7679i = j;
        this.f7680j = j2;
        hk2Var.f5018a = false;
        hk2Var.m3733b();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5281a() {
        try {
            hk2 hk2Var = this.f7672b;
            hk2Var.f5018a = false;
            hk2Var.m3733b();
            int i = this.f7674d;
            if (i == 2) {
                this.f7674d = 3;
            } else if (i == 4 || i == 5) {
                ScheduledFuture scheduledFuture = this.f7675e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (this.f7674d == 5) {
                    this.f7674d = 1;
                } else {
                    this.f7674d = 2;
                    wx0.m8393q("There should be no outstanding pingFuture", this.f7676f == null);
                    this.f7676f = this.f7671a.schedule(this.f7678h, this.f7679i, TimeUnit.NANOSECONDS);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m5282b() {
        try {
            int i = this.f7674d;
            if (i == 1) {
                this.f7674d = 2;
                if (this.f7676f == null) {
                    ScheduledExecutorService scheduledExecutorService = this.f7671a;
                    pf1 pf1Var = this.f7678h;
                    long j = this.f7679i;
                    hk2 hk2Var = this.f7672b;
                    this.f7676f = scheduledExecutorService.schedule(pf1Var, j - hk2Var.m3732a(), TimeUnit.NANOSECONDS);
                }
            } else if (i == 5) {
                this.f7674d = 4;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
