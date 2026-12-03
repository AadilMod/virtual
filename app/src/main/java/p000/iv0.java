package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.widget.Toast;
import com.aadil.gamespace.fake.frameworks.BPackageManager;
import com.aadil.virtual.ui.fragments.mods.AppData;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iv0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5822a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ks0 f5823b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AppData f5824c;

    public /* synthetic */ iv0(ks0 ks0Var, AppData appData, int i) {
        this.f5822a = i;
        this.f5823b = ks0Var;
        this.f5824c = appData;
    }

    @Override // p000.tt0
    public final Object invoke() {
        PackageInfo packageInfo;
        switch (this.f5822a) {
            case 0:
                ks0 ks0Var = this.f5823b;
                AppData appData = this.f5824c;
                h61 h61Var = h61.INSTANCE;
                String packageName = appData.getPackageName();
                h61Var.getClass();
                Long lM3629c = h61.m3629c(packageName);
                String packageName2 = appData.getPackageName();
                String str = null;
                try {
                    packageName2.getClass();
                    try {
                        packageInfo = BPackageManager.get().getPackageInfo(packageName2, 0, 0);
                    } catch (Throwable unused) {
                        packageInfo = null;
                    }
                    if (packageInfo != null) {
                        str = packageInfo.versionName;
                    }
                    break;
                } catch (Throwable unused2) {
                }
                po2.m6538L(ks0Var, appData, lM3629c, "Launch anyway", str, new iv0(ks0Var, appData, 2));
                break;
            case 1:
                ks0 ks0Var2 = this.f5823b;
                String originalLink = this.f5824c.getOriginalLink();
                originalLink.getClass();
                if (al2.m260O(originalLink)) {
                    Toast.makeText(ks0Var2, "No original link set for this game", 1).show();
                } else {
                    try {
                        ks0Var2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(originalLink)).addFlags(268435456));
                    } catch (Throwable unused3) {
                        Toast.makeText(ks0Var2, "Can't open link", 1).show();
                    }
                }
                break;
            case 2:
                ks0 ks0Var3 = this.f5823b;
                AppData appData2 = this.f5824c;
                appData2.getClass();
                if (FirebaseAuth.getInstance().m1721e() == null) {
                    ks0Var3.runOnUiThread(new x70(ks0Var3, "Sign in required to launch games", 1));
                } else if (al2.m260O(appData2.getPackageName())) {
                    ks0Var3.runOnUiThread(new x70(ks0Var3, "This game has no package name", 1));
                } else if (!by0.f1489g) {
                    by0.f1489g = true;
                    s31 s31Var = new s31(ks0Var3, appData2.getName());
                    s31Var.m7193U("Checking server", "Please wait a moment", "cloud");
                    dx2 dx2Var = dx2.f3223a;
                    Context applicationContext = ks0Var3.getApplicationContext();
                    applicationContext.getClass();
                    hv0.f5238a.m3891e(ks0Var3, s31Var, new aw0(ks0Var3, dx2.m2418b(applicationContext), s31Var, appData2), new C0294e(13));
                }
                break;
            default:
                ks0 ks0Var4 = this.f5823b;
                String originalLink2 = this.f5824c.getOriginalLink();
                originalLink2.getClass();
                if (al2.m260O(originalLink2)) {
                    Toast.makeText(ks0Var4, "No original link set for this game", 1).show();
                } else {
                    try {
                        ks0Var4.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(originalLink2)).addFlags(268435456));
                    } catch (Throwable unused4) {
                        Toast.makeText(ks0Var4, "Can't open link", 1).show();
                    }
                }
                break;
        }
        return fu2.f4218a;
    }
}
