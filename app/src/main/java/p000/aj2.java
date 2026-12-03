package p000;

/* JADX INFO: loaded from: classes.dex */
public final class aj2 implements InterfaceC0659nx, InterfaceC0512jy {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0659nx f291a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1113zx f292b;

    public aj2(InterfaceC0659nx interfaceC0659nx, InterfaceC1113zx interfaceC1113zx) {
        this.f291a = interfaceC0659nx;
        this.f292b = interfaceC1113zx;
    }

    @Override // p000.InterfaceC0512jy
    public final InterfaceC0512jy getCallerFrame() {
        InterfaceC0659nx interfaceC0659nx = this.f291a;
        if (interfaceC0659nx instanceof InterfaceC0512jy) {
            return (InterfaceC0512jy) interfaceC0659nx;
        }
        return null;
    }

    @Override // p000.InterfaceC0659nx
    public final InterfaceC1113zx getContext() {
        return this.f292b;
    }

    @Override // p000.InterfaceC0659nx
    public final void resumeWith(Object obj) {
        this.f291a.resumeWith(obj);
    }
}
