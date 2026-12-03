package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class q73 extends py0 {

    /* JADX INFO: renamed from: z */
    public final p73 f10796z;

    public q73(Context context, Looper looper, C0359fr c0359fr, p73 p73Var, yy0 yy0Var, zy0 zy0Var) {
        super(context, looper, 68, c0359fr, yy0Var, zy0Var, 0);
        p73Var = p73Var == null ? p73.f10209c : p73Var;
        sy2 sy2Var = new sy2(11, false);
        sy2Var.f12164b = Boolean.FALSE;
        p73 p73Var2 = p73.f10209c;
        p73Var.getClass();
        sy2Var.f12164b = Boolean.valueOf(p73Var.f10210a);
        sy2Var.f12165c = p73Var.f10211b;
        sy2Var.f12165c = k73.m4700a();
        this.f10796z = new p73(sy2Var);
    }

    @Override // p000.AbstractC0679og, p000.InterfaceC0558l6
    /* JADX INFO: renamed from: b */
    public final int mo1503b() {
        return 12800000;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: d */
    public final IInterface mo1504d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof s73 ? (s73) iInterfaceQueryLocalInterface : new s73(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", 2);
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: g */
    public final Bundle mo2194g() {
        p73 p73Var = this.f10796z;
        p73Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", p73Var.f10210a);
        bundle.putString("log_session_id", p73Var.f10211b);
        return bundle;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: j */
    public final String mo1506j() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: k */
    public final String mo1507k() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
