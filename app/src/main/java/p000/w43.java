package p000;

/* JADX INFO: loaded from: classes.dex */
public final class w43 extends j53 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f13710m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f13711n;

    public /* synthetic */ w43(Object obj, int i) {
        this.f13710m = i;
        this.f13711n = obj;
    }

    @Override // p000.j53
    /* JADX INFO: renamed from: b */
    public final void mo1656b() {
        switch (this.f13710m) {
            case 0:
                y43 y43Var = ((x43) this.f13711n).f14241a;
                y43Var.f14717b.m3976b("unlinkToDeath", new Object[0]);
                y43Var.f14729n.asBinder().unlinkToDeath(y43Var.f14726k, 0);
                y43Var.f14729n = null;
                y43Var.f14722g = false;
                return;
            default:
                synchronized (((y43) this.f13711n).f14721f) {
                    try {
                        if (((y43) this.f13711n).f14727l.get() > 0 && ((y43) this.f13711n).f14727l.decrementAndGet() > 0) {
                            ((y43) this.f13711n).f14717b.m3976b("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        y43 y43Var2 = (y43) this.f13711n;
                        if (y43Var2.f14729n != null) {
                            y43Var2.f14717b.m3976b("Unbind from service.", new Object[0]);
                            y43 y43Var3 = (y43) this.f13711n;
                            y43Var3.f14716a.unbindService(y43Var3.f14728m);
                            y43 y43Var4 = (y43) this.f13711n;
                            y43Var4.f14722g = false;
                            y43Var4.f14729n = null;
                            y43Var4.f14728m = null;
                        }
                        ((y43) this.f13711n).m8738e();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
