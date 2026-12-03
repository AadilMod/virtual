package p000;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class et1 extends AtomicInteger implements ra0, jt1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0700ot f3666a;

    /* JADX INFO: renamed from: c */
    public final c42 f3668c;

    /* JADX INFO: renamed from: e */
    public ra0 f3670e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f3671f;

    /* JADX INFO: renamed from: b */
    public final C0455ic f3667b = new C0455ic();

    /* JADX INFO: renamed from: d */
    public final C0962vu f3669d = new C0962vu(0);

    public et1(InterfaceC0700ot interfaceC0700ot, c42 c42Var) {
        this.f3666a = interfaceC0700ot;
        this.f3668c = c42Var;
        lazySet(1);
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: a */
    public final void mo722a() {
        if (decrementAndGet() == 0) {
            C0455ic c0455ic = this.f3667b;
            c0455ic.getClass();
            Throwable thM4781b = kh0.m4781b(c0455ic);
            InterfaceC0700ot interfaceC0700ot = this.f3666a;
            if (thM4781b != null) {
                interfaceC0700ot.onError(thM4781b);
            } else {
                interfaceC0700ot.mo1327a();
            }
        }
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: b */
    public final void mo723b(ra0 ra0Var) {
        if (ua0.m7669t(this.f3670e, ra0Var)) {
            this.f3670e = ra0Var;
            this.f3666a.mo1328b(this);
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        this.f3671f = true;
        this.f3670e.mo724c();
        this.f3669d.mo724c();
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: e */
    public final void mo725e(Object obj) {
        try {
            AbstractC0398gt abstractC0398gt = (AbstractC0398gt) this.f3668c.apply(obj);
            getAndIncrement();
            zj1 zj1Var = new zj1(this, 2);
            if (this.f3671f || !this.f3669d.m8040a(zj1Var)) {
                return;
            }
            abstractC0398gt.m3516c(zj1Var);
        } catch (Throwable th) {
            lt2.m5156N(th);
            this.f3670e.mo724c();
            onError(th);
        }
    }

    @Override // p000.jt1
    public final void onError(Throwable th) {
        C0455ic c0455ic = this.f3667b;
        c0455ic.getClass();
        if (!kh0.m4780a(c0455ic, th)) {
            AbstractC0694on.m6246n(th);
            return;
        }
        mo724c();
        if (getAndSet(0) > 0) {
            this.f3666a.onError(kh0.m4781b(c0455ic));
        }
    }
}
