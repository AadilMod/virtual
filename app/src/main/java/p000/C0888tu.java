package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: tu */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0888tu implements d12 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12532a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12533b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f12534c;

    public /* synthetic */ C0888tu(int i, Object obj, Object obj2) {
        this.f12532a = i;
        this.f12533b = obj;
        this.f12534c = obj2;
    }

    @Override // p000.d12
    public final Object get() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        int i = this.f12532a;
        boolean z = true;
        Object obj = this.f12534c;
        Object obj2 = this.f12533b;
        switch (i) {
            case 0:
                C0925uu c0925uu = (C0925uu) obj2;
                C0083bu c0083bu = (C0083bu) obj;
                InterfaceC0813ru interfaceC0813ru = c0083bu.f1452f;
                C0865t7 c0865t7 = new C0865t7();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                Set<g70> set = c0083bu.f1449c;
                Set set2 = c0083bu.f1453g;
                for (g70 g70Var : set) {
                    int i2 = g70Var.f4383c;
                    int i3 = g70Var.f4382b;
                    boolean z2 = i2 == 0 ? z : false;
                    d22 d22Var = g70Var.f4381a;
                    if (z2) {
                        if (i3 == 2) {
                            hashSet4.add(d22Var);
                        } else {
                            hashSet.add(d22Var);
                        }
                    } else if (i2 == 2) {
                        hashSet3.add(d22Var);
                    } else if (i3 == 2) {
                        hashSet5.add(d22Var);
                    } else {
                        hashSet2.add(d22Var);
                    }
                    z = true;
                }
                if (!set2.isEmpty()) {
                    hashSet.add(d22.m2178a(s12.class));
                }
                c0865t7.f12272a = Collections.unmodifiableSet(hashSet);
                c0865t7.f12273b = Collections.unmodifiableSet(hashSet2);
                c0865t7.f12274c = Collections.unmodifiableSet(hashSet3);
                c0865t7.f12275d = Collections.unmodifiableSet(hashSet4);
                c0865t7.f12276e = Collections.unmodifiableSet(hashSet5);
                c0865t7.f12277f = c0925uu;
                return interfaceC0813ru.mo167q(c0865t7);
            case 1:
                return new a21((Context) obj2, (String) obj);
            default:
                hm0 hm0Var = (hm0) obj2;
                String strM3765g = hm0Var.m3765g();
                d20 d20Var = new d20();
                Context contextCreateDeviceProtectedStorageContext = ((Context) obj).createDeviceProtectedStorageContext();
                SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:".concat(strM3765g), 0);
                if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
                    z = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
                } else {
                    try {
                        PackageManager packageManager = contextCreateDeviceProtectedStorageContext.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextCreateDeviceProtectedStorageContext.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                            z = applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
                        }
                        break;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                d20Var.f2832a = z;
                return d20Var;
        }
    }
}
