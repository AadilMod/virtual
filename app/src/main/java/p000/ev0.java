package p000;

import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ev0 implements lu0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ gv0 f3678a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f3679b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f3680c;

    public /* synthetic */ ev0(gv0 gv0Var, String str, boolean z) {
        this.f3678a = gv0Var;
        this.f3679b = str;
        this.f3680c = z;
    }

    @Override // p000.lu0
    /* JADX INFO: renamed from: a */
    public final Object mo2179a(Object obj, Object obj2, Object obj3) {
        Task taskM8726e;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        w03 w03Var = (w03) obj2;
        long jLongValue = ((Long) obj3).longValue();
        w03Var.getClass();
        hv0 hv0Var = hv0.f5238a;
        gv0 gv0Var = this.f3678a;
        boolean zM3887c = hv0.m3887c(gv0Var);
        s31 s31Var = gv0Var.f4700b;
        fu2 fu2Var = fu2.f4218a;
        if (zM3887c) {
            s31Var.m7180G();
            gv0Var.m3520a();
            return fu2Var;
        }
        String str = this.f3679b;
        if (!zBooleanValue) {
            s31Var.m7180G();
            hv0.m3886b(gv0Var, str);
            return fu2Var;
        }
        if (w03Var == w03.ACTIVE) {
            c40.INSTANCE.getClass();
            y30 y30VarM1291b = c40.m1291b(6, "users", "devices", str, "timestamp");
            if (y30VarM1291b != null && (taskM8726e = y30VarM1291b.m8726e(cf2.f1683a)) != null) {
                taskM8726e.addOnFailureListener(new qm0(11));
            }
            gv0Var.m3521b(jLongValue);
            return fu2Var;
        }
        c40.INSTANCE.getClass();
        y30 y30VarM1291b2 = c40.m1291b(6, "users", "devices", str, "timestamp");
        if (y30VarM1291b2 != null) {
            y30VarM1291b2.m8724c().addOnCompleteListener(new qj0(gv0Var, str, this.f3680c));
            return fu2Var;
        }
        s31Var.m7180G();
        hv0.m3886b(gv0Var, str);
        return fu2Var;
    }
}
