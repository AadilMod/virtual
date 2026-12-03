package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.aadil.virtual.ui.fragments.mods.AppData;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jv0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ks0 f6411a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppData f6412b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f6413c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f6414d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f6415e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f6416f;

    public /* synthetic */ jv0(ks0 ks0Var, AppData appData, String str, boolean z, boolean z2, String str2) {
        this.f6411a = ks0Var;
        this.f6412b = appData;
        this.f6413c = str;
        this.f6414d = z;
        this.f6415e = z2;
        this.f6416f = str2;
    }

    @Override // p000.tt0
    public final Object invoke() {
        Long lValueOf;
        final AppData appData = this.f6412b;
        String packageName = appData.getPackageName();
        packageName.getClass();
        final ks0 ks0Var = this.f6411a;
        PackageInfo packageInfoM8846o = ye3.m8846o(ks0Var, packageName);
        if (packageInfoM8846o == null) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(Build.VERSION.SDK_INT >= 28 ? packageInfoM8846o.getLongVersionCode() : packageInfoM8846o.versionCode);
        }
        String packageName2 = appData.getPackageName();
        packageName2.getClass();
        PackageInfo packageInfoM8846o2 = ye3.m8846o(ks0Var, packageName2);
        String str = packageInfoM8846o2 != null ? packageInfoM8846o2.versionName : null;
        final boolean z = this.f6414d;
        final boolean z2 = this.f6415e;
        final String str2 = this.f6416f;
        po2.m6538L(ks0Var, appData, lValueOf, this.f6413c, str, new tt0() { // from class: kv0
            @Override // p000.tt0
            public final Object invoke() {
                final boolean z3 = z2;
                String str3 = z3 ? "system_update" : "download";
                String str4 = z3 ? "Updating" : "Installing";
                final AppData appData2 = appData;
                String name = appData2.getName();
                ks0 ks0Var2 = ks0Var;
                lv0 lv0Var = new lv0(ay0.m746P(ks0Var2, str3, str4, name, "Please wait, this can take a moment"), ks0Var2, appData2, str2, 0);
                final boolean z4 = z;
                zv0.m9275a(ks0Var2, appData2, lv0Var, new ju0() { // from class: yv0
                    @Override // p000.ju0
                    public final Object invoke(Object obj, Object obj2) throws IOException {
                        Context context = (Context) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        context.getClass();
                        AppData appData3 = appData2;
                        String packageName3 = appData3.getPackageName();
                        String strM8399w = wx0.m8399w(context, packageName3, z4, z3);
                        if (strM8399w != null) {
                            return strM8399w;
                        }
                        dx2 dx2Var = dx2.f3223a;
                        if (dx2.m2427l(iIntValue, packageName3)) {
                            boolean zM5298b = mb1.m5298b(ye3.m8823A(context, packageName3, appData3.getSignature()), Boolean.FALSE);
                            h61.INSTANCE.getClass();
                            h61.m3634h(appData3, zM5298b);
                            return null;
                        }
                        return "Could not install " + packageName3 + " into slot " + iIntValue;
                    }
                });
                return fu2.f4218a;
            }
        });
        return fu2.f4218a;
    }
}
