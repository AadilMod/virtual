package p000;

/* JADX INFO: loaded from: classes.dex */
public final class lm1 implements nd2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0783r0 f7343a;

    /* JADX INFO: renamed from: b */
    public final vg3 f7344b;

    public lm1(vg3 vg3Var, AbstractC0783r0 abstractC0783r0) {
        this.f7344b = vg3Var;
        this.f7343a = abstractC0783r0;
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: a */
    public final void mo4520a(Object obj, Object obj2) {
        rd2.m6963k(this.f7344b, obj, obj2);
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: b */
    public final void mo4521b(Object obj) {
        this.f7344b.getClass();
        ku2 ku2Var = ((kw0) obj).unknownFields;
        if (ku2Var.f6961e) {
            ku2Var.f6961e = false;
        }
        li2.m5077r(obj);
        throw null;
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: c */
    public final boolean mo4522c(Object obj) {
        li2.m5077r(obj);
        throw null;
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: d */
    public final kw0 mo4523d() {
        AbstractC0783r0 abstractC0783r0 = this.f7343a;
        return abstractC0783r0 instanceof kw0 ? ((kw0) abstractC0783r0).m4889n() : ((gw0) ((kw0) abstractC0783r0).mo5h(5)).m3526c();
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: e */
    public final int mo4524e(kw0 kw0Var) {
        this.f7344b.getClass();
        return kw0Var.unknownFields.hashCode();
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: f */
    public final void mo4525f(Object obj, C0250cs c0250cs, qi0 qi0Var) {
        this.f7344b.getClass();
        vg3.m7985t(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: g */
    public final int mo4526g(kw0 kw0Var) {
        this.f7344b.getClass();
        ku2 ku2Var = kw0Var.unknownFields;
        int i = ku2Var.f6960d;
        if (i != -1) {
            return i;
        }
        int iM5858c = 0;
        for (int i2 = 0; i2 < ku2Var.f6957a; i2++) {
            int i3 = ku2Var.f6958b[i2] >>> 3;
            iM5858c += oe3.m5858c(3, (AbstractC0074bl) ku2Var.f6959c[i2]) + oe3.m5862g(i3) + oe3.m5861f(2) + (oe3.m5861f(1) * 2);
        }
        ku2Var.f6960d = iM5858c;
        return iM5858c;
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: h */
    public final void mo4527h(Object obj, byte[] bArr, int i, int i2, C0379ga c0379ga) {
        kw0 kw0Var = (kw0) obj;
        if (kw0Var.unknownFields == ku2.f6956f) {
            kw0Var.unknownFields = ku2.m4872c();
        }
        throw li2.m5064e(obj);
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: i */
    public final void mo4528i(Object obj, C0777qv c0777qv) {
        li2.m5077r(obj);
        throw null;
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: j */
    public final boolean mo4529j(kw0 kw0Var, kw0 kw0Var2) {
        this.f7344b.getClass();
        return kw0Var.unknownFields.equals(kw0Var2.unknownFields);
    }
}
