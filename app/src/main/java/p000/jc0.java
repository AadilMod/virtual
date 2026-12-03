package p000;

/* JADX INFO: loaded from: classes.dex */
public final class jc0 implements InterfaceC1113zx {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC1113zx f6119a;

    /* JADX INFO: renamed from: b */
    public final Throwable f6120b;

    public jc0(InterfaceC1113zx interfaceC1113zx, Throwable th) {
        this.f6119a = interfaceC1113zx;
        this.f6120b = th;
    }

    @Override // p000.InterfaceC1113zx
    public final Object fold(Object obj, ju0 ju0Var) {
        return this.f6119a.fold(obj, ju0Var);
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1039xx get(InterfaceC1076yx interfaceC1076yx) {
        return this.f6119a.get(interfaceC1076yx);
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1113zx minusKey(InterfaceC1076yx interfaceC1076yx) {
        return this.f6119a.minusKey(interfaceC1076yx);
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1113zx plus(InterfaceC1113zx interfaceC1113zx) {
        return this.f6119a.plus(interfaceC1113zx);
    }
}
