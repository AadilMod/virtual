package p000;

/* JADX INFO: loaded from: classes.dex */
public class td2 extends AbstractC0857t implements InterfaceC0512jy {

    /* JADX INFO: renamed from: f */
    public final InterfaceC0659nx f12353f;

    public td2(InterfaceC0659nx interfaceC0659nx, InterfaceC1113zx interfaceC1113zx) {
        super(interfaceC1113zx, true);
        this.f12353f = interfaceC0659nx;
    }

    @Override // p000.q91
    /* JADX INFO: renamed from: B */
    public final boolean mo6688B() {
        return true;
    }

    @Override // p000.q91
    /* JADX INFO: renamed from: f */
    public void mo3302f(Object obj) throws ea0 {
        gf2.m3366x(xx0.m8681j(this.f12353f), do0.m2318z(obj));
    }

    @Override // p000.q91
    /* JADX INFO: renamed from: g */
    public void mo739g(Object obj) {
        this.f12353f.resumeWith(do0.m2318z(obj));
    }

    @Override // p000.InterfaceC0512jy
    public final InterfaceC0512jy getCallerFrame() {
        InterfaceC0659nx interfaceC0659nx = this.f12353f;
        if (interfaceC0659nx instanceof InterfaceC0512jy) {
            return (InterfaceC0512jy) interfaceC0659nx;
        }
        return null;
    }

    /* JADX INFO: renamed from: X */
    public void mo735X() {
    }
}
