package p000;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class qp2 {

    /* JADX INFO: renamed from: a */
    public static final String f11093a;

    /* JADX INFO: renamed from: b */
    public static final long f11094b;

    /* JADX INFO: renamed from: c */
    public static final int f11095c;

    /* JADX INFO: renamed from: d */
    public static final int f11096d;

    /* JADX INFO: renamed from: e */
    public static final long f11097e;

    /* JADX INFO: renamed from: f */
    public static final vg3 f11098f;

    static {
        String property;
        int i = oo2.f9889a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f11093a = property;
        f11094b = ye3.m8825D("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i2 = oo2.f9889a;
        if (i2 < 2) {
            i2 = 2;
        }
        f11095c = ye3.m8826E(i2, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f11096d = ye3.m8826E(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f11097e = TimeUnit.SECONDS.toNanos(ye3.m8825D("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f11098f = vg3.f13366e;
    }
}
