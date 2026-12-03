package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class jk3 extends py0 {
    @Override // p000.AbstractC0679og, p000.InterfaceC0558l6
    /* JADX INFO: renamed from: a */
    public final void mo4492a(String str) {
        Log.w("GoogleAuthSvcClientImpl", "GoogleAuthServiceClientImpl disconnected with reason: ".concat(str));
        super.mo4492a(str);
    }

    @Override // p000.AbstractC0679og, p000.InterfaceC0558l6
    /* JADX INFO: renamed from: b */
    public final int mo1503b() {
        return 17895000;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: d */
    public final IInterface mo1504d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.account.data.IGoogleAuthService");
        return iInterfaceQueryLocalInterface instanceof xm3 ? (xm3) iInterfaceQueryLocalInterface : new xm3(iBinder, "com.google.android.gms.auth.account.data.IGoogleAuthService", 5);
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: f */
    public final rj0[] mo1505f() {
        return new rj0[]{xx0.f14619u, xx0.f14618t, xx0.f14617s};
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: j */
    public final String mo1506j() {
        return "com.google.android.gms.auth.account.data.IGoogleAuthService";
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: k */
    public final String mo1507k() {
        return "com.google.android.gms.auth.account.authapi.START";
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: l */
    public final boolean mo1508l() {
        return true;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: o */
    public final boolean mo1518o() {
        return true;
    }
}
