package p000;

/* JADX INFO: loaded from: classes.dex */
public final class o13 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8816a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ sy2 f8817b;

    public /* synthetic */ o13(sy2 sy2Var, int i) {
        this.f8816a = i;
        this.f8817b = sy2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8816a;
        sy2 sy2Var = this.f8817b;
        switch (i) {
            case 0:
                ((p13) sy2Var.f12165c).f10081h.cancel(false);
                p13 p13Var = (p13) sy2Var.f12165c;
                p13Var.f10075b = true;
                if (p13Var.f10083j.m7184K()) {
                    p13Var.f10083j.m7205p("websocket opened", null, new Object[0]);
                }
                p13Var.m6385e();
                break;
            default:
                p13 p13Var2 = (p13) sy2Var.f12165c;
                p13 p13Var3 = (p13) sy2Var.f12165c;
                if (p13Var2.f10083j.m7184K()) {
                    p13Var3.f10083j.m7205p("closed", null, new Object[0]);
                }
                p13.m6381a(p13Var3);
                break;
        }
    }
}
