package p000;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class n10 implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    public static final ThreadFactory f8125e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a */
    public final AtomicLong f8126a = new AtomicLong();

    /* JADX INFO: renamed from: b */
    public final String f8127b;

    /* JADX INFO: renamed from: c */
    public final int f8128c;

    /* JADX INFO: renamed from: d */
    public final StrictMode.ThreadPolicy f8129d;

    public n10(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        this.f8127b = str;
        this.f8128c = i;
        this.f8129d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f8125e.newThread(new RunnableC0553l1(23, this, runnable));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.f8127b + " Thread #" + this.f8126a.getAndIncrement());
        return threadNewThread;
    }
}
