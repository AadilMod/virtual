package p000;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: kv */
/* JADX INFO: loaded from: classes.dex */
public final class C0546kv extends bd2 {

    /* JADX INFO: renamed from: b */
    public static final C0472iv f6962b;

    /* JADX INFO: renamed from: c */
    public static final za2 f6963c;

    /* JADX INFO: renamed from: d */
    public static final int f6964d;

    /* JADX INFO: renamed from: e */
    public static final C0509jv f6965e;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f6966a;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f6964d = iAvailableProcessors;
        C0509jv c0509jv = new C0509jv(new za2("RxComputationShutdown"));
        f6965e = c0509jv;
        c0509jv.mo724c();
        za2 za2Var = new za2(Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), "RxComputationThreadPool", true);
        f6963c = za2Var;
        C0472iv c0472iv = new C0472iv(0, za2Var);
        f6962b = c0472iv;
        for (C0509jv c0509jv2 : c0472iv.f5820b) {
            c0509jv2.mo724c();
        }
    }

    public C0546kv() {
        C0472iv c0472iv = f6962b;
        AtomicReference atomicReference = new AtomicReference(c0472iv);
        this.f6966a = atomicReference;
        C0472iv c0472iv2 = new C0472iv(f6964d, f6963c);
        while (!atomicReference.compareAndSet(c0472iv, c0472iv2)) {
            if (atomicReference.get() != c0472iv) {
                for (C0509jv c0509jv : c0472iv2.f5820b) {
                    c0509jv.mo724c();
                }
                return;
            }
        }
    }

    @Override // p000.bd2
    /* JADX INFO: renamed from: a */
    public final ad2 mo1016a() {
        C0509jv c0509jv;
        C0472iv c0472iv = (C0472iv) this.f6966a.get();
        int i = c0472iv.f5819a;
        if (i == 0) {
            c0509jv = f6965e;
        } else {
            C0509jv[] c0509jvArr = c0472iv.f5820b;
            long j = c0472iv.f5821c;
            c0472iv.f5821c = 1 + j;
            c0509jv = c0509jvArr[(int) (j % ((long) i))];
        }
        return new C0437hv(c0509jv);
    }

    @Override // p000.bd2
    /* JADX INFO: renamed from: c */
    public final ra0 mo1018c(Runnable runnable) {
        C0509jv c0509jv;
        C0472iv c0472iv = (C0472iv) this.f6966a.get();
        int i = c0472iv.f5819a;
        if (i == 0) {
            c0509jv = f6965e;
        } else {
            C0509jv[] c0509jvArr = c0472iv.f5820b;
            long j = c0472iv.f5821c;
            c0472iv.f5821c = 1 + j;
            c0509jv = c0509jvArr[(int) (j % ((long) i))];
        }
        c0509jv.getClass();
        xc2 xc2Var = new xc2(runnable);
        try {
            xc2Var.m8529a(c0509jv.f6913a.submit(xc2Var));
            return xc2Var;
        } catch (RejectedExecutionException e) {
            AbstractC0694on.m6246n(e);
            return ff0.f3909a;
        }
    }
}
