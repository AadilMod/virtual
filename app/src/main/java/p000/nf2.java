package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.widget.Toast;
import com.aadil.virtual.data.model.AppLinks;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nf2 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8443a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pf2 f8444b;

    public /* synthetic */ nf2(pf2 pf2Var, int i) {
        this.f8443a = i;
        this.f8444b = pf2Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        String str;
        int i = this.f8443a;
        int i2 = 6;
        final int i3 = 0;
        String strConcat = null;
        strConcat = null;
        fu2 fu2Var = fu2.f4218a;
        final pf2 pf2Var = this.f8444b;
        switch (i) {
            case 0:
                C0598m9.INSTANCE.getClass();
                AppLinks appLinksM5277i = C0598m9.m5277i();
                String strResolve = appLinksM5277i.resolve(appLinksM5277i.getApp());
                if (al2.m260O(strResolve)) {
                    Toast.makeText(pf2Var.m3841R(), "Share link not available", 0).show();
                } else {
                    Intent intentPutExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", "Download Aadil Virtual app and play your favorite game mod: ".concat(strResolve));
                    intentPutExtra.getClass();
                    pf2Var.m3845V(Intent.createChooser(intentPutExtra, "Share"));
                }
                return fu2Var;
            case 1:
                ae0.m158j(pf2Var.m3840Q(), "gavel", "Developer Request", "If you are a game developer and want your game's mod removed from this app, send us an app removal request.", "Please email us from your official developer or company email address, so we can verify you.\n\nOur email: gameraadilmods@gmail.com", new C0829s9("Send email", new C0987wi(pf2Var.m3841R(), i2)), null, "Close", null, null, null, 16192);
                return fu2Var;
            case 2:
                String str2 = "-";
                Context contextM3841R = pf2Var.m3841R();
                try {
                    String str3 = contextM3841R.getPackageManager().getPackageInfo(contextM3841R.getPackageName(), 0).versionName;
                    if (str3 != null) {
                        str2 = str3;
                    }
                } catch (Exception unused) {
                }
                ae0.m158j(pf2Var.m3840Q(), "info", "App information", "Aadil Virtual runs your games in a separate virtual space.", "Version: " + str2 + "\nVersion code: " + do0.m2295I(contextM3841R) + "\nDeveloper: Aadil Mods", null, null, "Close", null, null, null, 16224);
                return fu2Var;
            case 3:
                ks0 ks0VarM3840Q = pf2Var.m3840Q();
                va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
                if (va3VarM1721e != null && (str = va3VarM1721e.f13240b.f4868f) != null) {
                    strConcat = "Signed in as ".concat(str);
                }
                ae0.m158j(ks0VarM3840Q, "logout", "Sign out?", "You won't be able to install or launch games until you sign in again.", strConcat, new C0829s9("Sign out", new nf2(pf2Var, 11)), null, "Cancel", null, null, null, 15936);
                return fu2Var;
            case 4:
                ks0 ks0VarM3840Q2 = pf2Var.m3840Q();
                ae0.m158j(ks0VarM3840Q2, "exit_to_app", "Exit app?", "The app will close and all running games will be stopped.", null, new C0829s9("Exit", new C0288du(ks0VarM3840Q2, 6)), null, "Cancel", null, null, null, 15952);
                return fu2Var;
            case 5:
                ks0 ks0VarM3852m = pf2Var.m3852m();
                MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                if (mainActivity != null) {
                    mainActivity.m1486s(new i01(), "gms");
                }
                return fu2Var;
            case 6:
                final Context contextM3841R2 = pf2Var.m3841R();
                List list = pf2Var.f10308i0;
                kz1.INSTANCE.getClass();
                final int iIndexOf = list.indexOf(kz1.m4908c(contextM3841R2));
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
                ks0 ks0VarM3840Q3 = pf2Var.m3840Q();
                List list2 = pf2Var.f10309j0;
                ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(list2, 10));
                for (Object obj : list2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        AbstractC0654ns.m5684G();
                        throw null;
                    }
                    String strM5067h = (String) obj;
                    if (i3 == iIndexOf) {
                        strM5067h = li2.m5067h("✓  ", strM5067h);
                    }
                    arrayList.add(new C0829s9(strM5067h, new tt0() { // from class: of2
                        @Override // p000.tt0
                        public final Object invoke() {
                            int i5 = i3;
                            if (i5 != iIndexOf) {
                                kz1 kz1Var = kz1.INSTANCE;
                                String str4 = (String) pf2Var.f10308i0.get(i5);
                                kz1Var.getClass();
                                str4.getClass();
                                Context context = contextM3841R2;
                                context.getApplicationContext().getSharedPreferences("app_prefs", 0).edit().putString("theme", str4).apply();
                                kz1.m4906a(context);
                            }
                            return fu2.f4218a;
                        }
                    }));
                    i3 = i4;
                }
                ae0.m158j(ks0VarM3840Q3, "brightness_6", "Theme", "Choose how the app looks.", null, null, null, "Cancel", arrayList, null, null, 15728);
                return fu2Var;
            case 7:
                ks0 ks0VarM3852m2 = pf2Var.m3852m();
                MainActivity mainActivity2 = ks0VarM3852m2 instanceof MainActivity ? (MainActivity) ks0VarM3852m2 : null;
                if (mainActivity2 != null) {
                    int i5 = MainActivity.f1823M;
                    mainActivity2.m1485r("feature", null, null);
                }
                return fu2Var;
            case 8:
                ks0 ks0VarM3852m3 = pf2Var.m3852m();
                MainActivity mainActivity3 = ks0VarM3852m3 instanceof MainActivity ? (MainActivity) ks0VarM3852m3 : null;
                if (mainActivity3 != null) {
                    int i6 = MainActivity.f1823M;
                    mainActivity3.m1485r("problem", null, null);
                }
                return fu2Var;
            case 9:
                ks0 ks0VarM3852m4 = pf2Var.m3852m();
                MainActivity mainActivity4 = ks0VarM3852m4 instanceof MainActivity ? (MainActivity) ks0VarM3852m4 : null;
                if (mainActivity4 != null) {
                    mainActivity4.m1486s(new C0257cz(), "crashlog");
                }
                return fu2Var;
            case 10:
                kz1 kz1Var = kz1.INSTANCE;
                Context contextM3841R3 = pf2Var.m3841R();
                kz1Var.getClass();
                contextM3841R3.getApplicationContext().getSharedPreferences("app_prefs", 0).edit().putBoolean("developer_mode", true).apply();
                ks0 ks0VarM3852m5 = pf2Var.m3852m();
                MainActivity mainActivity5 = ks0VarM3852m5 instanceof MainActivity ? (MainActivity) ks0VarM3852m5 : null;
                if (mainActivity5 != null) {
                    mainActivity5.m1488u();
                }
                pf2Var.m6474Y();
                return fu2Var;
            case 11:
                Context applicationContext = pf2Var.m3841R().getApplicationContext();
                FirebaseAuth.getInstance().m1723g();
                applicationContext.getClass();
                C0079bq c0079bq = new C0079bq();
                Executor executorM7925e = Build.VERSION.SDK_INT >= 28 ? AbstractC0940v8.m7925e(applicationContext) : new ExecutorC0674ob(new Handler(applicationContext.getMainLooper()), 1);
                executorM7925e.getClass();
                sg1 sg1Var = new sg1(10);
                d00 d00VarM4616a = k00.m4616a(new k00(applicationContext), "androidx.credentials.TYPE_CLEAR_CREDENTIAL_STATE");
                if (d00VarM4616a == null) {
                    new C1105zp();
                } else {
                    d00VarM4616a.onClearCredential(c0079bq, null, executorM7925e, sg1Var);
                }
                return fu2Var;
            case 12:
                pf2Var.m6474Y();
                return fu2Var;
            case 13:
                ks0 ks0VarM3852m6 = pf2Var.m3852m();
                MainActivity mainActivity6 = ks0VarM3852m6 instanceof MainActivity ? (MainActivity) ks0VarM3852m6 : null;
                if (mainActivity6 != null) {
                    int i7 = MainActivity.f1823M;
                    mainActivity6.m1484q(null);
                }
                return fu2Var;
            default:
                ks0 ks0VarM3852m7 = pf2Var.m3852m();
                MainActivity mainActivity7 = ks0VarM3852m7 instanceof MainActivity ? (MainActivity) ks0VarM3852m7 : null;
                if (mainActivity7 != null) {
                    mainActivity7.m1484q("help");
                }
                return fu2Var;
        }
    }
}
