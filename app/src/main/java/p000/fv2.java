package p000;

/* JADX INFO: loaded from: classes.dex */
public final class fv2 implements InterfaceC1039xx {

    /* JADX INFO: renamed from: a */
    public final fv2 f4233a;

    /* JADX INFO: renamed from: b */
    public final s30 f4234b;

    public fv2(fv2 fv2Var, s30 s30Var) {
        this.f4233a = fv2Var;
        this.f4234b = s30Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m3171a(s30 s30Var) {
        if (this.f4234b == s30Var) {
            C0933v1.m7860g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        fv2 fv2Var = this.f4233a;
        if (fv2Var != null) {
            fv2Var.m3171a(s30Var);
        }
    }

    @Override // p000.InterfaceC1113zx
    public final Object fold(Object obj, ju0 ju0Var) {
        return ju0Var.invoke(obj, this);
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1039xx get(InterfaceC1076yx interfaceC1076yx) {
        return ay0.m755m(this, interfaceC1076yx);
    }

    @Override // p000.InterfaceC1039xx
    public final InterfaceC1076yx getKey() {
        return ae0.f205f;
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1113zx minusKey(InterfaceC1076yx interfaceC1076yx) {
        return ay0.m758y(this, interfaceC1076yx);
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1113zx plus(InterfaceC1113zx interfaceC1113zx) {
        return ay0.m745L(this, interfaceC1113zx);
    }
}
