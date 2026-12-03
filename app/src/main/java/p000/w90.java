package p000;

import android.os.Binder;
import android.os.Process;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class w90 implements Callable, ku0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13778a;

    /* JADX INFO: renamed from: b */
    public final Object f13779b;

    public /* synthetic */ w90(Object obj, int i) {
        this.f13778a = i;
        this.f13779b = obj;
    }

    @Override // p000.ku0
    public Object apply(Object obj) {
        return this.f13779b;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f13778a) {
            case 0:
                synchronized (((aa0) this.f13779b)) {
                    try {
                        aa0 aa0Var = (aa0) this.f13779b;
                        if (aa0Var.f140p != null) {
                            aa0Var.m130H();
                            if (((aa0) this.f13779b).m125B()) {
                                ((aa0) this.f13779b).m129F();
                                ((aa0) this.f13779b).f142r = 0;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            case 1:
                return this.f13779b;
            default:
                RunnableC0065bc runnableC0065bc = (RunnableC0065bc) this.f13779b;
                runnableC0065bc.f1237d.set(true);
                try {
                    Process.setThreadPriority(10);
                    n73 n73Var = runnableC0065bc.f1238e;
                    Iterator it = n73Var.f8277j.iterator();
                    if (!it.hasNext()) {
                        try {
                            n73Var.f8276i.tryAcquire(0, 5L, TimeUnit.SECONDS);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                        break;
                    } else {
                        ((x53) it.next()).getClass();
                        pt1.m6570b();
                    }
                    Binder.flushPendingCommands();
                    runnableC0065bc.m1012a(null);
                    return null;
                } catch (Throwable th2) {
                    try {
                        runnableC0065bc.f1236c.set(true);
                        throw th2;
                    } catch (Throwable th3) {
                        runnableC0065bc.m1012a(null);
                        throw th3;
                    }
                }
        }
    }
}
