package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class c92 extends AbstractC0422hg {
    public c92(InterfaceC0659nx interfaceC0659nx) {
        super(interfaceC0659nx);
        if (interfaceC0659nx == null || interfaceC0659nx.getContext() == ef0.f3479a) {
            return;
        }
        pt1.m6581o("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // p000.InterfaceC0659nx
    public final InterfaceC1113zx getContext() {
        return ef0.f3479a;
    }
}
