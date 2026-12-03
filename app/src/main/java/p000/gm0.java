package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class gm0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: b */
    public static final AtomicReference f4572b = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public final Context f4573a;

    public gm0(Context context) {
        this.f4573a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (hm0.f5064k) {
            try {
                Iterator it = ((C0905ua) hm0.f5065l.values()).iterator();
                while (it.hasNext()) {
                    ((hm0) it.next()).m3766h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f4573a.unregisterReceiver(this);
    }
}
