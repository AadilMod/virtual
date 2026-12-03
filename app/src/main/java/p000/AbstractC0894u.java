package p000;

/* JADX INFO: renamed from: u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0894u implements InterfaceC1039xx {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1076yx f12589a;

    public AbstractC0894u(InterfaceC1076yx interfaceC1076yx) {
        this.f12589a = interfaceC1076yx;
    }

    @Override // p000.InterfaceC1113zx
    public final Object fold(Object obj, ju0 ju0Var) {
        return ju0Var.invoke(obj, this);
    }

    @Override // p000.InterfaceC1113zx
    public /* bridge */ InterfaceC1039xx get(InterfaceC1076yx interfaceC1076yx) {
        return ay0.m755m(this, interfaceC1076yx);
    }

    @Override // p000.InterfaceC1039xx
    public final InterfaceC1076yx getKey() {
        return this.f12589a;
    }

    @Override // p000.InterfaceC1113zx
    public /* bridge */ InterfaceC1113zx minusKey(InterfaceC1076yx interfaceC1076yx) {
        return ay0.m758y(this, interfaceC1076yx);
    }

    @Override // p000.InterfaceC1113zx
    public final /* bridge */ InterfaceC1113zx plus(InterfaceC1113zx interfaceC1113zx) {
        return ay0.m745L(this, interfaceC1113zx);
    }
}
