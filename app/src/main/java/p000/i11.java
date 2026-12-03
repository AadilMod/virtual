package p000;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class i11 extends ad2 {

    /* JADX INFO: renamed from: a */
    public final Handler f5329a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f5330b;

    public i11(Handler handler) {
        this.f5329a = handler;
    }

    @Override // p000.ad2
    /* JADX INFO: renamed from: a */
    public final ra0 mo148a(Runnable runnable, TimeUnit timeUnit) {
        ff0 ff0Var = ff0.f3909a;
        if (TimeUnit.NANOSECONDS == null) {
            C0933v1.m7865l("unit == null");
            return null;
        }
        if (this.f5330b) {
            return ff0Var;
        }
        Handler handler = this.f5329a;
        j11 j11Var = new j11(handler, runnable);
        Message messageObtain = Message.obtain(handler, j11Var);
        messageObtain.obj = this;
        this.f5329a.sendMessageDelayed(messageObtain, 0L);
        if (!this.f5330b) {
            return j11Var;
        }
        this.f5329a.removeCallbacks(j11Var);
        return ff0Var;
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        this.f5330b = true;
        this.f5329a.removeCallbacksAndMessages(this);
    }
}
