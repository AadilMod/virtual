package p000;

import android.os.Handler;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class k11 extends bd2 {

    /* JADX INFO: renamed from: a */
    public final Handler f6474a;

    public k11(Handler handler) {
        this.f6474a = handler;
    }

    @Override // p000.bd2
    /* JADX INFO: renamed from: a */
    public final ad2 mo1016a() {
        return new i11(this.f6474a);
    }

    @Override // p000.bd2
    /* JADX INFO: renamed from: c */
    public final ra0 mo1018c(Runnable runnable) {
        if (TimeUnit.NANOSECONDS == null) {
            C0933v1.m7865l("unit == null");
            return null;
        }
        Handler handler = this.f6474a;
        j11 j11Var = new j11(handler, runnable);
        handler.postDelayed(j11Var, 0L);
        return j11Var;
    }
}
