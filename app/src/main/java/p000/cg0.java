package p000;

/* JADX INFO: loaded from: classes.dex */
public final class cg0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1690a;

    /* JADX INFO: renamed from: b */
    public final lh2 f1691b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ fg0 f1692c;

    public /* synthetic */ cg0(fg0 fg0Var, lh2 lh2Var, int i) {
        this.f1690a = i;
        this.f1692c = fg0Var;
        this.f1691b = lh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1690a) {
            case 0:
                lh2 lh2Var = this.f1691b;
                lh2Var.f7247a.m8282a();
                synchronized (lh2Var.f7248b) {
                    synchronized (this.f1692c) {
                        try {
                            if (this.f1692c.f3920a.f3489a.contains(new dg0(this.f1691b, AbstractC0694on.f9868h))) {
                                fg0 fg0Var = this.f1692c;
                                lh2 lh2Var2 = this.f1691b;
                                fg0Var.getClass();
                                try {
                                    lh2Var2.m5048e(fg0Var.f3936w, 5);
                                } catch (Throwable th) {
                                    throw new C0610ml(th);
                                }
                            }
                            this.f1692c.m3057b();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return;
            default:
                lh2 lh2Var3 = this.f1691b;
                lh2Var3.f7247a.m8282a();
                synchronized (lh2Var3.f7248b) {
                    synchronized (this.f1692c) {
                        try {
                            if (this.f1692c.f3920a.f3489a.contains(new dg0(this.f1691b, AbstractC0694on.f9868h))) {
                                this.f1692c.f3938y.m3706a();
                                fg0 fg0Var2 = this.f1692c;
                                lh2 lh2Var4 = this.f1691b;
                                fg0Var2.getClass();
                                try {
                                    lh2Var4.m5049f(fg0Var2.f3938y, fg0Var2.f3934u);
                                    this.f1692c.m3061g(this.f1691b);
                                } catch (Throwable th3) {
                                    throw new C0610ml(th3);
                                }
                            }
                            this.f1692c.m3057b();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return;
        }
    }
}
