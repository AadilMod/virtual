package p000;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class qh0 extends ph0 implements i60 {

    /* JADX INFO: renamed from: c */
    public final Executor f10920c;

    public qh0(Executor executor) {
        Method method;
        this.f10920c = executor;
        Method method2 = AbstractC0657nv.f8698a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = AbstractC0657nv.f8698a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f10920c;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof qh0) && ((qh0) obj).f10920c == this.f10920c;
    }

    @Override // p000.i60
    /* JADX INFO: renamed from: f */
    public final ta0 mo2718f(long j, ar2 ar2Var, InterfaceC1113zx interfaceC1113zx) {
        Executor executor = this.f10920c;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(ar2Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                c91 c91Var = (c91) interfaceC1113zx.get(w11.f13681e);
                if (c91Var != null) {
                    c91Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFutureSchedule != null ? new sa0(scheduledFutureSchedule) : s40.f11809r.mo2718f(j, ar2Var, interfaceC1113zx);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.i60
    /* JADX INFO: renamed from: g */
    public final void mo2719g(long j, C0464im c0464im) {
        Executor executor = this.f10920c;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        boolean z = false;
        Object[] objArr = 0;
        if (scheduledExecutorService != null) {
            io1 io1Var = new io1(4, this, c0464im, z);
            InterfaceC1113zx interfaceC1113zx = c0464im.f5664e;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(io1Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                c91 c91Var = (c91) interfaceC1113zx.get(w11.f13681e);
                if (c91Var != null) {
                    c91Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            c0464im.m4173v(new C0281dm(scheduledFutureSchedule, objArr == true ? 1 : 0));
        } else {
            s40.f11809r.mo2719g(j, c0464im);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f10920c);
    }

    @Override // p000.AbstractC0256cy
    public final String toString() {
        return this.f10920c.toString();
    }

    @Override // p000.AbstractC0256cy
    /* JADX INFO: renamed from: w */
    public final void mo1306w(InterfaceC1113zx interfaceC1113zx, Runnable runnable) {
        try {
            this.f10920c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            c91 c91Var = (c91) interfaceC1113zx.get(w11.f13681e);
            if (c91Var != null) {
                c91Var.cancel(cancellationException);
            }
            q50 q50Var = ja0.f6084a;
            c50.f1570c.mo1306w(interfaceC1113zx, runnable);
        }
    }

    @Override // p000.ph0
    /* JADX INFO: renamed from: z */
    public final Executor mo1307z() {
        return this.f10920c;
    }
}
