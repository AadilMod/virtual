package p000;

/* JADX INFO: renamed from: ff */
/* JADX INFO: loaded from: classes.dex */
public final class C0347ff implements InterfaceC0317em {

    /* JADX INFO: renamed from: a */
    public final C0274df[] f3908a;

    public C0347ff(C0274df[] c0274dfArr) {
        this.f3908a = c0274dfArr;
    }

    @Override // p000.InterfaceC0317em
    /* JADX INFO: renamed from: a */
    public final void mo2281a(Throwable th) {
        m3054b();
    }

    /* JADX INFO: renamed from: b */
    public final void m3054b() {
        for (C0274df c0274df : this.f3908a) {
            ta0 ta0Var = c0274df.f2977o;
            if (ta0Var == null) {
                mb1.m5284A("handle");
                throw null;
            }
            ta0Var.mo1391c();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f3908a + ']';
    }
}
