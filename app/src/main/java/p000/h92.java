package p000;

/* JADX INFO: loaded from: classes.dex */
public final class h92 extends g91 {

    /* JADX INFO: renamed from: n */
    public final h91 f4882n;

    public h92(h91 h91Var) {
        this.f4882n = h91Var;
    }

    @Override // p000.g91
    /* JADX INFO: renamed from: q */
    public final boolean mo2239q() {
        return false;
    }

    @Override // p000.g91
    /* JADX INFO: renamed from: r */
    public final void mo2240r(Throwable th) throws ea0 {
        Object objM6716w = m3292p().m6716w();
        boolean z = objM6716w instanceof C0924ut;
        h91 h91Var = this.f4882n;
        if (z) {
            h91Var.resumeWith(iw2.m4260j(((C0924ut) objM6716w).f12982a));
        } else {
            h91Var.resumeWith(dy0.m2472y(objM6716w));
        }
    }
}
