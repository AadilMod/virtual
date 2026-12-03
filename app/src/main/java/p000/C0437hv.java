package p000;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: hv */
/* JADX INFO: loaded from: classes.dex */
public final class C0437hv extends ad2 {

    /* JADX INFO: renamed from: a */
    public final C0962vu f5233a;

    /* JADX INFO: renamed from: b */
    public final C0962vu f5234b;

    /* JADX INFO: renamed from: c */
    public final C0962vu f5235c;

    /* JADX INFO: renamed from: d */
    public final C0509jv f5236d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f5237e;

    public C0437hv(C0509jv c0509jv) {
        this.f5236d = c0509jv;
        C0962vu c0962vu = new C0962vu(1);
        this.f5233a = c0962vu;
        C0962vu c0962vu2 = new C0962vu(0);
        this.f5234b = c0962vu2;
        C0962vu c0962vu3 = new C0962vu(1);
        this.f5235c = c0962vu3;
        c0962vu3.m8040a(c0962vu);
        c0962vu3.m8040a(c0962vu2);
    }

    @Override // p000.ad2
    /* JADX INFO: renamed from: a */
    public final ra0 mo148a(Runnable runnable, TimeUnit timeUnit) {
        if (this.f5237e) {
            return ff0.f3909a;
        }
        return this.f5236d.m4855d(runnable, TimeUnit.NANOSECONDS, this.f5234b);
    }

    @Override // p000.ad2
    /* JADX INFO: renamed from: b */
    public final void mo149b(mq0 mq0Var) {
        if (this.f5237e) {
            return;
        }
        this.f5236d.m4855d(mq0Var, TimeUnit.MILLISECONDS, this.f5233a);
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        if (this.f5237e) {
            return;
        }
        this.f5237e = true;
        this.f5235c.mo724c();
    }
}
