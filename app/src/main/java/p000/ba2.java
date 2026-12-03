package p000;

import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public final class ba2 {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f1217a;

    /* JADX INFO: renamed from: b */
    public final s31 f1218b;

    /* JADX INFO: renamed from: h */
    public ScheduledFuture f1224h;

    /* JADX INFO: renamed from: i */
    public long f1225i;

    /* JADX INFO: renamed from: g */
    public final Random f1223g = new Random();

    /* JADX INFO: renamed from: j */
    public boolean f1226j = true;

    /* JADX INFO: renamed from: c */
    public final long f1219c = 1000;

    /* JADX INFO: renamed from: d */
    public final long f1220d = 30000;

    /* JADX INFO: renamed from: f */
    public final double f1222f = 1.3d;

    /* JADX INFO: renamed from: e */
    public final double f1221e = 0.7d;

    public ba2(ScheduledExecutorService scheduledExecutorService, s31 s31Var) {
        this.f1217a = scheduledExecutorService;
        this.f1218b = s31Var;
    }
}
