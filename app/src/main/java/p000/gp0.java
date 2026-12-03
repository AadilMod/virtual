package p000;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class gp0 extends AtomicInteger implements xq0, lm2 {

    /* JADX INFO: renamed from: b */
    public final ku0 f4629b;

    /* JADX INFO: renamed from: c */
    public final int f4630c;

    /* JADX INFO: renamed from: d */
    public final int f4631d;

    /* JADX INFO: renamed from: e */
    public lm2 f4632e;

    /* JADX INFO: renamed from: f */
    public int f4633f;

    /* JADX INFO: renamed from: m */
    public dh2 f4634m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f4635n;

    /* JADX INFO: renamed from: o */
    public volatile boolean f4636o;

    /* JADX INFO: renamed from: q */
    public volatile boolean f4638q;

    /* JADX INFO: renamed from: r */
    public int f4639r;

    /* JADX INFO: renamed from: a */
    public final jp0 f4628a = new jp0(this);

    /* JADX INFO: renamed from: p */
    public final C0455ic f4637p = new C0455ic();

    public gp0(ku0 ku0Var, int i) {
        this.f4629b = ku0Var;
        this.f4630c = i;
        this.f4631d = i;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        this.f4635n = true;
        mo3448b();
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo3448b();

    /* JADX INFO: renamed from: c */
    public abstract void mo3449c(Throwable th);

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (this.f4639r == 2 || this.f4634m.offer(obj)) {
            mo3448b();
        } else {
            this.f4632e.cancel();
            onError(new IllegalStateException("Queue full?!"));
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7061s(this.f4632e, lm2Var)) {
            this.f4632e = lm2Var;
            if (lm2Var instanceof x22) {
                x22 x22Var = (x22) lm2Var;
                int iMo2989q = x22Var.mo2989q(7);
                if (iMo2989q == 1) {
                    this.f4639r = iMo2989q;
                    this.f4634m = x22Var;
                    this.f4635n = true;
                    mo3451i();
                    mo3448b();
                    return;
                }
                if (iMo2989q == 2) {
                    this.f4639r = iMo2989q;
                    this.f4634m = x22Var;
                    mo3451i();
                    lm2Var.mo2348d(this.f4630c);
                    return;
                }
            }
            this.f4634m = new yi2(this.f4630c);
            mo3451i();
            lm2Var.mo2348d(this.f4630c);
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo3450h(Object obj);

    /* JADX INFO: renamed from: i */
    public abstract void mo3451i();
}
