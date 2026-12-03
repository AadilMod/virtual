package p000;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: renamed from: ac */
/* JADX INFO: loaded from: classes.dex */
public final class C0013ac implements rh2 {

    /* JADX INFO: renamed from: c */
    public final ze2 f162c;

    /* JADX INFO: renamed from: d */
    public final wt1 f163d;

    /* JADX INFO: renamed from: e */
    public final int f164e;

    /* JADX INFO: renamed from: o */
    public C0271dc f168o;

    /* JADX INFO: renamed from: p */
    public Socket f169p;

    /* JADX INFO: renamed from: q */
    public boolean f170q;

    /* JADX INFO: renamed from: r */
    public int f171r;

    /* JADX INFO: renamed from: s */
    public int f172s;

    /* JADX INFO: renamed from: a */
    public final Object f160a = new Object();

    /* JADX INFO: renamed from: b */
    public final C0802rj f161b = new C0802rj();

    /* JADX INFO: renamed from: f */
    public boolean f165f = false;

    /* JADX INFO: renamed from: m */
    public boolean f166m = false;

    /* JADX INFO: renamed from: n */
    public boolean f167n = false;

    public C0013ac(ze2 ze2Var, wt1 wt1Var) {
        wx0.m8388l(ze2Var, "executor");
        this.f162c = ze2Var;
        this.f163d = wt1Var;
        this.f164e = 10000;
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: a */
    public final yq2 mo140a() {
        return yq2.f15087d;
    }

    @Override // p000.rh2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f167n) {
            return;
        }
        this.f167n = true;
        this.f162c.execute(new RunnableC0479j1(this, 2));
    }

    /* JADX INFO: renamed from: f */
    public final void m141f(C0271dc c0271dc, Socket socket) {
        wx0.m8393q("AsyncSink's becomeConnected should only be called once.", this.f168o == null);
        this.f168o = c0271dc;
        wx0.m8388l(socket, "socket");
        this.f169p = socket;
    }

    @Override // p000.rh2, java.io.Flushable
    public final void flush() throws IOException {
        if (this.f167n) {
            qm0.m6795e("closed");
            return;
        }
        pw1.m6598c();
        try {
            synchronized (this.f160a) {
                if (this.f166m) {
                    pw1.f10539a.getClass();
                    return;
                }
                this.f166m = true;
                this.f162c.execute(new C1017xb(this, 1));
                pw1.f10539a.getClass();
            }
        } catch (Throwable th) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: m */
    public final void mo142m(long j, C0802rj c0802rj) throws IOException {
        if (this.f167n) {
            qm0.m6795e("closed");
            return;
        }
        pw1.m6598c();
        try {
            synchronized (this.f160a) {
                try {
                    this.f161b.mo142m(j, c0802rj);
                    int i = this.f172s + this.f171r;
                    this.f172s = i;
                    this.f171r = 0;
                    boolean z = true;
                    if (this.f170q || i <= this.f164e) {
                        if (!this.f165f && !this.f166m && this.f161b.m7031g() > 0) {
                            this.f165f = true;
                            z = false;
                        }
                        pw1.f10539a.getClass();
                        return;
                    }
                    this.f170q = true;
                    if (!z) {
                        this.f162c.execute(new C1017xb(this, 0));
                        pw1.f10539a.getClass();
                    } else {
                        try {
                            this.f169p.close();
                        } catch (IOException e) {
                            this.f163d.m8340o(e);
                        }
                        pw1.f10539a.getClass();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
