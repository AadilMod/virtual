package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class zr2 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public as2 f15716a;

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        as2 as2Var = this.f15716a;
        if (as2Var == null) {
            return;
        }
        if (as2Var.m657c()) {
            Log.isLoggable("FirebaseMessaging", 3);
            as2 as2Var2 = this.f15716a;
            as2Var2.f964d.f15105e.schedule(as2Var2, 0L, TimeUnit.SECONDS);
            context.unregisterReceiver(this);
            this.f15716a = null;
        }
    }
}
