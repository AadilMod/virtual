package p000;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class ao2 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f899a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ iw1 f900b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ do2 f901c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f902d;

    public ao2(do2 do2Var, iw1 iw1Var, rr1 rr1Var) {
        this.f901c = do2Var;
        this.f900b = iw1Var;
        this.f902d = rr1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f899a;
        iw1 iw1Var = this.f900b;
        do2 do2Var = this.f901c;
        Object obj = this.f902d;
        switch (i) {
            case 0:
                rr1 rr1Var = (rr1) obj;
                do2Var.f3098g.m8927f(t22.m7411a(iw1Var), rr1Var);
                return do2.m2328a(do2Var, new sv1(su1.f12113e, iw1Var, rr1Var));
            default:
                C0363fv c0363fvM3159u = C0363fv.m3159u((HashMap) obj);
                do2Var.f3098g.m8926e(iw1Var, c0363fvM3159u);
                return do2.m2328a(do2Var, new wl1(su1.f12113e, iw1Var, c0363fvM3159u));
        }
    }

    public ao2(do2 do2Var, HashMap map, iw1 iw1Var) {
        this.f901c = do2Var;
        this.f902d = map;
        this.f900b = iw1Var;
    }
}
