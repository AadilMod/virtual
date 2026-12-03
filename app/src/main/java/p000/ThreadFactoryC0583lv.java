package p000;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: lv */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0583lv implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f7467a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f7467a);
        thread.setPriority(10);
        return thread;
    }
}
