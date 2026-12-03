package p000;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: renamed from: e5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0300e5 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3334a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3335b;

    public /* synthetic */ C0300e5(Object obj, int i) {
        this.f3334a = i;
        this.f3335b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        int i = this.f3334a;
        Object obj = this.f3335b;
        int i2 = 1;
        char c = 1;
        switch (i) {
            case 0:
                ((C0374g5) obj).f4360a.mo204h();
                break;
            case 1:
                ((C0097c8) obj).m1345w(true);
                break;
            default:
                iw2.m4270u().post(new ya0(i2, this, c == true ? 1 : 0));
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onBlockedStatusChanged(Network network, boolean z) {
        switch (this.f3334a) {
            case 0:
                if (!z) {
                    ((C0374g5) this.f3335b).f4360a.mo204h();
                }
                break;
            default:
                super.onBlockedStatusChanged(network, z);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        boolean z = false;
        switch (this.f3334a) {
            case 1:
                ((C0097c8) this.f3335b).m1345w(false);
                break;
            case 2:
                iw2.m4270u().post(new ya0(1, this, z));
                break;
            default:
                super.onLost(network);
                break;
        }
    }
}
