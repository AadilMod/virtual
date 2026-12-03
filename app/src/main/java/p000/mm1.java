package p000;

/* JADX INFO: loaded from: classes.dex */
public final class mm1 implements od2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0820s0 f7921a;

    /* JADX INFO: renamed from: b */
    public final mu2 f7922b;

    /* JADX INFO: renamed from: c */
    public final si0 f7923c;

    public mm1(mu2 mu2Var, si0 si0Var, AbstractC0820s0 abstractC0820s0) {
        this.f7922b = mu2Var;
        si0Var.getClass();
        this.f7923c = si0Var;
        this.f7921a = abstractC0820s0;
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: a */
    public final void mo4819a(Object obj, Object obj2) {
        sd2.m7248k(this.f7922b, obj, obj2);
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: b */
    public final void mo4820b(Object obj) {
        this.f7922b.getClass();
        lu2 lu2Var = ((lw0) obj).unknownFields;
        if (lu2Var.f7466e) {
            lu2Var.f7466e = false;
        }
        this.f7923c.getClass();
        li2.m5077r(obj);
        throw null;
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: c */
    public final boolean mo4821c(Object obj) {
        this.f7923c.getClass();
        li2.m5077r(obj);
        throw null;
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: d */
    public final lw0 mo4822d() {
        AbstractC0820s0 abstractC0820s0 = this.f7921a;
        return abstractC0820s0 instanceof lw0 ? ((lw0) abstractC0820s0).m5197i() : ((hw0) ((lw0) abstractC0820s0).mo2870c(5)).m3902b();
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: e */
    public final int mo4823e(lw0 lw0Var) {
        this.f7922b.getClass();
        return lw0Var.unknownFields.hashCode();
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: f */
    public final void mo4824f(Object obj, C0250cs c0250cs, ri0 ri0Var) {
        this.f7922b.getClass();
        mu2.m5470a(obj);
        this.f7923c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: g */
    public final int mo4825g(lw0 lw0Var) {
        this.f7922b.getClass();
        lu2 lu2Var = lw0Var.unknownFields;
        int i = lu2Var.f7465d;
        if (i != -1) {
            return i;
        }
        int iM3472f = 0;
        for (int i2 = 0; i2 < lu2Var.f7462a; i2++) {
            int i3 = lu2Var.f7463b[i2] >>> 3;
            iM3472f += C0397gs.m3472f(3, (C0022al) lu2Var.f7464c[i2]) + C0397gs.m3475i(i3) + C0397gs.m3474h(2) + (C0397gs.m3474h(1) * 2);
        }
        lu2Var.f7465d = iM3472f;
        return iM3472f;
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: h */
    public final boolean mo4826h(lw0 lw0Var, lw0 lw0Var2) {
        this.f7922b.getClass();
        return lw0Var.unknownFields.equals(lw0Var2.unknownFields);
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: i */
    public final void mo4827i(Object obj, my0 my0Var) {
        this.f7923c.getClass();
        li2.m5077r(obj);
        throw null;
    }
}
