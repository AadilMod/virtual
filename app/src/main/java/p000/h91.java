package p000;

/* JADX INFO: loaded from: classes.dex */
public final class h91 extends C0464im {

    /* JADX INFO: renamed from: q */
    public final q91 f4881q;

    public h91(InterfaceC0659nx interfaceC0659nx, q91 q91Var) {
        super(1, interfaceC0659nx);
        this.f4881q = q91Var;
    }

    @Override // p000.C0464im
    /* JADX INFO: renamed from: p */
    public final Throwable mo3646p(q91 q91Var) {
        Throwable thM4413d;
        Object objM6716w = this.f4881q.m6716w();
        if (!(objM6716w instanceof j91) || (thM4413d = ((j91) objM6716w).m4413d()) == null) {
            return objM6716w instanceof C0924ut ? ((C0924ut) objM6716w).f12982a : q91Var.getCancellationException();
        }
        return thM4413d;
    }

    @Override // p000.C0464im
    /* JADX INFO: renamed from: y */
    public final String mo3647y() {
        return "AwaitContinuation";
    }
}
