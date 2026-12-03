package p000;

import android.os.Trace;
import java.util.ArrayList;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class me0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7737a;

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.f7737a) {
            case 0:
                try {
                    int i2 = ds2.f3165a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if ((je0.f6153k != null ? 1 : 0) != 0) {
                        je0.m4466a().m4468c();
                        break;
                    }
                    return;
                } finally {
                    int i3 = ds2.f3165a;
                    Trace.endSection();
                }
            case 1:
                return;
            default:
                ArrayList arrayList = new ArrayList(ed2.f3462d.keySet());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) obj;
                    if (scheduledThreadPoolExecutor.isShutdown()) {
                        ed2.f3462d.remove(scheduledThreadPoolExecutor);
                    } else {
                        scheduledThreadPoolExecutor.purge();
                    }
                }
                return;
        }
    }

    public String toString() {
        switch (this.f7737a) {
            case 1:
                return "EmptyRunnable";
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m5325a() {
    }
}
