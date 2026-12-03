package p000;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class za2 extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final String f15358a;

    /* JADX INFO: renamed from: b */
    public final int f15359b;

    /* JADX INFO: renamed from: c */
    public final boolean f15360c;

    public za2(int i, String str, boolean z) {
        this.f15358a = str;
        this.f15359b = i;
        this.f15360c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f15358a + '-' + incrementAndGet();
        Thread c0101cc = this.f15360c ? new C0101cc(runnable, str) : new Thread(runnable, str);
        c0101cc.setPriority(this.f15359b);
        c0101cc.setDaemon(true);
        return c0101cc;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return li2.m5071l(new StringBuilder("RxThreadFactory["), this.f15358a, "]");
    }

    public za2(String str) {
        this(5, str, false);
    }
}
