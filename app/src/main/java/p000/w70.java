package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class w70 {

    /* JADX INFO: renamed from: a */
    public static final Handler f13731a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static String m8146a(Context context, v70 v70Var, int i) throws IOException {
        try {
            dx2 dx2Var = dx2.f3223a;
            dx2.m2431p(i, v70Var.f13191a);
        } catch (Throwable unused) {
        }
        String strM8399w = wx0.m8399w(context, v70Var.f13191a, false, true);
        if (strM8399w != null) {
            return strM8399w;
        }
        dx2 dx2Var2 = dx2.f3223a;
        if (!dx2.m2427l(i, v70Var.f13191a)) {
            return "Could not install " + v70Var.f13192b + " into slot " + i;
        }
        e80 e80Var = e80.INSTANCE;
        d80 d80Var = new d80(v70Var.f13191a, v70Var.f13192b);
        synchronized (e80Var) {
            try {
                List listM2612d = e80Var.m2612d(context);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM2612d) {
                    if (!mb1.m5298b(((d80) obj).m2196b(), d80Var.m2196b())) {
                        arrayList.add(obj);
                    }
                }
                e80.m2610g(context, AbstractC0617ms.m5434T(arrayList, d80Var));
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static List m8147b(Context context) {
        context.getClass();
        PackageManager packageManager = context.getPackageManager();
        int i = 0;
        List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(0);
        installedApplications.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : installedApplications) {
            ApplicationInfo applicationInfo = (ApplicationInfo) obj;
            if ((applicationInfo.flags & 1) == 0 && !mb1.m5298b(applicationInfo.packageName, context.getPackageName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC0699os.m6302H(arrayList, 10));
        int size = arrayList.size();
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            ApplicationInfo applicationInfo2 = (ApplicationInfo) obj2;
            String str = applicationInfo2.packageName;
            str.getClass();
            arrayList2.add(new v70(str, packageManager.getApplicationLabel(applicationInfo2).toString()));
        }
        return AbstractC0617ms.m5437W(arrayList2, new kj2(9));
    }

    /* JADX INFO: renamed from: c */
    public static void m8148c(Context context, String str, vt0 vt0Var, vt0 vt0Var2) {
        Context applicationContext = context.getApplicationContext();
        e80.INSTANCE.getClass();
        e80.m2611h(str, true);
        by0.m1226A("dev-install", new C0966vy((mu0) vt0Var2, applicationContext, str, vt0Var, 1), 23);
    }
}
