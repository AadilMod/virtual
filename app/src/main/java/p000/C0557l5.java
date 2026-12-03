package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: l5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0557l5 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public boolean f7073a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0097c8 f7074b;

    public C0557l5(C0097c8 c0097c8) {
        this.f7074b = c0097c8;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C0097c8 c0097c8 = this.f7074b;
        boolean zM1336m = c0097c8.m1336m();
        if (c0097c8.m1336m() && !this.f7073a) {
            c0097c8.m1345w(true);
        } else if (!zM1336m && this.f7073a) {
            c0097c8.m1345w(false);
        }
        this.f7073a = zM1336m;
    }
}
