package p000;

import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bv0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1464a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gv0 f1465b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f1466c;

    public /* synthetic */ bv0(gv0 gv0Var, String str, int i) {
        this.f1464a = i;
        this.f1465b = gv0Var;
        this.f1466c = str;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f1464a;
        String str = this.f1466c;
        gv0 gv0Var = this.f1465b;
        fu2 fu2Var = fu2.f4218a;
        switch (i) {
            case 0:
                gv0 gv0Var2 = this.f1465b;
                gv0Var2.f4704f = true;
                hv0.m3885a(hv0.f5238a, gv0Var2, this.f1466c, true, 0, 24);
                break;
            case 1:
                gv0Var.f4704f = true;
                hv0 hv0Var = hv0.f5238a;
                hv0.m3889f(gv0Var, str);
                break;
            case 2:
                gv0Var.f4704f = true;
                hv0 hv0Var2 = hv0.f5238a;
                hv0.m3888d(gv0Var, str);
                break;
            case 3:
                gv0 gv0Var3 = this.f1465b;
                gv0Var3.f4704f = true;
                hv0.m3885a(hv0.f5238a, gv0Var3, this.f1466c, false, 0, 8);
                break;
            case 4:
                gv0Var.f4704f = true;
                hv0 hv0Var3 = hv0.f5238a;
                hv0.m3889f(gv0Var, str);
                break;
            default:
                ks0 ks0Var = gv0Var.f4699a;
                Intent intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse(str)).setPackage("com.android.chrome").addFlags(268435456);
                intentAddFlags.getClass();
                try {
                    ks0Var.startActivity(intentAddFlags);
                } catch (Throwable unused) {
                    do0.m2317y(ks0Var, str);
                }
                break;
        }
        return fu2Var;
    }
}
