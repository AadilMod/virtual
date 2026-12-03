package p000;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k80 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6661a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ s80 f6662b;

    public /* synthetic */ k80(s80 s80Var, int i) {
        this.f6661a = i;
        this.f6662b = s80Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f6661a;
        fu2 fu2Var = fu2.f4218a;
        s80 s80Var = this.f6662b;
        switch (i) {
            case 0:
                s80Var.f11869k0.mo1190a(null);
                break;
            case 1:
                s80Var.f11869k0.mo1190a(null);
                break;
            case 2:
                s80Var.m7225Y();
                break;
            default:
                ks0 ks0VarM3840Q = s80Var.m3840Q();
                if (Build.VERSION.SDK_INT >= 30) {
                    try {
                        try {
                            ks0VarM3840Q.startActivity(new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION").setData(Uri.parse("package:" + ks0VarM3840Q.getPackageName())));
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        ks0VarM3840Q.startActivity(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
                    }
                }
                break;
        }
        return fu2Var;
    }
}
