package p000;

/* JADX INFO: loaded from: classes.dex */
public final class p71 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10207a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ w71 f10208b;

    public /* synthetic */ p71(w71 w71Var, int i) {
        this.f10207a = i;
        this.f10208b = w71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10207a) {
            case 0:
                w71 w71Var = this.f10208b;
                w71Var.f13751r = null;
                w71Var.f13743j.mo6259j(2, "CONNECTING after backoff");
                w71.m8149f(w71Var, EnumC0254cw.f2725a);
                w71.m8150g(w71Var);
                break;
            case 1:
                if (this.f10208b.f13758y.f3204a == EnumC0254cw.f2728d) {
                    this.f10208b.f13743j.mo6259j(2, "CONNECTING as requested");
                    w71.m8149f(this.f10208b, EnumC0254cw.f2725a);
                    w71.m8150g(this.f10208b);
                }
                break;
            default:
                w71 w71Var2 = this.f10208b;
                w71Var2.f13743j.mo6259j(2, "Terminated");
                qh1 qh1Var = ((ph1) w71Var2.f13737d.f12360c).f10332x;
                qh1Var.f10930B.remove(w71Var2);
                qh1.m6765m(qh1Var);
                break;
        }
    }
}
