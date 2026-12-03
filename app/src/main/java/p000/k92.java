package p000;

/* JADX INFO: loaded from: classes.dex */
public final class k92 implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        throw ak2.m237e(th).m242h("Uncaught exception in the SynchronizationContext. Re-thrown.").m238a();
    }
}
