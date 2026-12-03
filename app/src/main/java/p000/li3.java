package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class li3 extends e83 {

    /* JADX INFO: renamed from: g */
    public final IBinder f7281g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC0679og f7282h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li3(AbstractC0679og abstractC0679og, int i, IBinder iBinder, Bundle bundle) {
        super(abstractC0679og, i, bundle);
        this.f7282h = abstractC0679og;
        this.f7281g = iBinder;
    }

    @Override // p000.e83
    /* JADX INFO: renamed from: a */
    public final boolean mo2614a() {
        IBinder iBinder = this.f7281g;
        try {
            do0.m2306i(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC0679og abstractC0679og = this.f7282h;
            if (!abstractC0679og.mo1506j().equals(interfaceDescriptor)) {
                String strMo1506j = abstractC0679og.mo1506j();
                StringBuilder sb = new StringBuilder(strMo1506j.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(strMo1506j);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface iInterfaceMo1504d = abstractC0679og.mo1504d(iBinder);
            if (iInterfaceMo1504d == null || !(abstractC0679og.m5872p(2, 4, iInterfaceMo1504d) || abstractC0679og.m5872p(3, 4, iInterfaceMo1504d))) {
                return false;
            }
            abstractC0679og.f9011t = null;
            s82 s82Var = abstractC0679og.f9005n;
            if (s82Var == null) {
                return true;
            }
            ((yy0) s82Var.f11874a).onConnected(null);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // p000.e83
    /* JADX INFO: renamed from: b */
    public final void mo2615b(C0926uv c0926uv) {
        z42 z42Var = this.f7282h.f9006o;
        if (z42Var != null) {
            ((zy0) z42Var.f15249a).onConnectionFailed(c0926uv);
        }
        System.currentTimeMillis();
    }
}
