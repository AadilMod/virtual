package p000;

/* JADX INFO: loaded from: classes.dex */
public final class i91 extends g91 {

    /* JADX INFO: renamed from: n */
    public final q91 f5437n;

    /* JADX INFO: renamed from: o */
    public final j91 f5438o;

    /* JADX INFO: renamed from: p */
    public final C0956vo f5439p;

    /* JADX INFO: renamed from: q */
    public final Object f5440q;

    public i91(q91 q91Var, j91 j91Var, C0956vo c0956vo, Object obj) {
        this.f5437n = q91Var;
        this.f5438o = j91Var;
        this.f5439p = c0956vo;
        this.f5440q = obj;
    }

    @Override // p000.g91
    /* JADX INFO: renamed from: q */
    public final boolean mo2239q() {
        return false;
    }

    @Override // p000.g91
    /* JADX INFO: renamed from: r */
    public final void mo2240r(Throwable th) {
        C0956vo c0956vo = this.f5439p;
        C0956vo c0956voM6684F = q91.m6684F(c0956vo);
        q91 q91Var = this.f5437n;
        j91 j91Var = this.f5438o;
        Object obj = this.f5440q;
        if (c0956voM6684F == null || !q91Var.m6702T(j91Var, c0956voM6684F, obj)) {
            j91Var.f6082a.m3691d(new md1(2), 2);
            C0956vo c0956voM6684F2 = q91.m6684F(c0956vo);
            if (c0956voM6684F2 == null || !q91Var.m6702T(j91Var, c0956voM6684F2, obj)) {
                q91Var.mo3302f(q91Var.m6711p(j91Var, obj));
            }
        }
    }
}
