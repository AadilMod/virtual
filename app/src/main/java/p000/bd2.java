package p000;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class bd2 {
    static {
        Boolean.getBoolean("rx2.scheduler.use-nanotime");
        Long.getLong("rx2.scheduler.drift-tolerance", 15L).longValue();
    }

    /* JADX INFO: renamed from: a */
    public abstract ad2 mo1016a();

    /* JADX INFO: renamed from: b */
    public ra0 m1017b(Runnable runnable) {
        return mo1018c(runnable);
    }

    /* JADX INFO: renamed from: c */
    public ra0 mo1018c(Runnable runnable) {
        ad2 ad2VarMo1016a = mo1016a();
        zc2 zc2Var = new zc2(runnable, ad2VarMo1016a);
        ad2VarMo1016a.mo148a(zc2Var, TimeUnit.NANOSECONDS);
        return zc2Var;
    }
}
