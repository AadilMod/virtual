package com.aadil.virtual.ui.activities.mainactivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.aadil.virtual.R;
import com.aadil.virtual.helper.AppExitService;
import com.aadil.virtual.helper.RemoteLib;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.json.JSONObject;
import p000.AbstractActivityC1012x6;
import p000.C0093c4;
import p000.C0097c8;
import p000.C0410h4;
import p000.C0545ku;
import p000.C0641nf;
import p000.C0650no;
import p000.C0661nz;
import p000.C0933v1;
import p000.C1015x9;
import p000.C1084z4;
import p000.at0;
import p000.bo0;
import p000.do0;
import p000.fz2;
import p000.h61;
import p000.hs0;
import p000.kz1;
import p000.mb1;
import p000.nv0;
import p000.p41;
import p000.pf2;
import p000.rd0;
import p000.t12;
import p000.tt0;
import p000.u12;
import p000.uj0;
import p000.x03;
import p000.xk1;
import p000.xy2;
import p000.yg1;
import p000.z10;
import p000.zs0;
import p000.zx0;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends AbstractActivityC1012x6 {

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ int f1823M = 0;

    /* JADX INFO: renamed from: G */
    public C0097c8 f1824G;

    /* JADX INFO: renamed from: H */
    public final nv0 f1825H;

    /* JADX INFO: renamed from: I */
    public final yg1 f1826I;

    /* JADX INFO: renamed from: J */
    public final C0410h4 f1827J;

    /* JADX INFO: renamed from: K */
    public boolean f1828K;

    /* JADX INFO: renamed from: L */
    public final yg1 f1829L;

    /* JADX WARN: Type inference failed for: r0v1, types: [yg1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [yg1] */
    public MainActivity() {
        int i = 2;
        this.f1825H = new nv0(this, i);
        final int i2 = 0;
        this.f1826I = new tt0(this) { // from class: yg1

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MainActivity f14964b;

            {
                this.f14964b = this;
            }

            @Override // p000.tt0
            public final Object invoke() {
                int i3 = i2;
                fu2 fu2Var = fu2.f4218a;
                MainActivity mainActivity = this.f14964b;
                switch (i3) {
                    case 0:
                        int i4 = MainActivity.f1823M;
                        Context applicationContext = mainActivity.getApplicationContext();
                        applicationContext.getClass();
                        xk1.m8569D(applicationContext);
                        return fu2Var;
                    default:
                        int i5 = MainActivity.f1823M;
                        mainActivity.m1488u();
                        if (!mainActivity.f1828K) {
                            mainActivity.f1828K = true;
                            if (FirebaseAuth.getInstance().m1721e() != null) {
                                h61.INSTANCE.getClass();
                                if (h61.m3633g() > 0) {
                                    C0097c8 c0097c8 = mainActivity.f1824G;
                                    if (c0097c8 == null) {
                                        mb1.m5284A("binding");
                                        throw null;
                                    }
                                    if (((BottomNavigationView) c0097c8.f1599b).getSelectedItemId() == R.id.nav_games) {
                                        C0097c8 c0097c9 = mainActivity.f1824G;
                                        if (c0097c9 == null) {
                                            mb1.m5284A("binding");
                                            throw null;
                                        }
                                        ((BottomNavigationView) c0097c9.f1599b).setSelectedItemId(R.id.nav_installed);
                                    }
                                }
                            }
                        }
                        return fu2Var;
                }
            }
        };
        C0093c4 c0093c4 = new C0093c4(i);
        p41 p41Var = new p41(20);
        C0545ku c0545ku = this.f8043o;
        c0545ku.getClass();
        this.f1827J = c0545ku.m4869d("activity_rq#" + this.f8042n.getAndIncrement(), this, c0093c4, p41Var);
        final int i3 = 1;
        this.f1829L = new tt0(this) { // from class: yg1

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MainActivity f14964b;

            {
                this.f14964b = this;
            }

            @Override // p000.tt0
            public final Object invoke() {
                int i4 = i3;
                fu2 fu2Var = fu2.f4218a;
                MainActivity mainActivity = this.f14964b;
                switch (i4) {
                    case 0:
                        int i5 = MainActivity.f1823M;
                        Context applicationContext = mainActivity.getApplicationContext();
                        applicationContext.getClass();
                        xk1.m8569D(applicationContext);
                        return fu2Var;
                    default:
                        int i6 = MainActivity.f1823M;
                        mainActivity.m1488u();
                        if (!mainActivity.f1828K) {
                            mainActivity.f1828K = true;
                            if (FirebaseAuth.getInstance().m1721e() != null) {
                                h61.INSTANCE.getClass();
                                if (h61.m3633g() > 0) {
                                    C0097c8 c0097c8 = mainActivity.f1824G;
                                    if (c0097c8 == null) {
                                        mb1.m5284A("binding");
                                        throw null;
                                    }
                                    if (((BottomNavigationView) c0097c8.f1599b).getSelectedItemId() == R.id.nav_games) {
                                        C0097c8 c0097c9 = mainActivity.f1824G;
                                        if (c0097c9 == null) {
                                            mb1.m5284A("binding");
                                            throw null;
                                        }
                                        ((BottomNavigationView) c0097c9.f1599b).setSelectedItemId(R.id.nav_installed);
                                    }
                                }
                            }
                        }
                        return fu2Var;
                }
            }
        };
    }

    @Override // p000.ks0, p000.AbstractActivityC0619mu, p000.AbstractActivityC0582lu, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean zIsDirectory;
        kz1.INSTANCE.getClass();
        kz1.m4906a(this);
        super.onCreate(bundle);
        if (FirebaseAuth.getInstance().m1721e() == null || RemoteLib.INSTANCE.getLoadedAtStart()) {
            try {
                String str = getApplicationInfo().dataDir;
                zIsDirectory = str == null ? false : new File(str, "helper").isDirectory();
            } catch (Throwable unused) {
            }
            if (!zIsDirectory) {
                try {
                    startService(new Intent(this, (Class<?>) AppExitService.class));
                } catch (Throwable th) {
                    File file = C0661nz.f8742a;
                    C0661nz.m5742s(this, "ENGINE", "Could not start the exit service", th);
                }
                h61.INSTANCE.getClass();
                h61.m3630d(this);
                Context applicationContext = getApplicationContext();
                applicationContext.getClass();
                xk1.m8595m(applicationContext);
                if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    SharedPreferences sharedPreferences = getSharedPreferences("app_prefs", 0);
                    if (!sharedPreferences.getBoolean("asked_notifications", false)) {
                        sharedPreferences.edit().putBoolean("asked_notifications", true).apply();
                        this.f1827J.mo1190a("android.permission.POST_NOTIFICATIONS");
                    }
                }
                rd0.m6951b(this);
                View viewInflate = getLayoutInflater().inflate(R.layout.activity_main, (ViewGroup) null, false);
                int i = R.id.bottomNav;
                BottomNavigationView bottomNavigationView = (BottomNavigationView) zx0.m9291g(viewInflate, R.id.bottomNav);
                if (bottomNavigationView != null) {
                    i = R.id.fragmentContainer;
                    if (((FrameLayout) zx0.m9291g(viewInflate, R.id.fragmentContainer)) != null) {
                        i = R.id.overlayContainer;
                        if (((FrameLayout) zx0.m9291g(viewInflate, R.id.overlayContainer)) != null) {
                            FrameLayout frameLayout = (FrameLayout) viewInflate;
                            this.f1824G = new C0097c8(3, bottomNavigationView, frameLayout);
                            setContentView(frameLayout);
                            C0097c8 c0097c8 = this.f1824G;
                            if (c0097c8 == null) {
                                mb1.m5284A("binding");
                                throw null;
                            }
                            FrameLayout frameLayout2 = (FrameLayout) c0097c8.f1600c;
                            p41 p41Var = new p41(21);
                            WeakHashMap weakHashMap = fz2.f4305a;
                            xy2.m8701c(frameLayout2, p41Var);
                            C0097c8 c0097c9 = this.f1824G;
                            if (c0097c9 == null) {
                                mb1.m5284A("binding");
                                throw null;
                            }
                            do0.m2299a((BottomNavigationView) c0097c9.f1599b);
                            C0097c8 c0097c10 = this.f1824G;
                            if (c0097c10 == null) {
                                mb1.m5284A("binding");
                                throw null;
                            }
                            ((BottomNavigationView) c0097c10.f1599b).setOnItemSelectedListener(new C1084z4(this, 29));
                            C0097c8 c0097c11 = this.f1824G;
                            if (c0097c11 == null) {
                                mb1.m5284A("binding");
                                throw null;
                            }
                            ((BottomNavigationView) c0097c11.f1599b).setOnItemReselectedListener(new p41(22));
                            m1488u();
                            this.f1828K = bundle != null;
                            if (bundle == null) {
                                C0097c8 c0097c12 = this.f1824G;
                                if (c0097c12 != null) {
                                    ((BottomNavigationView) c0097c12.f1599b).setSelectedItemId(R.id.nav_games);
                                    return;
                                } else {
                                    mb1.m5284A("binding");
                                    throw null;
                                }
                            }
                            return;
                        }
                    }
                }
                C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
                return;
            }
        }
        startActivity(new Intent(this, (Class<?>) LoginActivity.class).addFlags(268468224));
        finish();
    }

    @Override // p000.AbstractActivityC1012x6, p000.ks0, android.app.Activity
    public final void onDestroy() throws Exception {
        if (isFinishing() && !isChangingConfigurations() && RemoteLib.INSTANCE.getLoadedAtStart()) {
            h61.INSTANCE.getClass();
            new Thread(new bo0(10, h61.m3635i(), getApplicationContext())).start();
        }
        super.onDestroy();
    }

    @Override // p000.AbstractActivityC1012x6, p000.ks0, android.app.Activity
    public final void onStart() {
        super.onStart();
        FirebaseAuth.getInstance().m1720d(this.f1825H);
        C1015x9 c1015x9 = C1015x9.INSTANCE;
        yg1 yg1Var = this.f1829L;
        c1015x9.getClass();
        C1015x9.m8493a(yg1Var);
        x03 x03Var = x03.INSTANCE;
        yg1 yg1Var2 = this.f1826I;
        x03Var.getClass();
        x03.m8435c(yg1Var2);
        Handler handler = t12.f12197a;
        t12.f12198b = new WeakReference(this);
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("push_dialog", 0);
        u12 u12Var = null;
        String string = sharedPreferences.getString("pending", null);
        if (string != null) {
            sharedPreferences.edit().remove("pending").apply();
            try {
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("t");
                strOptString.getClass();
                String strOptString2 = jSONObject.optString("m");
                strOptString2.getClass();
                String strOptString3 = jSONObject.optString("u");
                strOptString3.getClass();
                String strOptString4 = jSONObject.optString("b");
                strOptString4.getClass();
                u12Var = new u12(0, strOptString, strOptString2, strOptString3, strOptString4);
            } catch (Throwable th) {
                File file = C0661nz.f8742a;
                File file2 = C0661nz.f8742a;
                if (file2 != null) {
                    C0661nz.m5721S(file2, "PUSH", "Saved push message could not be read", th);
                }
            }
        }
        if (u12Var != null) {
            t12.m7406a(this, u12Var);
        }
        File file3 = C0661nz.f8742a;
        C0661nz.m5736m(this);
    }

    @Override // p000.AbstractActivityC1012x6, p000.ks0, android.app.Activity
    public final void onStop() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        firebaseAuth.f2394c.remove(this.f1825H);
        C1015x9.INSTANCE.getClass();
        C1015x9.m8500h(this.f1829L);
        x03.INSTANCE.getClass();
        x03.m8440h(this.f1826I);
        t12.f12198b = null;
        super.onStop();
    }

    /* JADX INFO: renamed from: q */
    public final void m1484q(String str) {
        C0650no c0650no = new C0650no();
        Bundle bundle = new Bundle();
        bundle.putString("message", str);
        c0650no.m3844U(bundle);
        m1486s(c0650no, "chat");
    }

    /* JADX INFO: renamed from: r */
    public final void m1485r(String str, String str2, String str3) {
        uj0 uj0Var = new uj0();
        Bundle bundle = new Bundle();
        bundle.putString("type", str);
        bundle.putString("game", str2);
        bundle.putString("package", str3);
        uj0Var.m3844U(bundle);
        m1486s(uj0Var, "feedback");
    }

    /* JADX INFO: renamed from: s */
    public final void m1486s(hs0 hs0Var, String str) {
        at0 at0VarM4864n = m4864n();
        at0VarM4864n.getClass();
        if (at0VarM4864n.m678K() || at0VarM4864n.m673B(str) != null) {
            return;
        }
        C0641nf c0641nf = new C0641nf(at0VarM4864n);
        c0641nf.f8428p = true;
        c0641nf.f8418f = 4099;
        c0641nf.m5617e(R.id.overlayContainer, hs0Var, str);
        if (!c0641nf.f8420h) {
            C0933v1.m7860g("This FragmentTransaction is not allowed to be added to the back stack.");
            return;
        }
        c0641nf.f8419g = true;
        c0641nf.f8421i = str;
        c0641nf.m5616d(false);
    }

    /* JADX INFO: renamed from: t */
    public final void m1487t(int i, boolean z) {
        z10 z10Var;
        ScrollView scrollView;
        if (!m4864n().m678K()) {
            at0 at0VarM4864n = m4864n();
            at0VarM4864n.getClass();
            at0VarM4864n.m718w(new zs0(at0VarM4864n, -1, 1), false);
        }
        C0097c8 c0097c8 = this.f1824G;
        if (c0097c8 == null) {
            mb1.m5284A("binding");
            throw null;
        }
        MenuItem menuItemFindItem = ((BottomNavigationView) c0097c8.f1599b).getMenu().findItem(i);
        if (menuItemFindItem != null && menuItemFindItem.isVisible()) {
            C0097c8 c0097c9 = this.f1824G;
            if (c0097c9 == null) {
                mb1.m5284A("binding");
                throw null;
            }
            ((BottomNavigationView) c0097c9.f1599b).setSelectedItemId(i);
        }
        if (z && i == R.id.nav_settings) {
            hs0 hs0VarM673B = m4864n().m673B("tab_" + i);
            pf2 pf2Var = hs0VarM673B instanceof pf2 ? (pf2) hs0VarM673B : null;
            if (pf2Var == null || (z10Var = pf2Var.f10304e0) == null || (scrollView = (ScrollView) z10Var.f15207f) == null) {
                return;
            }
            scrollView.scrollTo(0, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX INFO: renamed from: u */
    public final void m1488u() {
        boolean z;
        boolean z2 = false;
        boolean z3 = FirebaseAuth.getInstance().m1721e() != null;
        if (z3) {
            kz1.INSTANCE.getClass();
            if (kz1.m4907b(this)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        C0097c8 c0097c8 = this.f1824G;
        if (c0097c8 == null) {
            mb1.m5284A("binding");
            throw null;
        }
        Menu menu = ((BottomNavigationView) c0097c8.f1599b).getMenu();
        menu.getClass();
        MenuItem menuItemFindItem = menu.findItem(R.id.nav_installed);
        if (z3) {
            C1015x9.INSTANCE.getClass();
            if (C1015x9.m8497e()) {
                z2 = true;
            }
        }
        menuItemFindItem.setVisible(z2);
        menu.findItem(R.id.nav_developer).setVisible(z);
        C0097c8 c0097c9 = this.f1824G;
        if (c0097c9 == null) {
            mb1.m5284A("binding");
            throw null;
        }
        MenuItem menuItemFindItem2 = menu.findItem(((BottomNavigationView) c0097c9.f1599b).getSelectedItemId());
        if (menuItemFindItem2 == null || !menuItemFindItem2.isVisible()) {
            C0097c8 c0097c10 = this.f1824G;
            if (c0097c10 != null) {
                ((BottomNavigationView) c0097c10.f1599b).setSelectedItemId(R.id.nav_games);
            } else {
                mb1.m5284A("binding");
                throw null;
            }
        }
    }
}
