package p000;

/* JADX INFO: renamed from: t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0857t extends q91 implements InterfaceC0659nx, InterfaceC0440hy {

    /* JADX INFO: renamed from: e */
    public final InterfaceC1113zx f12167e;

    public AbstractC0857t(InterfaceC1113zx interfaceC1113zx, boolean z) {
        super(z);
        m6718z((c91) interfaceC1113zx.get(w11.f13681e));
        this.f12167e = interfaceC1113zx.plus(this);
    }

    @Override // p000.q91
    /* JADX INFO: renamed from: H */
    public final void mo6692H(Object obj) {
        if (!(obj instanceof C0924ut)) {
            mo7401V(obj);
        } else {
            C0924ut c0924ut = (C0924ut) obj;
            mo7400U(c0924ut.f12982a, C0924ut.f12981b.get(c0924ut) == 1);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m7402W(EnumC0549ky enumC0549ky, AbstractC0857t abstractC0857t, ju0 ju0Var) {
        Object objInvoke;
        int iOrdinal = enumC0549ky.ordinal();
        fu2 fu2Var = fu2.f4218a;
        if (iOrdinal == 0) {
            try {
                gf2.m3366x(xx0.m8681j(xx0.m8676d(abstractC0857t, this, ju0Var)), fu2Var);
                return;
            } catch (Throwable th) {
                th = th;
                if (th instanceof ea0) {
                    th = ((ea0) th).f3397a;
                }
                resumeWith(iw2.m4260j(th));
                throw th;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                ju0Var.getClass();
                xx0.m8681j(xx0.m8676d(abstractC0857t, this, ju0Var)).resumeWith(fu2Var);
                return;
            }
            if (iOrdinal != 3) {
                p41.m6402a();
                return;
            }
            try {
                InterfaceC1113zx interfaceC1113zx = this.f12167e;
                Object objM7899x = v41.m7899x(interfaceC1113zx, null);
                try {
                    if (ju0Var instanceof AbstractC0422hg) {
                        lt2.m5162g(2, ju0Var);
                        objInvoke = ju0Var.invoke(abstractC0857t, this);
                    } else {
                        objInvoke = xx0.m8691u(ju0Var, abstractC0857t, this);
                    }
                    v41.m7896s(interfaceC1113zx, objM7899x);
                    if (objInvoke != EnumC0475iy.f5865a) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th2) {
                    v41.m7896s(interfaceC1113zx, objM7899x);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                if (th instanceof ea0) {
                    th = ((ea0) th).f3397a;
                }
                resumeWith(iw2.m4260j(th));
            }
        }
    }

    @Override // p000.InterfaceC0440hy
    /* JADX INFO: renamed from: b */
    public final InterfaceC1113zx mo3907b() {
        return this.f12167e;
    }

    @Override // p000.InterfaceC0659nx
    public final InterfaceC1113zx getContext() {
        return this.f12167e;
    }

    @Override // p000.q91
    /* JADX INFO: renamed from: l */
    public final String mo6707l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // p000.InterfaceC0659nx
    public final void resumeWith(Object obj) {
        Throwable thM3010a = f92.m3010a(obj);
        if (thM3010a != null) {
            obj = new C0924ut(thM3010a, false);
        }
        Object objM6690D = m6690D(obj);
        if (objM6690D == dy0.f3234c) {
            return;
        }
        mo739g(objM6690D);
    }

    @Override // p000.q91
    /* JADX INFO: renamed from: y */
    public final void mo6717y(C0961vt c0961vt) {
        dy0.m2463n(this.f12167e, c0961vt);
    }

    /* JADX INFO: renamed from: V */
    public void mo7401V(Object obj) {
    }

    /* JADX INFO: renamed from: U */
    public void mo7400U(Throwable th, boolean z) {
    }
}
