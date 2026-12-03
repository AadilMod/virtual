package p000;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: dm */
/* JADX INFO: loaded from: classes.dex */
public final class C0281dm implements InterfaceC0317em {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3039a;

    /* JADX INFO: renamed from: b */
    public final Object f3040b;

    public /* synthetic */ C0281dm(Object obj, int i) {
        this.f3039a = i;
        this.f3040b = obj;
    }

    @Override // p000.InterfaceC0317em
    /* JADX INFO: renamed from: a */
    public final void mo2281a(Throwable th) {
        int i = this.f3039a;
        Object obj = this.f3040b;
        switch (i) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((f11) obj).invoke(th);
                break;
            default:
                ((ta0) obj).mo1391c();
                break;
        }
    }

    public final String toString() {
        int i = this.f3039a;
        Object obj = this.f3040b;
        switch (i) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + f11.class.getSimpleName() + '@' + f40.m2937l(this) + ']';
            default:
                return "DisposeOnCancel[" + ((ta0) obj) + ']';
        }
    }
}
