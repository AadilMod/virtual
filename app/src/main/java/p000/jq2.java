package p000;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class jq2 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ThreadFactory f6368a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f6369b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AtomicLong f6370c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Boolean f6371d;

    public jq2(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool) {
        this.f6368a = threadFactory;
        this.f6369b = str;
        this.f6370c = atomicLong;
        this.f6371d = bool;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f6368a.newThread(runnable);
        Objects.requireNonNull(threadNewThread);
        AtomicLong atomicLong = this.f6370c;
        Objects.requireNonNull(atomicLong);
        threadNewThread.setName(String.format(Locale.ROOT, this.f6369b, Long.valueOf(atomicLong.getAndIncrement())));
        Boolean bool = this.f6371d;
        if (bool != null) {
            threadNewThread.setDaemon(bool.booleanValue());
        }
        return threadNewThread;
    }
}
