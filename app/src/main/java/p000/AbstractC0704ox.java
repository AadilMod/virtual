package p000;

/* JADX INFO: renamed from: ox */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0704ox extends AbstractC0422hg {
    private final InterfaceC1113zx _context;
    private transient InterfaceC0659nx intercepted;

    public AbstractC0704ox(InterfaceC0659nx interfaceC0659nx) {
        this(interfaceC0659nx, interfaceC0659nx != null ? interfaceC0659nx.getContext() : null);
    }

    @Override // p000.InterfaceC0659nx
    public InterfaceC1113zx getContext() {
        InterfaceC1113zx interfaceC1113zx = this._context;
        interfaceC1113zx.getClass();
        return interfaceC1113zx;
    }

    public final InterfaceC0659nx intercepted() {
        InterfaceC0659nx interfaceC0659nx = this.intercepted;
        if (interfaceC0659nx != null) {
            return interfaceC0659nx;
        }
        AbstractC0256cy abstractC0256cy = (AbstractC0256cy) getContext().get(vg3.f13363b);
        InterfaceC0659nx fa0Var = abstractC0256cy != null ? new fa0(abstractC0256cy, this) : this;
        this.intercepted = fa0Var;
        return fa0Var;
    }

    @Override // p000.AbstractC0422hg
    public void releaseIntercepted() {
        InterfaceC0659nx interfaceC0659nx = this.intercepted;
        if (interfaceC0659nx != null && interfaceC0659nx != this) {
            InterfaceC1039xx interfaceC1039xx = getContext().get(vg3.f13363b);
            interfaceC1039xx.getClass();
            fa0 fa0Var = (fa0) interfaceC0659nx;
            fa0Var.m3014j();
            C0464im c0464imM3016l = fa0Var.m3016l();
            if (c0464imM3016l != null) {
                c0464imM3016l.m4166n();
            }
        }
        this.intercepted = C0887tt.f12520b;
    }

    public AbstractC0704ox(InterfaceC0659nx interfaceC0659nx, InterfaceC1113zx interfaceC1113zx) {
        super(interfaceC0659nx);
        this._context = interfaceC1113zx;
    }
}
