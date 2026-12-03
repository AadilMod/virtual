package p000;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: cc */
/* JADX INFO: loaded from: classes.dex */
public final class C0101cc extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1645a = 1;

    public /* synthetic */ C0101cc(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        switch (this.f1645a) {
            case 0:
                break;
            case 1:
                Process.setThreadPriority(9);
                super.run();
                return;
            case 2:
            default:
                super.run();
                return;
            case 3:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
        }
        while (true) {
            try {
                ug1 ug1Var = C0344fc.f3871h;
                ReentrantLock reentrantLock = C0344fc.f3873j;
                reentrantLock.lock();
                try {
                    C0344fc c0344fcM6531B = po2.m6531B();
                    if (c0344fcM6531B == C0344fc.f3872i) {
                        C0344fc.f3872i = null;
                        reentrantLock.unlock();
                        return;
                    } else {
                        reentrantLock.unlock();
                        if (c0344fcM6531B != null) {
                            c0344fcM6531B.mo3034j();
                        }
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    public /* synthetic */ C0101cc(Runnable runnable, String str) {
        super(runnable, str);
    }

    public /* synthetic */ C0101cc(String str) {
        super(str);
    }

    public /* synthetic */ C0101cc(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
