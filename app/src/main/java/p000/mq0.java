package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public abstract class mq0 extends AbstractC0606mh implements xq0, Runnable {

    /* JADX INFO: renamed from: a */
    public final ad2 f7971a;

    /* JADX INFO: renamed from: b */
    public final int f7972b;

    /* JADX INFO: renamed from: c */
    public final int f7973c;

    /* JADX INFO: renamed from: d */
    public final AtomicLong f7974d = new AtomicLong();

    /* JADX INFO: renamed from: e */
    public lm2 f7975e;

    /* JADX INFO: renamed from: f */
    public dh2 f7976f;

    /* JADX INFO: renamed from: m */
    public volatile boolean f7977m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f7978n;

    /* JADX INFO: renamed from: o */
    public Throwable f7979o;

    /* JADX INFO: renamed from: p */
    public int f7980p;

    /* JADX INFO: renamed from: q */
    public long f7981q;

    /* JADX INFO: renamed from: r */
    public boolean f7982r;

    public mq0(ad2 ad2Var, int i) {
        this.f7971a = ad2Var;
        this.f7972b = i;
        this.f7973c = i - (i >> 2);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        if (this.f7978n) {
            return;
        }
        this.f7978n = true;
        m5414k();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5410c(boolean z, boolean z2, xq0 xq0Var) {
        if (this.f7977m) {
            clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.f7979o;
        if (th != null) {
            this.f7977m = true;
            clear();
            xq0Var.onError(th);
            this.f7971a.mo724c();
            return true;
        }
        if (!z2) {
            return false;
        }
        this.f7977m = true;
        xq0Var.mo1794a();
        this.f7971a.mo724c();
        return true;
    }

    @Override // p000.lm2
    public final void cancel() {
        if (this.f7977m) {
            return;
        }
        this.f7977m = true;
        this.f7975e.cancel();
        this.f7971a.mo724c();
        if (this.f7982r || getAndIncrement() != 0) {
            return;
        }
        this.f7976f.clear();
    }

    @Override // p000.dh2
    public final void clear() {
        this.f7976f.clear();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (rm2.m7060q(j)) {
            f40.m2921b(this.f7974d, j);
            m5414k();
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (this.f7978n) {
            return;
        }
        if (this.f7980p == 2) {
            m5414k();
            return;
        }
        if (!this.f7976f.offer(obj)) {
            this.f7975e.cancel();
            this.f7979o = new xn1("Queue is full?!");
            this.f7978n = true;
        }
        m5414k();
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo5411h();

    /* JADX INFO: renamed from: i */
    public abstract void mo5412i();

    @Override // p000.dh2
    public final boolean isEmpty() {
        return this.f7976f.isEmpty();
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo5413j();

    /* JADX INFO: renamed from: k */
    public final void m5414k() {
        if (getAndIncrement() != 0) {
            return;
        }
        this.f7971a.mo149b(this);
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        if (this.f7978n) {
            AbstractC0694on.m6246n(th);
            return;
        }
        this.f7979o = th;
        this.f7978n = true;
        m5414k();
    }

    @Override // p000.w22
    /* JADX INFO: renamed from: q */
    public final int mo2989q(int i) {
        this.f7982r = true;
        return 2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7982r) {
            mo5412i();
        } else if (this.f7980p == 1) {
            mo5413j();
        } else {
            mo5411h();
        }
    }
}
