package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class ox2 {

    /* JADX INFO: renamed from: a */
    public static final g00 f10017a = new g00(2, rx2.f11715a, rx2.class, "compare", "compare(Lcom/google/firestore/v1/Value;Lcom/google/firestore/v1/Value;)I", 0, 3);

    /* JADX INFO: renamed from: a */
    public static nx2 m6364a(gx2 gx2Var, gx2 gx2Var2) {
        int iM7114K;
        nx2 nx2Var = nx2.f8726b;
        if (gx2Var == null && gx2Var2 == null) {
            return nx2Var;
        }
        nx2 nx2Var2 = nx2.f8728d;
        if (gx2Var == null || gx2Var2 == null || (iM7114K = rx2.m7114K(gx2Var)) != rx2.m7114K(gx2Var2)) {
            return nx2Var2;
        }
        rx2 rx2Var = rx2.f11715a;
        int iM7119e = rx2.m7119e(iM7114K, gx2Var, gx2Var2);
        if (iM7119e < 0) {
            return nx2.f8725a;
        }
        return iM7119e > 0 ? nx2.f8727c : nx2Var;
    }
}
