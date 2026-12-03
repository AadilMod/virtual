package p000;

import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import okhttp3.internal._UtilJvmKt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t43 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f12249a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f12250b;

    public /* synthetic */ t43(String str, boolean z) {
        this.f12249a = str;
        this.f12250b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        TimeZone timeZone = _UtilJvmKt.f9371a;
        Thread thread = new Thread(runnable, this.f12249a);
        thread.setDaemon(this.f12250b);
        return thread;
    }
}
