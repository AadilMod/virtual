package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class vr1 extends AbstractC0894u implements c91 {

    /* JADX INFO: renamed from: b */
    public static final vr1 f13530b = new vr1(w11.f13681e);

    @Override // p000.c91
    public final InterfaceC0919uo attachChild(InterfaceC0993wo interfaceC0993wo) {
        return wr1.f14028a;
    }

    @Override // p000.c91
    public final CancellationException getCancellationException() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p000.c91
    public final qe2 getChildren() {
        return kf0.f6759a;
    }

    @Override // p000.c91
    public final ta0 invokeOnCompletion(vt0 vt0Var) {
        return wr1.f14028a;
    }

    @Override // p000.c91
    public final boolean isActive() {
        return true;
    }

    @Override // p000.c91
    public final Object join(InterfaceC0659nx interfaceC0659nx) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // p000.c91
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // p000.c91
    public final ta0 invokeOnCompletion(boolean z, boolean z2, vt0 vt0Var) {
        return wr1.f14028a;
    }

    @Override // p000.c91
    public final void cancel(CancellationException cancellationException) {
    }
}
