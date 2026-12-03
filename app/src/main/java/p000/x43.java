package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public final class x43 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ y43 f14241a;

    public /* synthetic */ x43(y43 y43Var) {
        this.f14241a = y43Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        y43 y43Var = this.f14241a;
        y43Var.f14717b.m3976b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        y43Var.m8735a().post(new v43(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        y43 y43Var = this.f14241a;
        y43Var.f14717b.m3976b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        y43Var.m8735a().post(new w43(this, 0));
    }
}
