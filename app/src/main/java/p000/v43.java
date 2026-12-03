package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v43 extends j53 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ IBinder f13159m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ x43 f13160n;

    public v43(x43 x43Var, IBinder iBinder) {
        this.f13160n = x43Var;
        this.f13159m = iBinder;
    }

    @Override // p000.j53
    /* JADX INFO: renamed from: b */
    public final void mo1656b() {
        y43 y43Var = this.f13160n.f14241a;
        y43Var.f14729n = (IInterface) y43Var.f14724i.mo1654a(this.f13159m);
        i53 i53Var = y43Var.f14717b;
        int i = 0;
        i53Var.m3976b("linkToDeath", new Object[0]);
        try {
            y43Var.f14729n.asBinder().linkToDeath(y43Var.f14726k, 0);
        } catch (RemoteException e) {
            i53Var.m3975a(e, "linkToDeath failed", new Object[0]);
        }
        y43Var.f14722g = false;
        ArrayList arrayList = y43Var.f14719d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        y43Var.f14719d.clear();
    }
}
