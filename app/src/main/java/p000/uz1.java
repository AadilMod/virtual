package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class uz1 extends AbstractC0857t implements InterfaceC0501jn, oe2 {

    /* JADX INFO: renamed from: f */
    public final C0914uj f13062f;

    public uz1(InterfaceC1113zx interfaceC1113zx, C0914uj c0914uj) {
        super(interfaceC1113zx, true);
        this.f13062f = c0914uj;
    }

    @Override // p000.AbstractC0857t
    /* JADX INFO: renamed from: U */
    public final void mo7400U(Throwable th, boolean z) {
        if (this.f13062f.m7745g(th, false) || z) {
            return;
        }
        dy0.m2463n(this.f12167e, th);
    }

    @Override // p000.AbstractC0857t
    /* JADX INFO: renamed from: V */
    public final void mo7401V(Object obj) throws ea0 {
        this.f13062f.m7745g(null, false);
    }

    @Override // p000.oe2
    /* JADX INFO: renamed from: a */
    public final Object mo5856a(InterfaceC0659nx interfaceC0659nx, Object obj) {
        return this.f13062f.mo5856a(interfaceC0659nx, obj);
    }

    @Override // p000.q91, p000.c91
    public final void cancel(CancellationException cancellationException) throws ea0 {
        Object objM6716w = m6716w();
        if (objM6716w instanceof C0924ut) {
            return;
        }
        if ((objM6716w instanceof j91) && ((j91) objM6716w).m4414e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new d91(mo6707l(), null, this);
        }
        mo6705j(cancellationException);
    }

    @Override // p000.oe2
    /* JADX INFO: renamed from: d */
    public final Object mo5857d(Object obj) {
        throw null;
    }

    @Override // p000.q91
    /* JADX INFO: renamed from: j */
    public final void mo6705j(CancellationException cancellationException) throws ea0 {
        CancellationException cancellationExceptionM6686P = q91.m6686P(this, cancellationException);
        this.f13062f.m7745g(cancellationExceptionM6686P, true);
        m6704i(cancellationExceptionM6686P);
    }
}
