package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ch1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1703a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ qh1 f1704b;

    public /* synthetic */ ch1(qh1 qh1Var, int i) {
        this.f1703a = i;
        this.f1704b = qh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1703a;
        qh1 qh1Var = this.f1704b;
        switch (i) {
            case 0:
                qh1Var.m6768o(true);
                break;
            case 1:
                if (!qh1Var.f10935G.get() && qh1Var.f10984z != null) {
                    qh1Var.m6768o(false);
                    qh1.m6766n(qh1Var);
                    break;
                }
                break;
            case 2:
                qh1Var.m6769p();
                ih1 ih1Var = qh1Var.f10984z;
                if (ih1Var != null) {
                    ih1Var.f5561s.mo1015r();
                }
                break;
            case 3:
                qh1Var.f10943O.mo6259j(2, "Entering SHUTDOWN state");
                qh1Var.f10978t.m3944b(EnumC0254cw.f2729e);
                break;
            case 4:
                if (!qh1Var.f10936H) {
                    qh1Var.f10936H = true;
                    qh1.m6764l(qh1Var);
                    break;
                }
                break;
            default:
                if (qh1Var.f10984z != null) {
                    qh1.m6766n(qh1Var);
                    break;
                }
                break;
        }
    }
}
