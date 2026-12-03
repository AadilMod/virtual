package p000;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class fq0 extends AbstractC0968w {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f4100c = 1;

    /* JADX INFO: renamed from: d */
    public final int f4101d;

    /* JADX INFO: renamed from: e */
    public final Object f4102e;

    public fq0(fp0 fp0Var, ku0 ku0Var) {
        super(fp0Var);
        this.f4102e = ku0Var;
        this.f4101d = Integer.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.fp0
    /* JADX INFO: renamed from: e */
    public final void mo1150e(xq0 xq0Var) {
        int i = this.f4100c;
        fp0 fp0Var = this.f13659b;
        Object obj = this.f4102e;
        int i2 = this.f4101d;
        switch (i) {
            case 0:
                fp0Var.m3120d(new eq0(xq0Var, (ku0) obj, i2));
                break;
            case 1:
                po2 po2Var = (po2) obj;
                if (!(fp0Var instanceof Callable)) {
                    fp0Var.m3120d(new gq0(xq0Var, po2Var, i2));
                } else {
                    try {
                        Object objCall = ((Callable) fp0Var).call();
                        if (objCall == null) {
                            nf0.m5619a(xq0Var);
                        } else {
                            try {
                                po2Var.getClass();
                                qp0.m6833f(xq0Var, ((Iterable) objCall).iterator());
                            } catch (Throwable th) {
                                lt2.m5156N(th);
                                nf0.m5620c(th, xq0Var);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        lt2.m5156N(th2);
                        nf0.m5620c(th2, xq0Var);
                        return;
                    }
                }
                break;
            default:
                ad2 ad2VarMo1016a = ((bd2) obj).mo1016a();
                if (!(xq0Var instanceof InterfaceC0739pv)) {
                    fp0Var.m3120d(new oq0(xq0Var, ad2VarMo1016a, i2));
                } else {
                    fp0Var.m3120d(new nq0((InterfaceC0739pv) xq0Var, ad2VarMo1016a, i2));
                }
                break;
        }
    }

    public fq0(fp0 fp0Var, bd2 bd2Var, int i) {
        super(fp0Var);
        this.f4102e = bd2Var;
        this.f4101d = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq0(bq0 bq0Var, int i) {
        super(bq0Var);
        po2 po2Var = xx0.f14609e;
        this.f4102e = po2Var;
        this.f4101d = i;
    }
}
