package p000;

import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class un2 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12897a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ do2 f12898b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f12899c;

    public /* synthetic */ un2(do2 do2Var, Object obj, int i) {
        this.f12897a = i;
        this.f12898b = do2Var;
        this.f12899c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f12897a;
        Object obj = this.f12899c;
        do2 do2Var = this.f12898b;
        switch (i) {
            case 0:
                do2Var.f3098g.m8924c((t22) obj);
                return null;
            case 1:
                iw1 iw1Var = (iw1) obj;
                do2Var.f3098g.m8925d(t22.m7411a(iw1Var));
                return do2.m2328a(do2Var, new be1(su1.f12113e, iw1Var));
            default:
                t22 t22Var = (t22) do2Var.f3094c.get((qo2) obj);
                if (t22Var == null) {
                    return Collections.EMPTY_LIST;
                }
                do2Var.f3098g.m8925d(t22Var);
                return do2.m2329b(do2Var, t22Var, new be1(new su1(2, t22Var.f12213b, true), iw1.f5843d));
        }
    }
}
