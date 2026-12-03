package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: ob */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0674ob implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8921a;

    /* JADX INFO: renamed from: b */
    public final Object f8922b;

    public ExecutorC0674ob() {
        this.f8921a = 0;
        this.f8922b = new Handler(Looper.getMainLooper());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.f8921a;
        Object obj = this.f8922b;
        switch (i) {
            case 0:
                ((Handler) obj).post(runnable);
                return;
            case 1:
                Handler handler = (Handler) obj;
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 2:
                Handler handler2 = (Handler) obj;
                runnable.getClass();
                if (handler2.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler2 + " is shutting down");
            case 3:
                ((Handler) obj).post(runnable);
                return;
            default:
                ((Executor) obj).execute(new RunnableC0935v3(runnable, 1));
                return;
        }
    }

    public /* synthetic */ ExecutorC0674ob(Object obj, int i) {
        this.f8921a = i;
        this.f8922b = obj;
    }
}
