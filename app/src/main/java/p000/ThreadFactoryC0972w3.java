package p000;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: w3 */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC0972w3 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13702a;

    public /* synthetic */ ThreadFactoryC0972w3(int i) {
        this.f13702a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f13702a) {
            case 0:
                return new Thread(new RunnableC0935v3(runnable, 0), "glide-active-resources");
            case 1:
                return new C0101cc(runnable);
            default:
                return new v72(runnable);
        }
    }
}
