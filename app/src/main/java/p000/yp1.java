package p000;

/* JADX INFO: loaded from: classes.dex */
public final class yp1 extends AbstractC0256cy implements i60 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ i60 f15073c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0256cy f15074d;

    /* JADX INFO: renamed from: e */
    public final String f15075e;

    /* JADX WARN: Multi-variable type inference failed */
    public yp1(AbstractC0256cy abstractC0256cy, String str) {
        i60 i60Var = abstractC0256cy instanceof i60 ? (i60) abstractC0256cy : null;
        this.f15073c = i60Var == null ? t40.f12233a : i60Var;
        this.f15074d = abstractC0256cy;
        this.f15075e = str;
    }

    @Override // p000.i60
    /* JADX INFO: renamed from: f */
    public final ta0 mo2718f(long j, ar2 ar2Var, InterfaceC1113zx interfaceC1113zx) {
        return this.f15073c.mo2718f(j, ar2Var, interfaceC1113zx);
    }

    @Override // p000.i60
    /* JADX INFO: renamed from: g */
    public final void mo2719g(long j, C0464im c0464im) {
        this.f15073c.mo2719g(j, c0464im);
    }

    @Override // p000.AbstractC0256cy
    public final String toString() {
        return this.f15075e;
    }

    @Override // p000.AbstractC0256cy
    /* JADX INFO: renamed from: w */
    public final void mo1306w(InterfaceC1113zx interfaceC1113zx, Runnable runnable) {
        this.f15074d.mo1306w(interfaceC1113zx, runnable);
    }

    @Override // p000.AbstractC0256cy
    /* JADX INFO: renamed from: x */
    public final boolean mo2058x(InterfaceC1113zx interfaceC1113zx) {
        return this.f15074d.mo2058x(interfaceC1113zx);
    }
}
