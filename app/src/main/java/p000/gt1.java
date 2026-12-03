package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gt1 extends lt2 {

    /* JADX INFO: renamed from: q */
    public final Iterable f4689q;

    public gt1(List list) {
        this.f4689q = list;
    }

    @Override // p000.lt2
    /* JADX INFO: renamed from: L */
    public final void mo2391L(jt1 jt1Var) {
        ra0 ra0Var = ff0.f3909a;
        try {
            Iterator it = this.f4689q.iterator();
            try {
                if (!it.hasNext()) {
                    jt1Var.mo723b(ra0Var);
                    jt1Var.mo722a();
                    return;
                }
                ft1 ft1Var = new ft1(jt1Var, it);
                jt1Var.mo723b(ft1Var);
                while (!ft1Var.f4208c) {
                    try {
                        Object next = ft1Var.f4207b.next();
                        xk1.m8604v(next, "The iterator returned a null value");
                        ft1Var.f4206a.mo725e(next);
                        if (ft1Var.f4208c) {
                            return;
                        }
                        try {
                            if (!ft1Var.f4207b.hasNext()) {
                                if (ft1Var.f4208c) {
                                    return;
                                }
                                ft1Var.f4206a.mo722a();
                                return;
                            }
                        } catch (Throwable th) {
                            lt2.m5156N(th);
                            ft1Var.f4206a.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        lt2.m5156N(th2);
                        ft1Var.f4206a.onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                lt2.m5156N(th3);
                jt1Var.mo723b(ra0Var);
                jt1Var.onError(th3);
            }
        } catch (Throwable th4) {
            lt2.m5156N(th4);
            jt1Var.mo723b(ra0Var);
            jt1Var.onError(th4);
        }
    }
}
