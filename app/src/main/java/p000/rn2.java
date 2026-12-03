package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: loaded from: classes.dex */
public final class rn2 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11609a = 0;

    /* JADX INFO: renamed from: b */
    public Context f11610b;

    /* JADX INFO: renamed from: c */
    public Object f11611c;

    public rn2(sy2 sy2Var) {
        this.f11611c = sy2Var;
    }

    /* JADX INFO: renamed from: a */
    public void m7069a() {
        Log.isLoggable("FirebaseMessaging", 3);
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        sn2 sn2Var = (sn2) this.f11611c;
        if (sn2Var != null) {
            Context context = ((FirebaseMessaging) sn2Var.f12066d).f2460b;
            this.f11610b = context;
            context.registerReceiver(this, intentFilter);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f11609a) {
            case 0:
                sn2 sn2Var = (sn2) this.f11611c;
                if (sn2Var != null && sn2Var.m7326a()) {
                    Log.isLoggable("FirebaseMessaging", 3);
                    sn2 sn2Var2 = (sn2) this.f11611c;
                    ((FirebaseMessaging) sn2Var2.f12066d).getClass();
                    FirebaseMessaging.m1745b(sn2Var2, 0L);
                    Context context2 = this.f11610b;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.f11611c = null;
                    return;
                }
                return;
            default:
                Uri data = intent.getData();
                if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
                    ((pm2) ((sy2) this.f11611c).f12165c).getClass();
                    throw null;
                }
                return;
        }
    }

    public /* synthetic */ rn2() {
    }
}
