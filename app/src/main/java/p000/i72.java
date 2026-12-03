package p000;

/* JADX INFO: loaded from: classes.dex */
public final class i72 implements d82 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5407a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ iw1 f5408b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f5409c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ mw2 f5410d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ l72 f5411e;

    public /* synthetic */ i72(l72 l72Var, iw1 iw1Var, long j, mw2 mw2Var, int i) {
        this.f5407a = i;
        this.f5411e = l72Var;
        this.f5408b = iw1Var;
        this.f5409c = j;
        this.f5410d = mw2Var;
    }

    @Override // p000.d82
    /* JADX INFO: renamed from: a */
    public final void mo2197a(String str, String str2) {
        u30 u30VarM7620a;
        int i = this.f5407a;
        mw2 mw2Var = this.f5410d;
        long j = this.f5409c;
        iw1 iw1Var = this.f5408b;
        l72 l72Var = this.f5411e;
        switch (i) {
            case 0:
                u30VarM7620a = str != null ? u30.m7620a(str, str2) : null;
                l72.m4985c(l72Var, "updateChildren", iw1Var, u30VarM7620a);
                l72.m4986d(l72Var, j, iw1Var, u30VarM7620a);
                l72Var.m4990f(mw2Var, u30VarM7620a, iw1Var);
                break;
            default:
                u30VarM7620a = str != null ? u30.m7620a(str, str2) : null;
                l72.m4985c(l72Var, "setValue", iw1Var, u30VarM7620a);
                l72.m4986d(l72Var, j, iw1Var, u30VarM7620a);
                l72Var.m4990f(mw2Var, u30VarM7620a, iw1Var);
                break;
        }
    }
}
