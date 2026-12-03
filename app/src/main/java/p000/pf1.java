package p000;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class pf1 implements Runnable {

    /* JADX INFO: renamed from: b */
    public static final Logger f10302b = Logger.getLogger(pf1.class.getName());

    /* JADX INFO: renamed from: a */
    public final Runnable f10303a;

    public pf1(Runnable runnable) {
        wx0.m8388l(runnable, "task");
        this.f10303a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f10303a;
        try {
            runnable.run();
        } catch (Throwable th) {
            f10302b.log(Level.SEVERE, "Exception while executing runnable " + runnable, th);
            Object obj = rq2.f11645a;
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            C0933v1.m7857d(th);
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.f10303a + ")";
    }
}
