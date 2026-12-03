package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ts2 extends ps2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12518a = 1;

    /* JADX INFO: renamed from: b */
    public os2 f12519b;

    public ts2(os2 os2Var) {
        this.f12519b = os2Var;
    }

    @Override // p000.ps2, p000.ns2
    /* JADX INFO: renamed from: a */
    public void mo1403a(os2 os2Var) {
        switch (this.f12518a) {
            case 1:
                C0721pd c0721pd = (C0721pd) this.f12519b;
                if (!c0721pd.f10281K) {
                    c0721pd.m6313H();
                    c0721pd.f10281K = true;
                }
                break;
        }
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: d */
    public final void mo1406d(os2 os2Var) {
        switch (this.f12518a) {
            case 0:
                this.f12519b.mo6306A();
                os2Var.mo6331y(this);
                break;
            default:
                C0721pd c0721pd = (C0721pd) this.f12519b;
                int i = c0721pd.f10280J - 1;
                c0721pd.f10280J = i;
                if (i == 0) {
                    c0721pd.f10281K = false;
                    c0721pd.m6323m();
                }
                os2Var.mo6331y(this);
                break;
        }
    }

    public /* synthetic */ ts2() {
    }
}
