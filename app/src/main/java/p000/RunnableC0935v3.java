package p000;

import android.os.Process;

/* JADX INFO: renamed from: v3 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0935v3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13125a;

    /* JADX INFO: renamed from: b */
    public final Runnable f13126b;

    public /* synthetic */ RunnableC0935v3(Runnable runnable, int i) {
        this.f13125a = i;
        this.f13126b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13125a;
        Runnable runnable = this.f13126b;
        switch (i) {
            case 0:
                Process.setThreadPriority(10);
                runnable.run();
                break;
            case 1:
                try {
                    runnable.run();
                } catch (Exception e) {
                    ay0.m753k(e, "Executor", "Background execution failure.");
                    return;
                }
                break;
            case 2:
                runnable.run();
                break;
            default:
                Process.setThreadPriority(0);
                runnable.run();
                break;
        }
    }

    public String toString() {
        switch (this.f13125a) {
            case 2:
                return this.f13126b.toString();
            default:
                return super.toString();
        }
    }
}
