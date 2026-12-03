package p000;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class iy0 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final ThreadFactoryC0972w3 f5867a;

    /* JADX INFO: renamed from: b */
    public final String f5868b;

    /* JADX INFO: renamed from: c */
    public final ae0 f5869c;

    /* JADX INFO: renamed from: d */
    public final boolean f5870d;

    /* JADX INFO: renamed from: e */
    public final AtomicInteger f5871e;

    public iy0(ThreadFactoryC0972w3 threadFactoryC0972w3, String str, boolean z) {
        ae0 ae0Var = ae0.f203d;
        this.f5871e = new AtomicInteger();
        this.f5867a = threadFactoryC0972w3;
        this.f5868b = str;
        this.f5869c = ae0Var;
        this.f5870d = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        RunnableC0592m3 runnableC0592m3 = new RunnableC0592m3(23, this, runnable);
        this.f5867a.getClass();
        C0101cc c0101cc = new C0101cc(runnableC0592m3);
        c0101cc.setName("glide-" + this.f5868b + "-thread-" + this.f5871e.getAndIncrement());
        return c0101cc;
    }
}
