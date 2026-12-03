package p000;

/* JADX INFO: loaded from: classes.dex */
public final class v11 extends wr0 {

    /* JADX INFO: renamed from: s */
    public final f40 f13082s;

    public v11(f40 f40Var) {
        this.f13082s = f40Var;
    }

    @Override // p000.wr0, p000.f40
    /* JADX INFO: renamed from: g */
    public final do0 mo2966g(s31 s31Var) {
        te1 te1Var = (te1) s31Var.m7176B(v41.f13142e);
        do0 do0VarMo2966g = super.mo2966g(s31Var);
        if (te1Var != null) {
            C0490jc c0490jcMo2325u = do0VarMo2966g.mo2325u();
            if (c0490jcMo2325u.f6118a.get(v41.f13144g) == null) {
                return new u11(do0VarMo2966g, te1Var);
            }
        }
        return do0VarMo2966g;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: y */
    public final void mo2973y(EnumC0254cw enumC0254cw, se1 se1Var) {
        this.f13082s.mo2973y(enumC0254cw, new s11(se1Var, 0));
    }

    @Override // p000.wr0
    /* JADX INFO: renamed from: z0 */
    public final f40 mo5205z0() {
        return this.f13082s;
    }
}
