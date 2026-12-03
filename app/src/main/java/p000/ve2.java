package p000;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class ve2 implements Executor {

    /* JADX INFO: renamed from: f */
    public static final Logger f13345f = Logger.getLogger(ve2.class.getName());

    /* JADX INFO: renamed from: a */
    public final Executor f13346a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f13347b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public int f13348c = 1;

    /* JADX INFO: renamed from: d */
    public long f13349d = 0;

    /* JADX INFO: renamed from: e */
    public final io1 f13350e = new io1(this);

    public ve2(Executor executor) {
        do0.m2306i(executor);
        this.f13346a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        do0.m2306i(runnable);
        synchronized (this.f13347b) {
            int i = this.f13348c;
            if (i != 4 && i != 3) {
                long j = this.f13349d;
                RunnableC0935v3 runnableC0935v3 = new RunnableC0935v3(runnable, 2);
                this.f13347b.add(runnableC0935v3);
                this.f13348c = 2;
                try {
                    this.f13346a.execute(this.f13350e);
                    if (this.f13348c != 2) {
                        return;
                    }
                    synchronized (this.f13347b) {
                        try {
                            if (this.f13349d == j && this.f13348c == 2) {
                                this.f13348c = 3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.f13347b) {
                        try {
                            int i2 = this.f13348c;
                            boolean z = true;
                            if ((i2 != 1 && i2 != 2) || !this.f13347b.removeLastOccurrence(runnableC0935v3)) {
                                z = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
            }
            this.f13347b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f13346a + "}";
    }
}
