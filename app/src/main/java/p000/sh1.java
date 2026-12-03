package p000;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class sh1 extends WeakReference {

    /* JADX INFO: renamed from: f */
    public static final boolean f11967f = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));

    /* JADX INFO: renamed from: g */
    public static final RuntimeException f11968g;

    /* JADX INFO: renamed from: a */
    public final ReferenceQueue f11969a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap f11970b;

    /* JADX INFO: renamed from: c */
    public final String f11971c;

    /* JADX INFO: renamed from: d */
    public final SoftReference f11972d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f11973e;

    static {
        RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        runtimeException.setStackTrace(new StackTraceElement[0]);
        f11968g = runtimeException;
    }

    public sh1(th1 th1Var, qh1 qh1Var, ReferenceQueue referenceQueue, ConcurrentMap concurrentMap) {
        super(th1Var, referenceQueue);
        this.f11973e = new AtomicBoolean();
        this.f11972d = new SoftReference(f11967f ? new RuntimeException("ManagedChannel allocation site") : f11968g);
        this.f11971c = qh1Var.toString();
        this.f11969a = referenceQueue;
        this.f11970b = concurrentMap;
        concurrentMap.put(this, this);
        m7287a(referenceQueue);
    }

    /* JADX INFO: renamed from: a */
    public static void m7287a(ReferenceQueue referenceQueue) {
        while (true) {
            sh1 sh1Var = (sh1) referenceQueue.poll();
            if (sh1Var == null) {
                return;
            }
            SoftReference softReference = sh1Var.f11972d;
            RuntimeException runtimeException = (RuntimeException) softReference.get();
            boolean z = sh1Var.f11973e.get();
            super.clear();
            sh1Var.f11970b.remove(sh1Var);
            softReference.clear();
            if (!z) {
                Level level = Level.SEVERE;
                Logger logger = th1.f12387e;
                if (logger.isLoggable(level)) {
                    LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                    logRecord.setLoggerName(logger.getName());
                    logRecord.setParameters(new Object[]{sh1Var.f11971c});
                    logRecord.setThrown(runtimeException);
                    logger.log(logRecord);
                }
            }
        }
    }

    @Override // java.lang.ref.Reference
    public final void clear() {
        super.clear();
        this.f11970b.remove(this);
        this.f11972d.clear();
        m7287a(this.f11969a);
    }
}
