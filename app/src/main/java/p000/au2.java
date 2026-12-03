package p000;

/* JADX INFO: loaded from: classes.dex */
public final class au2 extends td2 {

    /* JADX INFO: renamed from: m */
    public final ThreadLocal f1017m;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public au2(InterfaceC0659nx interfaceC0659nx, InterfaceC1113zx interfaceC1113zx) {
        bu2 bu2Var = bu2.f1454a;
        super(interfaceC0659nx, interfaceC1113zx.get(bu2Var) == null ? interfaceC1113zx.plus(bu2Var) : interfaceC1113zx);
        this.f1017m = new ThreadLocal();
        if (interfaceC0659nx.getContext().get(vg3.f13363b) instanceof AbstractC0256cy) {
            return;
        }
        Object objM7899x = v41.m7899x(interfaceC1113zx, null);
        v41.m7896s(interfaceC1113zx, objM7899x);
        m738a0(interfaceC1113zx, objM7899x);
    }

    @Override // p000.td2
    /* JADX INFO: renamed from: X */
    public final void mo735X() {
        m737Z();
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m736Y() {
        boolean z = this.threadLocalIsSet && this.f1017m.get() == null;
        this.f1017m.remove();
        return !z;
    }

    /* JADX INFO: renamed from: Z */
    public final void m737Z() {
        if (this.threadLocalIsSet) {
            wv1 wv1Var = (wv1) this.f1017m.get();
            if (wv1Var != null) {
                v41.m7896s((InterfaceC1113zx) wv1Var.f14111a, wv1Var.f14112b);
            }
            this.f1017m.remove();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m738a0(InterfaceC1113zx interfaceC1113zx, Object obj) {
        this.threadLocalIsSet = true;
        this.f1017m.set(new wv1(interfaceC1113zx, obj));
    }

    @Override // p000.td2, p000.q91
    /* JADX INFO: renamed from: g */
    public final void mo739g(Object obj) {
        m737Z();
        Object objM2318z = do0.m2318z(obj);
        InterfaceC0659nx interfaceC0659nx = this.f12353f;
        InterfaceC1113zx context = interfaceC0659nx.getContext();
        Object objM7899x = v41.m7899x(context, null);
        au2 au2VarM1232G = objM7899x != v41.f13146i ? by0.m1232G(interfaceC0659nx, context, objM7899x) : null;
        try {
            interfaceC0659nx.resumeWith(objM2318z);
        } finally {
            if (au2VarM1232G == null || au2VarM1232G.m736Y()) {
                v41.m7896s(context, objM7899x);
            }
        }
    }
}
