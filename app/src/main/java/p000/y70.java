package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import com.aadil.gamespace.GameSpaceCore;
import com.aadil.gamespace.fake.frameworks.BPackageManager;
import com.aadil.virtual.helper.EngineBoot;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y70 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14761a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f14762b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ks0 f14763c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ s31 f14764d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ d80 f14765e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ r70 f14766f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ String f14767m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f14768n;

    public /* synthetic */ y70(Context context, r70 r70Var, String str, s31 s31Var, ks0 ks0Var, d80 d80Var, String str2) {
        this.f14761a = 0;
        this.f14762b = context;
        this.f14766f = r70Var;
        this.f14767m = str;
        this.f14764d = s31Var;
        this.f14763c = ks0Var;
        this.f14765e = d80Var;
        this.f14768n = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.tt0
    public final Object invoke() {
        boolean z;
        String str;
        int iM2441h;
        switch (this.f14761a) {
            case 0:
                r70 r70Var = r70.f11389c;
                Context context = this.f14762b;
                r70 r70Var2 = this.f14766f;
                String str2 = this.f14767m;
                s31 s31Var = this.f14764d;
                ks0 ks0Var = this.f14763c;
                d80 d80Var = this.f14765e;
                String str3 = this.f14768n;
                try {
                    Handler handler = w70.f13731a;
                    context.getClass();
                    int iM2441h2 = dx2.f3223a.m2441h(context);
                    String absolutePath = null;
                    try {
                        if (r70Var2 == r70.f11388b) {
                            y90 y90VarM8898c = yn1.m8898c(context, "offsettester", new z70(s31Var, 0));
                            String str4 = (String) y90VarM8898c.f14798e;
                            if (str4 == null && (str = (String) y90VarM8898c.f14796c) != null) {
                                if (al2.m260O(str2)) {
                                    str2 = (String) y90VarM8898c.f14797d;
                                }
                                absolutePath = str;
                            }
                            File file = C0661nz.f8742a;
                            if (str4 == null) {
                                str4 = "not published";
                            }
                            C0661nz.m5742s(context, "LAUNCH", "Couldn't prepare the offset tester: ".concat(str4), null);
                            s31Var.m7180G();
                            z = false;
                            ks0Var.runOnUiThread(new a80(ks0Var, y90VarM8898c, 0 == true ? 1 : 0));
                            s31Var.m7180G();
                            AbstractC0694on.f9876p = z;
                            return fu2.f4218a;
                        }
                        if (r70Var2 == r70Var) {
                            File filesDir = context.getFilesDir();
                            filesDir.getClass();
                            String str5 = str3;
                            File file2 = new File(new File(filesDir, "dev"), "libs");
                            file2.mkdirs();
                            File file3 = new File(file2, d80Var.m2196b() + ".so");
                            if (file3.exists()) {
                                file3.setWritable(true);
                                file3.delete();
                            }
                            try {
                                ContentResolver contentResolver = context.getContentResolver();
                                if (str5 == null) {
                                    str5 = "";
                                }
                                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(Uri.parse(str5));
                                if (inputStreamOpenInputStream == null) {
                                    throw new IOException("cannot open");
                                }
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                    try {
                                        cy0.m2080i(inputStreamOpenInputStream, fileOutputStream);
                                        fileOutputStream.close();
                                        inputStreamOpenInputStream.close();
                                        file3.setReadable(true, false);
                                        file3.setExecutable(true, false);
                                        file3.setReadOnly();
                                        absolutePath = file3.getAbsolutePath();
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            ho3.m3799c(fileOutputStream, th);
                                            throw th2;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        ho3.m3799c(inputStreamOpenInputStream, th3);
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                File file4 = C0661nz.f8742a;
                                C0661nz.m5742s(context, "LAUNCH", "Couldn't read the custom library for " + d80Var.m2196b(), th5);
                                s31Var.m7180G();
                                ks0Var.runOnUiThread(new RunnableC0252cu(ks0Var, 2));
                            }
                        }
                        r70Var = r70Var2;
                        Thread.sleep(400L);
                        break;
                    } catch (InterruptedException unused) {
                    }
                    ho3.m3813q(context, d80Var.m2196b(), r70Var, absolutePath, str2);
                    wx0.m8400x(context, d80Var.m2196b());
                    dx2.m2431p(iM2441h2, d80Var.m2196b());
                    String strM2196b = d80Var.m2196b();
                    strM2196b.getClass();
                    Intent launchIntentForPackage = BPackageManager.get().getLaunchIntentForPackage(strM2196b, iM2441h2);
                    if (launchIntentForPackage == null) {
                        dx2 dx2Var = dx2.f3223a;
                        dx2.m2427l(iM2441h2, d80Var.m2196b());
                        String strM2196b2 = d80Var.m2196b();
                        strM2196b2.getClass();
                        launchIntentForPackage = BPackageManager.get().getLaunchIntentForPackage(strM2196b2, iM2441h2);
                    }
                    if (launchIntentForPackage == null) {
                        e80.INSTANCE.m2613e(context, d80Var.m2196b());
                        ks0Var.runOnUiThread(new x70(ks0Var, d80Var.m2195a() + " is not installed anymore. Install it again.", 0));
                    } else {
                        File file5 = C0661nz.f8742a;
                        C0661nz.m5704B(context, d80Var.m2196b(), d80Var.m2195a(), "developer");
                        GameSpaceCore gameSpaceCore = GameSpaceCore.get();
                        gameSpaceCore.getClass();
                        gameSpaceCore.startActivity(launchIntentForPackage, iM2441h2);
                        try {
                            Thread.sleep(1500L);
                            break;
                        } catch (InterruptedException unused2) {
                        }
                    }
                    s31Var.m7180G();
                    z = false;
                } catch (Throwable th6) {
                    try {
                        File file6 = C0661nz.f8742a;
                        context.getClass();
                        C0661nz.m5742s(context, "LAUNCH", "Developer launch failed: " + d80Var.m2195a() + " (" + d80Var.m2196b() + ")", th6);
                        String strExplain = EngineBoot.INSTANCE.explain(th6);
                        StringBuilder sb = new StringBuilder("Launch failed: ");
                        sb.append(strExplain);
                        z = false;
                        ks0Var.runOnUiThread(new x70(ks0Var, sb.toString(), 0));
                    } catch (Throwable th7) {
                        s31Var.m7180G();
                        AbstractC0694on.f9876p = false;
                        throw th7;
                    }
                    break;
                }
                AbstractC0694on.f9876p = z;
                return fu2.f4218a;
            case 1:
                by0.m1226A("dev-slot", new y70(this.f14762b, this.f14763c, this.f14764d, this.f14765e, this.f14766f, this.f14767m, this.f14768n, 2), 23);
                return fu2.f4218a;
            default:
                Context context2 = this.f14762b;
                final ks0 ks0Var2 = this.f14763c;
                final s31 s31Var2 = this.f14764d;
                final d80 d80Var2 = this.f14765e;
                final r70 r70Var3 = this.f14766f;
                final String str6 = this.f14767m;
                final String str7 = this.f14768n;
                try {
                    Handler handler2 = w70.f13731a;
                    context2.getClass();
                    iM2441h = dx2.f3223a.m2441h(context2);
                    break;
                } catch (Throwable th8) {
                    File file7 = C0661nz.f8742a;
                    context2.getClass();
                    C0661nz.m5742s(context2, "LAUNCH", "Could not open the developer slot", th8);
                    iM2441h = -1;
                }
                final int i = iM2441h;
                ks0Var2.runOnUiThread(new Runnable() { // from class: b80
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i2 = i;
                        s31 s31Var3 = s31Var2;
                        ks0 ks0Var3 = ks0Var2;
                        d80 d80Var3 = d80Var2;
                        r70 r70Var4 = r70Var3;
                        String str8 = str6;
                        String str9 = str7;
                        if (i2 >= 0) {
                            kz0.m4904a(ks0Var3, i2, s31Var3, new c80(ks0Var3, d80Var3, r70Var4, str8, str9, s31Var3, 0), new C0294e(6));
                            return;
                        }
                        s31Var3.m7180G();
                        ks0Var3.runOnUiThread(new x70(ks0Var3, "Could not open the developer slot", 0));
                        AbstractC0694on.f9876p = false;
                    }
                });
                return fu2.f4218a;
        }
    }

    public /* synthetic */ y70(Context context, ks0 ks0Var, s31 s31Var, d80 d80Var, r70 r70Var, String str, String str2, int i) {
        this.f14761a = i;
        this.f14762b = context;
        this.f14763c = ks0Var;
        this.f14764d = s31Var;
        this.f14765e = d80Var;
        this.f14766f = r70Var;
        this.f14767m = str;
        this.f14768n = str2;
    }
}
