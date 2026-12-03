package p000;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class v72 extends Thread {

    /* JADX INFO: renamed from: a */
    public final int f13194a;

    public v72(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f13194a = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f13194a);
        super.run();
    }
}
