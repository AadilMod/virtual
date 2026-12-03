package p000;

import android.content.Context;
import android.content.Intent;
import com.aadil.gamespace.GameSpaceCore;
import com.aadil.gamespace.fake.frameworks.BPackageManager;
import com.aadil.virtual.helper.EngineBoot;
import com.aadil.virtual.ui.fragments.mods.AppData;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aw0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1024a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ks0 f1025b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AppData f1026c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f1027d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ s31 f1028e;

    public /* synthetic */ aw0(ks0 ks0Var, int i, s31 s31Var, AppData appData) {
        this.f1025b = ks0Var;
        this.f1027d = i;
        this.f1028e = s31Var;
        this.f1026c = appData;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f1024a;
        fu2 fu2Var = fu2.f4218a;
        switch (i) {
            case 0:
                ks0 ks0Var = this.f1025b;
                AppData appData = this.f1026c;
                int i2 = this.f1027d;
                s31 s31Var = this.f1028e;
                kz0.m4904a(ks0Var, i2, s31Var, new aw0(ks0Var, appData, i2, s31Var), new C0294e(14));
                break;
            default:
                final s31 s31Var2 = this.f1028e;
                s31Var2.m7193U("Checking server", "Looking for the latest mod...", "cloud");
                final ks0 ks0Var2 = this.f1025b;
                final Context applicationContext = ks0Var2.getApplicationContext();
                final AppData appData2 = this.f1026c;
                final int i3 = this.f1027d;
                new Thread(new Runnable() { // from class: bw0
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r18v5 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        long j;
                        boolean z;
                        boolean z2;
                        Context context = applicationContext;
                        AppData appData3 = appData2;
                        s31 s31Var3 = s31Var2;
                        ks0 ks0Var3 = ks0Var2;
                        int i4 = i3;
                        int i5 = 1;
                        try {
                            context.getClass();
                            y90 y90VarM8898c = yn1.m8898c(context, appData3.getTag(), new z70(s31Var3, i5));
                            try {
                                try {
                                    if (((String) y90VarM8898c.f14798e) == null) {
                                        z = 0;
                                        z = 0;
                                        z = 0;
                                        j = 1500;
                                        if (((String) y90VarM8898c.f14796c) != null) {
                                            ho3.m3813q(context, appData3.getPackageName(), r70.f11389c, (String) y90VarM8898c.f14796c, (String) y90VarM8898c.f14797d);
                                        } else {
                                            String packageName = appData3.getPackageName();
                                            packageName.getClass();
                                            File filesDir = context.getFilesDir();
                                            filesDir.getClass();
                                            new File(new File(filesDir, "dev"), packageName.concat(".cfg")).delete();
                                        }
                                        zx0.m9305x(context, appData3.getPackageName());
                                        if (y90VarM8898c.f14795b) {
                                            dx2 dx2Var = dx2.f3223a;
                                            dx2.m2431p(i4, appData3.getPackageName());
                                            try {
                                                Thread.sleep(400L);
                                            } catch (InterruptedException unused) {
                                            }
                                        }
                                        wx0.m8400x(context, appData3.getPackageName());
                                        s31Var3.m7193U("Launching", "Starting the game in the virtual space", "play_arrow");
                                        String packageName2 = appData3.getPackageName();
                                        packageName2.getClass();
                                        Intent launchIntentForPackage = BPackageManager.get().getLaunchIntentForPackage(packageName2, i4);
                                        if (launchIntentForPackage == null) {
                                            h61 h61Var = h61.INSTANCE;
                                            String packageName3 = appData3.getPackageName();
                                            h61Var.getClass();
                                            h61.m3636j(packageName3);
                                            ks0Var3.runOnUiThread(new x70(ks0Var3, appData3.getName() + " is not installed anymore. Install it again.", 1));
                                        } else {
                                            File file = C0661nz.f8742a;
                                            C0661nz.m5704B(context, appData3.getPackageName(), appData3.getName(), "normal");
                                            GameSpaceCore gameSpaceCore = GameSpaceCore.get();
                                            gameSpaceCore.getClass();
                                            gameSpaceCore.startActivity(launchIntentForPackage, i4);
                                            try {
                                                cb1.m1372a(context, appData3.getTag());
                                                xk1.m8599q(context, appData3.getTag());
                                            } catch (Throwable th) {
                                                th = th;
                                                z2 = true;
                                                File file2 = C0661nz.f8742a;
                                                context.getClass();
                                                C0661nz.m5742s(context, "LAUNCH", "Launch failed: " + appData3.getName() + " (" + appData3.getPackageName() + "), slot " + i4, th);
                                                String strExplain = EngineBoot.INSTANCE.explain(th);
                                                StringBuilder sb = new StringBuilder("Error: ");
                                                sb.append(strExplain);
                                                ks0Var3.runOnUiThread(new x70(ks0Var3, sb.toString(), 1));
                                                z = z;
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    File file3 = C0661nz.f8742a;
                                    j = 1500;
                                    try {
                                        C0661nz.m5742s(context, "LAUNCH", "Couldn't prepare the mod for " + appData3.getName() + " (" + appData3.getPackageName() + "): " + ((String) y90VarM8898c.f14798e), null);
                                        s31Var3.m7180G();
                                        ks0Var3.runOnUiThread(new a80(ks0Var3, y90VarM8898c, 1));
                                        s31Var3.m7180G();
                                        by0.f1489g = false;
                                        return;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        this = 0;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                File file4 = C0661nz.f8742a;
                                context.getClass();
                                C0661nz.m5742s(context, "LAUNCH", "Launch failed: " + appData3.getName() + " (" + appData3.getPackageName() + "), slot " + i4, th);
                                String strExplain2 = EngineBoot.INSTANCE.explain(th);
                                StringBuilder sb2 = new StringBuilder("Error: ");
                                sb2.append(strExplain2);
                                ks0Var3.runOnUiThread(new x70(ks0Var3, sb2.toString(), 1));
                                z = z;
                                return;
                            } finally {
                                if (z2) {
                                    try {
                                        Thread.sleep(j);
                                    } catch (InterruptedException unused2) {
                                    }
                                }
                                s31Var3.m7180G();
                                by0.f1489g = z;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            this = 0;
                            j = 1500;
                        }
                        z2 = this == true ? 1 : 0;
                        z = this;
                    }
                }).start();
                break;
        }
        return fu2Var;
    }

    public /* synthetic */ aw0(ks0 ks0Var, AppData appData, int i, s31 s31Var) {
        this.f1025b = ks0Var;
        this.f1026c = appData;
        this.f1027d = i;
        this.f1028e = s31Var;
    }
}
