package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k00 implements fo1 {

    /* JADX INFO: renamed from: a */
    public final Context f6465a;

    public /* synthetic */ k00(Context context) {
        this.f6465a = context;
    }

    /* JADX INFO: renamed from: a */
    public static d00 m4616a(k00 k00Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return k00Var.m4617b();
        }
        if (obj instanceof vw0) {
            for (gx0 gx0Var : ((vw0) obj).f13629a) {
            }
        }
        Context context = k00Var.f6465a;
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return k00Var.m4617b();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            n00 n00Var = new n00(context);
            n00 n00Var2 = n00Var.isAvailableOnDevice() ? n00Var : null;
            return n00Var2 == null ? k00Var.m4617b() : n00Var2;
        }
        if (i <= 33) {
            return k00Var.m4617b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public d00 m4617b() throws PackageManager.NameNotFoundException {
        String string;
        Context context = this.f6465a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        List listM5442b0 = AbstractC0617ms.m5442b0(arrayList);
        if (listM5442b0.isEmpty()) {
            return null;
        }
        Iterator it = listM5442b0.iterator();
        d00 d00Var = null;
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                objNewInstance.getClass();
                d00 d00Var2 = (d00) objNewInstance;
                if (!d00Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (d00Var != null) {
                        return null;
                    }
                    d00Var = d00Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return d00Var;
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return new zk1(this.f6465a, 1);
    }
}
