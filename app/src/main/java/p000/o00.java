package p000;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o00 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8791a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ p00 f8792b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ tw0 f8793c;

    public /* synthetic */ o00(p00 p00Var, tw0 tw0Var, int i) {
        this.f8791a = i;
        this.f8792b = p00Var;
        this.f8793c = tw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8791a;
        tw0 tw0Var = this.f8793c;
        p00 p00Var = this.f8792b;
        switch (i) {
            case 0:
                p00Var.m6371d().mo815i(tw0Var);
                break;
            case 1:
                p00Var.m6371d().mo815i(tw0Var);
                break;
            default:
                p00Var.m6371d().mo815i(tw0Var);
                break;
        }
    }
}
