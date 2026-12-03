package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: renamed from: f5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0337f5 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3784a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3785b;

    public /* synthetic */ C0337f5(Object obj, int i) {
        this.f3784a = i;
        this.f3785b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i = this.f3784a;
        Object obj = this.f3785b;
        switch (i) {
            case 0:
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    ((C0374g5) obj).f4360a.mo204h();
                    break;
                }
                break;
            default:
                ((AbstractC0746q1) obj).mo5565l();
                break;
        }
    }
}
