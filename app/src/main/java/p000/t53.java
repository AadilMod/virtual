package p000;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class t53 extends py0 {
    @Override // p000.AbstractC0679og, p000.InterfaceC0558l6
    /* JADX INFO: renamed from: b */
    public final int mo1503b() {
        return 253600000;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: d */
    public final IInterface mo1504d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        return iInterfaceQueryLocalInterface instanceof s63 ? (s63) iInterfaceQueryLocalInterface : new s63(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService", 1);
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: f */
    public final rj0[] mo1505f() {
        return r43.f11364e;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: j */
    public final String mo1506j() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: k */
    public final String mo1507k() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: l */
    public final boolean mo1508l() {
        return true;
    }
}
