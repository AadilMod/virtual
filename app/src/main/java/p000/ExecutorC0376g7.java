package p000;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: g7 */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0376g7 implements Executor {

    /* JADX INFO: renamed from: a */
    public final Object f4377a = new Object();

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f4378b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public final ExecutorC0413h7 f4379c;

    /* JADX INFO: renamed from: d */
    public Runnable f4380d;

    public ExecutorC0376g7(ExecutorC0413h7 executorC0413h7) {
        this.f4379c = executorC0413h7;
    }

    /* JADX INFO: renamed from: a */
    public final void m3275a() {
        synchronized (this.f4377a) {
            try {
                Runnable runnable = (Runnable) this.f4378b.poll();
                this.f4380d = runnable;
                if (runnable != null) {
                    this.f4379c.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f4377a) {
            try {
                this.f4378b.add(new RunnableC0553l1(4, this, runnable));
                if (this.f4380d == null) {
                    m3275a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
