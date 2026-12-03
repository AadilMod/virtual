package p000;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class aq1 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final String f927a;

    /* JADX INFO: renamed from: b */
    public final ThreadFactory f928b = Executors.defaultThreadFactory();

    public aq1(String str) {
        this.f927a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f928b.newThread(new RunnableC0935v3(runnable, 3));
        threadNewThread.setName(this.f927a);
        return threadNewThread;
    }
}
