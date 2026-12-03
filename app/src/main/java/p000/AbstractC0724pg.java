package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: renamed from: pg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0724pg extends BasePendingResult implements InterfaceC0762qg {
    /* JADX INFO: renamed from: f */
    public abstract void mo1502f(InterfaceC0558l6 interfaceC0558l6);

    /* JADX INFO: renamed from: g */
    public final void m6475g(Status status) {
        do0.m2301d("Failed result must not be success", !status.m1513c());
        m1517e(mo1501b(status));
    }
}
