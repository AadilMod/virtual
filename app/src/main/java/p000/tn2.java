package p000;

import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class tn2 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12459a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ qo2 f12460b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ iw1 f12461c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ do2 f12462d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f12463e;

    public /* synthetic */ tn2(do2 do2Var, qo2 qo2Var, iw1 iw1Var, Object obj, int i) {
        this.f12459a = i;
        this.f12462d = do2Var;
        this.f12460b = qo2Var;
        this.f12461c = iw1Var;
        this.f12463e = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f12459a;
        qo2 qo2Var = this.f12460b;
        do2 do2Var = this.f12462d;
        iw1 iw1Var = this.f12461c;
        Object obj = this.f12463e;
        switch (i) {
            case 0:
                t22 t22Var = (t22) do2Var.f3094c.get(qo2Var);
                if (t22Var == null) {
                    return Collections.EMPTY_LIST;
                }
                iw1 iw1VarM4219x = iw1.m4219x(t22Var.f12212a, iw1Var);
                C0363fv c0363fvM3159u = C0363fv.m3159u((HashMap) obj);
                do2Var.f3098g.m8926e(iw1Var, c0363fvM3159u);
                return do2.m2329b(do2Var, t22Var, new wl1(new su1(2, t22Var.f12213b, true), iw1VarM4219x, c0363fvM3159u));
            default:
                rr1 rr1Var = (rr1) obj;
                t22 t22Var2 = (t22) do2Var.f3094c.get(qo2Var);
                if (t22Var2 == null) {
                    return Collections.EMPTY_LIST;
                }
                iw1 iw1VarM4219x2 = iw1.m4219x(t22Var2.f12212a, iw1Var);
                do2Var.f3098g.m8927f(iw1VarM4219x2.isEmpty() ? t22Var2 : t22.m7411a(iw1Var), rr1Var);
                return do2.m2329b(do2Var, t22Var2, new sv1(new su1(2, t22Var2.f12213b, true), iw1VarM4219x2, rr1Var));
        }
    }
}
