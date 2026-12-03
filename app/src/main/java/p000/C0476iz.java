package p000;

import java.io.File;

/* JADX INFO: renamed from: iz */
/* JADX INFO: loaded from: classes.dex */
public final class C0476iz implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final File f5873a;

    /* JADX INFO: renamed from: b */
    public final String f5874b;

    /* JADX INFO: renamed from: c */
    public final Thread.UncaughtExceptionHandler f5875c;

    public C0476iz(File file, String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f5873a = file;
        this.f5874b = str;
        this.f5875c = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        thread.getClass();
        th.getClass();
        File file = C0661nz.f8742a;
        C0661nz.m5708F(this.f5873a, this.f5874b, "app-crash", th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f5875c;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
