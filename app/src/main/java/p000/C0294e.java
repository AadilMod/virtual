package p000;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.aadil.virtual.helper.AadilGuest;
import com.aadil.virtual.helper.NativeBridge;
import com.aadil.virtual.helper.VaCaller;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.internal._UtilJvmKt;

/* JADX INFO: renamed from: e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0294e implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3265a;

    public /* synthetic */ C0294e(int i) {
        this.f3265a = i;
    }

    @Override // p000.tt0
    public final Object invoke() throws NoSuchFieldException {
        Application application;
        rm0 rm0VarM7316a;
        int i = 0;
        switch (this.f3265a) {
            case 0:
                Set set = AadilGuest.f1805a;
                return Class.forName("android.app.ActivityThread").getMethod("currentApplication", null);
            case 1:
                Set set2 = AadilGuest.f1805a;
                long jCurrentTimeMillis = System.currentTimeMillis() + 60000;
                while (System.currentTimeMillis() < jCurrentTimeMillis) {
                    try {
                        Object objInvoke = ((Method) AadilGuest.f1809e.m4182a()).invoke(null, null);
                        application = objInvoke instanceof Application ? (Application) objInvoke : null;
                        break;
                    } catch (Throwable unused) {
                    }
                    if (application == null || mb1.m5298b(application.getPackageName(), "com.aadil.virtual")) {
                        try {
                            Thread.sleep(20L);
                        } catch (InterruptedException unused2) {
                        }
                    } else if (!AadilGuest.f1805a.contains(application.getPackageName())) {
                        File file = AadilGuest.f1808d;
                        if (file != null) {
                            File file2 = C0661nz.f8742a;
                            C0661nz.m5737n(file, application.getPackageName());
                        }
                        application.registerActivityLifecycleCallbacks(new C0368g(application, i));
                    }
                    return fu2.f4218a;
                }
                File file3 = AadilGuest.f1808d;
                if (file3 != null) {
                    File file4 = C0661nz.f8742a;
                    C0661nz.m5707E(file3);
                    C0661nz.m5721S(file3, "GAME PROCESS", "The game did not start inside the app within 60 s (its process may have died early)", null);
                }
                return fu2.f4218a;
            case 2:
                Set set3 = AadilGuest.f1805a;
                System.loadLibrary("Aadil");
                return fu2.f4218a;
            case 3:
                AbstractC0895u0 abstractC0895u0 = p32.f10125a;
                return Integer.valueOf(p32.f10125a.mo3725a().nextInt(2147418112) + 65536);
            case 4:
                hm0 hm0VarM3758e = hm0.m3758e();
                hm0VarM3758e.m3763b();
                String strM5071l = hm0VarM3758e.f5068c.f13460c;
                if (strM5071l == null) {
                    hm0VarM3758e.m3763b();
                    if (hm0VarM3758e.f5068c.f13465h == null) {
                        throw new v30("Failed to get FirebaseDatabase instance: Can't determine Firebase Database URL. Be sure to include a Project ID in your configuration.");
                    }
                    StringBuilder sb = new StringBuilder("https://");
                    hm0VarM3758e.m3763b();
                    strM5071l = li2.m5071l(sb, hm0VarM3758e.f5068c.f13465h, "-default-rtdb.firebaseio.com");
                }
                synchronized (rm0.class) {
                    if (TextUtils.isEmpty(strM5071l)) {
                        throw new v30("Failed to get FirebaseDatabase instance: Specify DatabaseURL within FirebaseApp or from your getInstance() call.");
                    }
                    sm0 sm0Var = (sm0) hm0VarM3758e.m3764c(sm0.class);
                    do0.m2307j(sm0Var, "Firebase Database component is not present.");
                    zv1 zv1VarM5314v = mb1.m5314v(strM5071l);
                    if (!zv1VarM5314v.f15750b.isEmpty()) {
                        throw new v30("Specified Database URL '" + strM5071l + "' is invalid. It should point to the root of a Firebase Database but it includes a path: " + zv1VarM5314v.f15750b.toString());
                    }
                    rm0VarM7316a = sm0Var.m7316a(zv1VarM5314v.f15749a);
                }
                try {
                    rm0VarM7316a.m7051c();
                    break;
                } catch (Exception unused3) {
                }
                b40.INSTANCE.getClass();
                int i2 = 15;
                rm0VarM7316a.m7050b(".info/connected").m8722a(new w11(i2));
                rm0VarM7316a.m7050b(".info/serverTimeOffset").m8722a(new po2(i2));
                return rm0VarM7316a;
            case 5:
                return new Handler(Looper.getMainLooper());
            case 6:
                AbstractC0694on.f9876p = false;
                return fu2.f4218a;
            case 7:
                AbstractC0694on.f9876p = false;
                return fu2.f4218a;
            case 8:
                return Class.forName("android.view.WindowManagerGlobal").getMethod("getInstance", null).invoke(null, null);
            case 9:
                Field declaredField = Class.forName("android.view.WindowManagerGlobal").getDeclaredField("mViews");
                declaredField.setAccessible(true);
                return declaredField;
            case 10:
                Field declaredField2 = Class.forName("android.view.WindowManagerGlobal").getDeclaredField("mParams");
                declaredField2.setAccessible(true);
                return declaredField2;
            case 11:
                try {
                    return ye3.m8839g("M20,8h-2.81c-0.45,-0.78 -1.07,-1.45 -1.82,-1.96L17,4.41 15.59,3l-2.17,2.17C12.96,5.06 12.49,5 12,5c-0.49,0 -0.96,0.06 -1.41,0.17L8.41,3 7,4.41l1.62,1.63C7.88,6.55 7.26,7.22 6.81,8L4,8v2h2.09c-0.05,0.33 -0.09,0.66 -0.09,1v1L4,12v2h2v1c0,0.34 0.04,0.67 0.09,1L4,16v2h2.81c1.04,1.79 2.97,3 5.19,3s4.15,-1.21 5.19,-3L20,18v-2h-2.09c0.05,-0.33 0.09,-0.66 0.09,-1v-1h2v-2h-2v-1c0,-0.34 -0.04,-0.67 -0.09,-1L20,10L20,8zM14,16h-4v-2h4v2zM14,12h-4v-2h4v2z");
                } catch (Throwable unused4) {
                    return null;
                }
            case 12:
                try {
                    return ye3.m8839g("M6,19c0,1.1 0.9,2 2,2h8c1.1,0 2,-0.9 2,-2V7H6v12zM19,4h-3.5l-1,-1h-5l-1,1H5v2h14V4z");
                } catch (Throwable unused5) {
                    return null;
                }
            case 13:
                by0.f1489g = false;
                return fu2.f4218a;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                by0.f1489g = false;
                return fu2.f4218a;
            case 15:
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                timeUnit.getClass();
                builder.f9290s = _UtilJvmKt.m6003b(15L);
                timeUnit.getClass();
                builder.f9291t = _UtilJvmKt.m6003b(60L);
                builder.f9280i = true;
                builder.f9281j = true;
                return new OkHttpClient(builder);
            case 16:
                return fu2.f4218a;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return VaCaller.currentPkg_delegate$lambda$0();
            default:
                return VaCaller.launcherPkg_delegate$lambda$0();
        }
    }
}
