package p000;

/* JADX INFO: loaded from: classes.dex */
public final class a81 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public int f102a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ju0 f103b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC0659nx f104c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a81(InterfaceC0659nx interfaceC0659nx, InterfaceC1113zx interfaceC1113zx, ju0 ju0Var, InterfaceC0659nx interfaceC0659nx2) {
        super(interfaceC0659nx, interfaceC1113zx);
        this.f103b = ju0Var;
        this.f104c = interfaceC0659nx2;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        int i = this.f102a;
        if (i != 0) {
            if (i != 1) {
                C0933v1.m7860g("This coroutine had already completed");
                return null;
            }
            this.f102a = 2;
            iw2.m4236H(obj);
            return obj;
        }
        this.f102a = 1;
        iw2.m4236H(obj);
        ju0 ju0Var = this.f103b;
        ju0Var.getClass();
        lt2.m5162g(2, ju0Var);
        return ju0Var.invoke(this.f104c, this);
    }
}
