package p000;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dj2 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ av1[] f3017a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ po2 f3018b;

    public /* synthetic */ dj2(av1[] av1VarArr, po2 po2Var) {
        this.f3017a = av1VarArr;
        this.f3018b = po2Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        gx2 gx2VarMo6996a;
        gx2 gx2VarMo6996a2;
        kp1 kp1Var = (kp1) obj;
        kp1 kp1Var2 = (kp1) obj2;
        for (av1 av1Var : this.f3017a) {
            ni0 ni0Var = av1Var.f1018a;
            po2 po2Var = this.f3018b;
            vt0 vt0VarMo4134b = ni0Var.mo4134b(po2Var);
            kp1Var.getClass();
            rg0 rg0Var = (rg0) vt0VarMo4134b.invoke(kp1Var);
            vt0 vt0VarMo4134b2 = ni0Var.mo4134b(po2Var);
            kp1Var2.getClass();
            rg0 rg0Var2 = (rg0) vt0VarMo4134b2.invoke(kp1Var2);
            if (rg0Var.mo6997b() || rg0Var.mo6998c()) {
                gx2VarMo6996a = rx2.f11717c;
            } else {
                gx2VarMo6996a = rg0Var.mo6996a();
                gx2VarMo6996a.getClass();
            }
            if (rg0Var2.mo6997b() || rg0Var2.mo6998c()) {
                gx2VarMo6996a2 = rx2.f11717c;
            } else {
                gx2VarMo6996a2 = rg0Var2.mo6996a();
                gx2VarMo6996a2.getClass();
            }
            int iM7117c = rx2.m7117c(gx2VarMo6996a, gx2VarMo6996a2);
            if (iM7117c != 0) {
                return av1Var.f1019b == zu1.f15737b ? iM7117c : -iM7117c;
            }
        }
        return 0;
    }
}
