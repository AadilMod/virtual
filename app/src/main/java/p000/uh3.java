package p000;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class uh3 extends py0 {
    @Override // p000.AbstractC0679og, p000.InterfaceC0558l6
    /* JADX INFO: renamed from: b */
    public final int mo1503b() {
        return 261200000;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ IInterface mo1504d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return iInterfaceQueryLocalInterface instanceof yh3 ? (yh3) iInterfaceQueryLocalInterface : new yh3(iBinder);
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: f */
    public final rj0[] mo1505f() {
        return by0.f1488f;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: j */
    public final String mo1506j() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: k */
    public final String mo1507k() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: o */
    public final boolean mo1518o() {
        return true;
    }
}
