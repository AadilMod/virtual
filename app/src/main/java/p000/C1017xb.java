package p000;

/* JADX INFO: renamed from: xb */
/* JADX INFO: loaded from: classes.dex */
public final class C1017xb extends AbstractRunnableC1091zb {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f14315c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0013ac f14316d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1017xb(C0013ac c0013ac, int i) {
        super(c0013ac, 0);
        this.f14315c = i;
        switch (i) {
            case 1:
                this.f14316d = c0013ac;
                super(c0013ac, 0);
                pw1.m6597b();
                break;
            default:
                this.f14316d = c0013ac;
                pw1.m6597b();
                break;
        }
    }

    @Override // p000.AbstractRunnableC1091zb
    /* JADX INFO: renamed from: a */
    public final void mo8524a() {
        C0013ac c0013ac;
        int i;
        C0013ac c0013ac2;
        switch (this.f14315c) {
            case 0:
                C0802rj c0802rj = new C0802rj();
                pw1.m6598c();
                try {
                    g41 g41Var = pw1.f10539a;
                    g41Var.getClass();
                    synchronized (this.f14316d.f160a) {
                        C0802rj c0802rj2 = this.f14316d.f161b;
                        c0802rj.mo142m(c0802rj2.m7031g(), c0802rj2);
                        c0013ac = this.f14316d;
                        c0013ac.f165f = false;
                        i = c0013ac.f172s;
                        break;
                    }
                    c0013ac.f168o.mo142m(c0802rj.f11564b, c0802rj);
                    synchronized (this.f14316d.f160a) {
                        this.f14316d.f172s -= i;
                        break;
                    }
                    g41Var.getClass();
                    return;
                } catch (Throwable th) {
                    try {
                        pw1.f10539a.getClass();
                        break;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            default:
                C0802rj c0802rj3 = new C0802rj();
                pw1.m6598c();
                try {
                    g41 g41Var2 = pw1.f10539a;
                    g41Var2.getClass();
                    synchronized (this.f14316d.f160a) {
                        C0802rj c0802rj4 = this.f14316d.f161b;
                        c0802rj3.mo142m(c0802rj4.f11564b, c0802rj4);
                        c0013ac2 = this.f14316d;
                        c0013ac2.f166m = false;
                        break;
                    }
                    c0013ac2.f168o.mo142m(c0802rj3.f11564b, c0802rj3);
                    this.f14316d.f168o.flush();
                    g41Var2.getClass();
                    return;
                } catch (Throwable th3) {
                    try {
                        pw1.f10539a.getClass();
                        break;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
        }
    }
}
