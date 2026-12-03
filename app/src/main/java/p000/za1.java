package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class za1 extends AtomicReference implements xq0, lm2, ra0 {

    /* JADX INFO: renamed from: a */
    public final C1084z4 f15354a;

    /* JADX INFO: renamed from: b */
    public final vg3 f15355b;

    /* JADX INFO: renamed from: c */
    public final ae0 f15356c;

    /* JADX INFO: renamed from: d */
    public final kq0 f15357d;

    public za1(C1084z4 c1084z4) {
        vg3 vg3Var = xx0.f14613o;
        ae0 ae0Var = xx0.f14611m;
        this.f15354a = c1084z4;
        this.f15355b = vg3Var;
        this.f15356c = ae0Var;
        this.f15357d = kq0.f6903a;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        Object obj = get();
        rm2 rm2Var = rm2.f11600a;
        if (obj != rm2Var) {
            lazySet(rm2Var);
            try {
                this.f15356c.getClass();
            } catch (Throwable th) {
                lt2.m5156N(th);
                AbstractC0694on.m6246n(th);
            }
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        rm2.m7058a(this);
    }

    @Override // p000.lm2
    public final void cancel() {
        rm2.m7058a(this);
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        ((lm2) get()).mo2348d(j);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (get() == rm2.f11600a) {
            return;
        }
        try {
            this.f15354a.accept(obj);
        } catch (Throwable th) {
            lt2.m5156N(th);
            ((lm2) get()).cancel();
            onError(th);
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7059c(this, lm2Var)) {
            try {
                this.f15357d.accept(this);
            } catch (Throwable th) {
                lt2.m5156N(th);
                lm2Var.cancel();
                onError(th);
            }
        }
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        Object obj = get();
        rm2 rm2Var = rm2.f11600a;
        if (obj == rm2Var) {
            AbstractC0694on.m6246n(th);
            return;
        }
        lazySet(rm2Var);
        try {
            this.f15355b.accept(th);
        } catch (Throwable th2) {
            lt2.m5156N(th2);
            AbstractC0694on.m6246n(new C1036xu(th, th2));
        }
    }
}
