package p000;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class o50 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8852a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8853b;

    public /* synthetic */ o50(Object obj, int i) {
        this.f8852a = i;
        this.f8853b = obj;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        int i = this.f8852a;
        Object obj = this.f8853b;
        switch (i) {
            case 0:
                ((o51) ((p50) obj).f10152b).m5775F(th);
                break;
            default:
                Logger logger = qh1.f10921e0;
                Level level = Level.SEVERE;
                StringBuilder sb = new StringBuilder("[");
                qh1 qh1Var = (qh1) obj;
                j71 j71Var = qh1Var.f10955a;
                sb.append(j71Var);
                sb.append("] Uncaught exception in the SynchronizationContext. Panic!");
                logger.log(level, sb.toString(), th);
                try {
                    qh1Var.m6770r(th);
                } catch (Throwable th2) {
                    logger.log(level, "[" + j71Var + "] Uncaught exception while panicking", th2);
                }
                break;
        }
    }
}
