package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class bq0 extends AbstractC0968w {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f1380c;

    /* JADX INFO: renamed from: d */
    public final Object f1381d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq0(fq0 fq0Var) {
        super(fq0Var);
        this.f1380c = 2;
        this.f1381d = EnumC0718pa.f10231a;
    }

    @Override // p000.fp0
    /* JADX INFO: renamed from: e */
    public final void mo1150e(xq0 xq0Var) {
        int i = this.f1380c;
        fp0 fp0Var = this.f13659b;
        Object obj = this.f1381d;
        switch (i) {
            case 0:
                vy1 vy1Var = (vy1) obj;
                if (!(xq0Var instanceof InterfaceC0739pv)) {
                    fp0Var.m3120d(new aq0(xq0Var, vy1Var));
                } else {
                    fp0Var.m3120d(new zp0((InterfaceC0739pv) xq0Var, vy1Var, 0));
                }
                break;
            case 1:
                w73 w73Var = (w73) obj;
                if (!(xq0Var instanceof InterfaceC0739pv)) {
                    fp0Var.m3120d(new lq0(xq0Var, w73Var));
                } else {
                    fp0Var.m3120d(new zp0((InterfaceC0739pv) xq0Var, w73Var, 1));
                }
                break;
            default:
                try {
                    ((EnumC0718pa) obj).getClass();
                    ArrayList arrayList = new ArrayList();
                    yq0 yq0Var = new yq0(xq0Var);
                    yq0Var.f3801b = arrayList;
                    fp0Var.m3120d(yq0Var);
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    nf0.m5620c(th, xq0Var);
                    return;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bq0(fp0 fp0Var, Object obj, int i) {
        super(fp0Var);
        this.f1380c = i;
        this.f1381d = obj;
    }
}
