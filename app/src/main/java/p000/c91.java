package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public interface c91 extends InterfaceC1039xx {
    InterfaceC0919uo attachChild(InterfaceC0993wo interfaceC0993wo);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    qe2 getChildren();

    ta0 invokeOnCompletion(vt0 vt0Var);

    ta0 invokeOnCompletion(boolean z, boolean z2, vt0 vt0Var);

    boolean isActive();

    Object join(InterfaceC0659nx interfaceC0659nx);

    boolean start();
}
