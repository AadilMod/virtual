package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class j73 extends py0 {

    /* JADX INFO: renamed from: z */
    public final Bundle f6056z;

    public j73(Context context, Looper looper, C0359fr c0359fr, yy0 yy0Var, zy0 zy0Var) {
        super(context, looper, 212, c0359fr, yy0Var, zy0Var, 0);
        this.f6056z = new Bundle();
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
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof z73 ? (z73) iInterfaceQueryLocalInterface : new z73(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", 2);
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: f */
    public final rj0[] mo1505f() {
        return ye3.f14928g;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: g */
    public final Bundle mo2194g() {
        return this.f6056z;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: j */
    public final String mo1506j() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: k */
    public final String mo1507k() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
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
