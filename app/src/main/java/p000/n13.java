package p000;

/* JADX INFO: loaded from: classes.dex */
public final class n13 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8137a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ p13 f8138b;

    public /* synthetic */ n13(p13 p13Var, int i) {
        this.f8137a = i;
        this.f8138b = p13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8137a;
        p13 p13Var = this.f8138b;
        switch (i) {
            case 0:
                s31 s31Var = p13Var.f10083j;
                if (!p13Var.f10075b && !p13Var.f10076c) {
                    if (s31Var.m7184K()) {
                        s31Var.m7205p("timed out on connect", null, new Object[0]);
                    }
                    ((j13) p13Var.f10074a.f12164b).m4333a();
                    break;
                }
                break;
            default:
                sy2 sy2Var = p13Var.f10074a;
                if (sy2Var != null) {
                    sy2Var.m7391q("0");
                    p13Var.m6385e();
                }
                break;
        }
    }
}
