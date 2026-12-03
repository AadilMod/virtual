package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class qp0 extends fp0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f11091b;

    /* JADX INFO: renamed from: c */
    public final Object f11092c;

    public /* synthetic */ qp0(Object obj, int i) {
        this.f11091b = i;
        this.f11092c = obj;
    }

    /* JADX INFO: renamed from: f */
    public static void m6833f(xq0 xq0Var, Iterator it) {
        try {
            if (!it.hasNext()) {
                nf0.m5619a(xq0Var);
            } else if (xq0Var instanceof InterfaceC0739pv) {
                xq0Var.mo1796g(new iq0((InterfaceC0739pv) xq0Var, it, 0));
            } else {
                xq0Var.mo1796g(new iq0(xq0Var, it, 1));
            }
        } catch (Throwable th) {
            lt2.m5156N(th);
            nf0.m5620c(th, xq0Var);
        }
    }

    @Override // p000.fp0
    /* JADX INFO: renamed from: e */
    public final void mo1150e(xq0 xq0Var) {
        mp0 pp0Var;
        int i = this.f11091b;
        Object obj = this.f11092c;
        switch (i) {
            case 0:
                int iM5079t = li2.m5079t(3);
                if (iM5079t == 0) {
                    pp0Var = new pp0(xq0Var);
                } else if (iM5079t == 1 || iM5079t == 3) {
                    pp0Var = new op0(xq0Var);
                } else {
                    pp0Var = iM5079t != 4 ? new np0(xq0Var, fp0.f4086a) : new np0(xq0Var);
                }
                xq0Var.mo1796g(pp0Var);
                try {
                    ((rq0) obj).mo5495h();
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    if (pp0Var.mo5404f(th)) {
                        return;
                    }
                    AbstractC0694on.m6246n(th);
                    return;
                }
                break;
            case 1:
                Object[] objArr = (Object[]) obj;
                if (!(xq0Var instanceof InterfaceC0739pv)) {
                    xq0Var.mo1796g(new hq0(xq0Var, objArr, 1));
                } else {
                    xq0Var.mo1796g(new hq0((InterfaceC0739pv) xq0Var, objArr, 0));
                }
                break;
            case 2:
                try {
                    m6833f(xq0Var, ((x61) obj).iterator());
                } catch (Throwable th2) {
                    lt2.m5156N(th2);
                    nf0.m5620c(th2, xq0Var);
                    return;
                }
                break;
            case 3:
                ((lt2) obj).m5182K(new jq0(xq0Var));
                break;
            default:
                ((ik1) obj).m8564b(new rk1(xq0Var));
                break;
        }
    }
}
