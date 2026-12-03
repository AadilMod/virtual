package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: bc */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0065bc implements Runnable {

    /* JADX INFO: renamed from: f */
    public static Handler f1233f;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ n73 f1238e;

    /* JADX INFO: renamed from: b */
    public volatile int f1235b = 1;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f1236c = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f1237d = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public final ho1 f1234a = new ho1(this, new w90(this, 2));

    public RunnableC0065bc(n73 n73Var) {
        this.f1238e = n73Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m1012a(Object obj) {
        Handler handler;
        synchronized (RunnableC0065bc.class) {
            try {
                if (f1233f == null) {
                    f1233f = new Handler(Looper.getMainLooper());
                }
                handler = f1233f;
            } catch (Throwable th) {
                throw th;
            }
        }
        handler.post(new io1(0, this, obj));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1238e.m5568b();
    }
}
