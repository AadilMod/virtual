package p000;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.BitSet;

/* JADX INFO: renamed from: r6 */
/* JADX INFO: loaded from: classes.dex */
public final class C0789r6 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11375a;

    /* JADX INFO: renamed from: b */
    public final Object f11376b;

    public C0789r6(o51 o51Var, C0751q6 c0751q6) {
        this.f11375a = 0;
        this.f11376b = c0751q6;
    }

    @Override // p000.e12
    public final Object get() {
        Signature[] signatureArr;
        Signature signature;
        int i = this.f11375a;
        Object obj = this.f11376b;
        switch (i) {
            case 0:
                return new C0616mr((z42) ((C0751q6) obj).get());
            case 1:
                Application application = (Application) ((my0) obj).f8105b;
                zx0.m9290f(application);
                return application;
            case 2:
                eh1 eh1Var = fn1.f4069d;
                BitSet bitSet = cn1.f1766d;
                an1 an1Var = new an1("X-Goog-Api-Key", eh1Var);
                an1 an1Var2 = new an1("X-Android-Package", eh1Var);
                an1 an1Var3 = new an1("X-Android-Cert", eh1Var);
                fn1 fn1Var = new fn1();
                hm0 hm0Var = (hm0) ((my0) obj).f8105b;
                hm0Var.m3763b();
                Context context = hm0Var.f5066a;
                String packageName = context.getPackageName();
                hm0Var.m3763b();
                fn1Var.m3111f(an1Var, hm0Var.f5068c.f13458a);
                fn1Var.m3111f(an1Var2, packageName);
                hm0Var.m3763b();
                String strM5334c = null;
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
                    if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length != 0 && (signature = signatureArr[0]) != null) {
                        strM5334c = C0605mg.f7764e.m5337h().m5334c(MessageDigest.getInstance("SHA1").digest(signature.toByteArray()));
                    }
                    break;
                } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
                }
                if (strM5334c != null) {
                    fn1Var.m3111f(an1Var3, strM5334c);
                }
                return fn1Var;
            default:
                return obj;
        }
    }

    public /* synthetic */ C0789r6(Object obj, int i) {
        this.f11375a = i;
        this.f11376b = obj;
    }
}
