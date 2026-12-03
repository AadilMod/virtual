package p000;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: wb */
/* JADX INFO: loaded from: classes.dex */
public final class C0980wb {

    /* JADX INFO: renamed from: c */
    public final ArrayList f13805c = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final ArrayList f13804b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final ExecutorC0906ub f13803a = new ExecutorC0906ub(this);

    /* JADX INFO: renamed from: a */
    public final Task m8220a(Callable callable) {
        ExecutorC0906ub executorC0906ub = this.f13803a;
        executorC0906ub.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            executorC0906ub.execute(new RunnableC0553l1(6, taskCompletionSource, callable));
        } catch (RejectedExecutionException unused) {
            xx0.m8677e(2, C0980wb.class.getSimpleName(), "Refused to enqueue task after panic", new Object[0]);
        }
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: b */
    public final o51 m8221b(EnumC0943vb enumC0943vb, long j, Runnable runnable) {
        ScheduledFuture<?> scheduledFutureSchedule;
        if (this.f13805c.contains(enumC0943vb)) {
            j = 0;
        }
        System.currentTimeMillis();
        o51 o51Var = new o51(this, runnable);
        ExecutorC0906ub executorC0906ub = this.f13803a;
        RunnableC0590m1 runnableC0590m1 = new RunnableC0590m1(o51Var, 5);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (executorC0906ub) {
            scheduledFutureSchedule = executorC0906ub.f12722a.schedule(runnableC0590m1, j, timeUnit);
        }
        o51Var.f8860c = scheduledFutureSchedule;
        this.f13804b.add(o51Var);
        return o51Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m8222c(Runnable runnable) {
        m8220a(new CallableC0757qb(runnable, 0));
    }

    /* JADX INFO: renamed from: d */
    public final void m8223d(Throwable th) {
        this.f13803a.f12722a.shutdownNow();
        new Handler(Looper.getMainLooper()).post(new RunnableC0590m1(th, 4));
    }

    /* JADX INFO: renamed from: e */
    public final void m8224e() {
        Thread threadCurrentThread = Thread.currentThread();
        ExecutorC0906ub executorC0906ub = this.f13803a;
        Thread thread = executorC0906ub.f12723b;
        if (thread == threadCurrentThread) {
            return;
        }
        iw2.m4262l("We are running on the wrong thread. Expected to be on the AsyncQueue thread %s/%d but was %s/%d", thread.getName(), Long.valueOf(executorC0906ub.f12723b.getId()), threadCurrentThread.getName(), Long.valueOf(threadCurrentThread.getId()));
        throw null;
    }
}
