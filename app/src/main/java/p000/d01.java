package p000;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d01 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2797a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ i01 f2798b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f2799c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f2800d;

    public /* synthetic */ d01(i01 i01Var, int i, String str, int i2) {
        this.f2797a = i2;
        this.f2798b = i01Var;
        this.f2799c = i;
        this.f2800d = str;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = 1;
        switch (this.f2797a) {
            case 0:
                i01 i01Var = this.f2798b;
                i01Var.m3918W("Signing out...", new d01(i01Var, this.f2799c, this.f2800d, i));
                return fu2.f4218a;
            default:
                i01 i01Var2 = this.f2798b;
                int i2 = this.f2799c;
                String str = this.f2800d;
                File file = C0661nz.f8742a;
                Context context = i01Var2.f5309f0;
                if (context == null) {
                    mb1.m5284A("appCtx");
                    throw null;
                }
                C0661nz.m5742s(context, "ADD ACCOUNT", "Remove account requested in slot " + i2, null);
                dx2 dx2Var = dx2.f3223a;
                i01Var2.m3931j0(i01Var2.m3930i0(dx2.m2434s(i2, str), "Account removed"));
                b62 b62Var = ag1.f268a;
                Context context2 = i01Var2.f5309f0;
                if (context2 == null) {
                    mb1.m5284A("appCtx");
                    throw null;
                }
                context2.getSharedPreferences("login_problems", 0).edit().remove("lastTime").apply();
                i01Var2.m3928g0(true);
                return fu2.f4218a;
        }
    }
}
