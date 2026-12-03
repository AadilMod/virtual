package p000;

/* JADX INFO: loaded from: classes.dex */
public final class rp1 implements InterfaceC0391gm, b13 {

    /* JADX INFO: renamed from: a */
    public final C0464im f11630a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ sp1 f11631b;

    public rp1(sp1 sp1Var, C0464im c0464im) {
        this.f11631b = sp1Var;
        this.f11630a = c0464im;
    }

    @Override // p000.b13
    /* JADX INFO: renamed from: a */
    public final void mo845a(ee2 ee2Var, int i) {
        this.f11630a.mo845a(ee2Var, i);
    }

    @Override // p000.InterfaceC0391gm
    /* JADX INFO: renamed from: c */
    public final ji3 mo3423c(Object obj, lu0 lu0Var) {
        sp1 sp1Var = this.f11631b;
        C0428hm c0428hm = new C0428hm(sp1Var, this);
        ji3 ji3VarM4161F = this.f11630a.m4161F((fu2) obj, c0428hm);
        if (ji3VarM4161F != null) {
            sp1.f12087i.set(sp1Var, null);
        }
        return ji3VarM4161F;
    }

    @Override // p000.InterfaceC0391gm
    /* JADX INFO: renamed from: e */
    public final void mo3424e(Object obj) throws ea0 {
        this.f11630a.mo3424e(obj);
    }

    @Override // p000.InterfaceC0659nx
    public final InterfaceC1113zx getContext() {
        return this.f11630a.f5664e;
    }

    @Override // p000.InterfaceC0659nx
    public final void resumeWith(Object obj) throws ea0 {
        this.f11630a.resumeWith(obj);
    }
}
