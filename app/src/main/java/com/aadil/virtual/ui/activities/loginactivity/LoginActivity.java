package com.aadil.virtual.ui.activities.loginactivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aadil.virtual.R;
import com.aadil.virtual.helper.RemoteLib;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.firebase.auth.FirebaseAuth;
import java.io.File;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import p000.AbstractActivityC1012x6;
import p000.C0661nz;
import p000.C0829s9;
import p000.C0925uu;
import p000.C0933v1;
import p000.DialogInterfaceC0787r4;
import p000.RunnableC0563lb;
import p000.ae0;
import p000.al2;
import p000.b40;
import p000.bo0;
import p000.ci2;
import p000.fz2;
import p000.kz1;
import p000.mb1;
import p000.nb1;
import p000.p41;
import p000.rd0;
import p000.xf1;
import p000.xy2;
import p000.zx0;

/* JADX INFO: loaded from: classes.dex */
public final class LoginActivity extends AbstractActivityC1012x6 {

    /* JADX INFO: renamed from: K */
    public static final /* synthetic */ int f1818K = 0;

    /* JADX INFO: renamed from: G */
    public C0925uu f1819G;

    /* JADX INFO: renamed from: H */
    public DialogInterfaceC0787r4 f1820H;

    /* JADX INFO: renamed from: I */
    public boolean f1821I;

    /* JADX INFO: renamed from: J */
    public boolean f1822J;

    @Override // p000.ks0, p000.AbstractActivityC0619mu, p000.AbstractActivityC0582lu, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean zIsDirectory;
        kz1.INSTANCE.getClass();
        kz1.m4906a(this);
        super.onCreate(bundle);
        rd0.m6951b(this);
        final int i = 0;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_login, (ViewGroup) null, false);
        int i2 = R.id.btnGoogle;
        MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnGoogle);
        if (materialButton != null) {
            i2 = R.id.btnNotNow;
            MaterialButton materialButton2 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnNotNow);
            if (materialButton2 != null) {
                i2 = R.id.btnRetry;
                MaterialButton materialButton3 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnRetry);
                if (materialButton3 != null) {
                    i2 = R.id.groupSignIn;
                    LinearLayout linearLayout = (LinearLayout) zx0.m9291g(viewInflate, R.id.groupSignIn);
                    if (linearLayout != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                        int i3 = R.id.progress;
                        CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) zx0.m9291g(viewInflate, R.id.progress);
                        if (circularProgressIndicator != null) {
                            i3 = R.id.tvStatus;
                            TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.tvStatus);
                            if (textView != null) {
                                C0925uu c0925uu = new C0925uu();
                                c0925uu.f12994a = materialButton;
                                c0925uu.f12995b = materialButton2;
                                c0925uu.f12996c = materialButton3;
                                c0925uu.f12997d = linearLayout;
                                c0925uu.f12998e = constraintLayout;
                                c0925uu.f12999f = circularProgressIndicator;
                                c0925uu.f13000m = textView;
                                this.f1819G = c0925uu;
                                setContentView(constraintLayout);
                                C0925uu c0925uu2 = this.f1819G;
                                if (c0925uu2 == null) {
                                    mb1.m5284A("binding");
                                    throw null;
                                }
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) c0925uu2.f12998e;
                                p41 p41Var = new p41(19);
                                WeakHashMap weakHashMap = fz2.f4305a;
                                xy2.m8701c(constraintLayout2, p41Var);
                                try {
                                    String str = getApplicationInfo().dataDir;
                                    zIsDirectory = str == null ? false : new File(str, "helper").isDirectory();
                                } catch (Throwable unused) {
                                }
                                final int i4 = 1;
                                if (zIsDirectory) {
                                    ae0.m158j(this, "system_update", "Aadil Virtual has a new engine", "This version uses a completely new virtual engine. Data from the previous version isn't compatible with it and may cause errors or crashes.\n\nTo continue, clear the app data. This resets Aadil Virtual to a fresh install.", "Clearing data removes the games installed inside Aadil Virtual, its account slots and its Google accounts, and signs you out. The games installed on your phone are not affected, and your VIP subscription stays linked to your account: just sign in again afterwards.", new C0829s9("Clear data", new nb1(this, i)), null, "Close app", null, null, new nb1(this, i4), 3648);
                                    return;
                                }
                                C0925uu c0925uu3 = this.f1819G;
                                if (c0925uu3 == null) {
                                    mb1.m5284A("binding");
                                    throw null;
                                }
                                ((MaterialButton) c0925uu3.f12996c).setOnClickListener(new View.OnClickListener(this) { // from class: zf1

                                    /* JADX INFO: renamed from: b */
                                    public final /* synthetic */ LoginActivity f15463b;

                                    {
                                        this.f15463b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        switch (i) {
                                            case 0:
                                                LoginActivity loginActivity = this.f15463b;
                                                loginActivity.f1822J = true;
                                                loginActivity.m1483w();
                                                break;
                                            case 1:
                                                LoginActivity loginActivity2 = this.f15463b;
                                                if (!loginActivity2.f1821I) {
                                                    loginActivity2.f1821I = true;
                                                    String string = loginActivity2.getString(R.string.signing_in);
                                                    string.getClass();
                                                    loginActivity2.m1480t(string);
                                                    try {
                                                        int iM8698c = wy0.f14149e.m8698c(loginActivity2, xy0.f14628a);
                                                        if (iM8698c != 0) {
                                                            File file = C0661nz.f8742a;
                                                            int i5 = tz0.f12579e;
                                                            C0661nz.m5742s(loginActivity2, "GOOGLE SIGN-IN", "Google Play services problem before sign-in: code=" + iM8698c + " (" + C0926uv.m7815c(iM8698c) + ")", null);
                                                        }
                                                    } catch (Throwable th) {
                                                        File file2 = C0661nz.f8742a;
                                                        C0661nz.m5742s(loginActivity2, "GOOGLE SIGN-IN", "Could not check Google Play services", th);
                                                    }
                                                    String string2 = loginActivity2.getString(R.string.default_web_client_id);
                                                    string2.getClass();
                                                    gx0 gx0Var = new gx0(string2);
                                                    ArrayList arrayList = new ArrayList();
                                                    arrayList.add(gx0Var);
                                                    vw0 vw0Var = new vw0(AbstractC0617ms.m5442b0(arrayList));
                                                    Executor executorM7925e = Build.VERSION.SDK_INT >= 28 ? AbstractC0940v8.m7925e(loginActivity2) : new ExecutorC0674ob(new Handler(loginActivity2.getMainLooper()), 1);
                                                    executorM7925e.getClass();
                                                    my0 my0Var = new my0(loginActivity2, 20);
                                                    d00 d00VarM4616a = k00.m4616a(new k00(loginActivity2), vw0Var);
                                                    if (d00VarM4616a != null) {
                                                        d00VarM4616a.onGetCredential(loginActivity2, vw0Var, null, executorM7925e, my0Var);
                                                    } else {
                                                        my0Var.mo815i(new uw0("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", 1));
                                                    }
                                                    break;
                                                }
                                                break;
                                            default:
                                                LoginActivity loginActivity3 = this.f15463b;
                                                int i6 = LoginActivity.f1818K;
                                                loginActivity3.setResult(0);
                                                loginActivity3.finish();
                                                break;
                                        }
                                    }
                                });
                                C0925uu c0925uu4 = this.f1819G;
                                if (c0925uu4 == null) {
                                    mb1.m5284A("binding");
                                    throw null;
                                }
                                ((MaterialButton) c0925uu4.f12994a).setOnClickListener(new View.OnClickListener(this) { // from class: zf1

                                    /* JADX INFO: renamed from: b */
                                    public final /* synthetic */ LoginActivity f15463b;

                                    {
                                        this.f15463b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        switch (i4) {
                                            case 0:
                                                LoginActivity loginActivity = this.f15463b;
                                                loginActivity.f1822J = true;
                                                loginActivity.m1483w();
                                                break;
                                            case 1:
                                                LoginActivity loginActivity2 = this.f15463b;
                                                if (!loginActivity2.f1821I) {
                                                    loginActivity2.f1821I = true;
                                                    String string = loginActivity2.getString(R.string.signing_in);
                                                    string.getClass();
                                                    loginActivity2.m1480t(string);
                                                    try {
                                                        int iM8698c = wy0.f14149e.m8698c(loginActivity2, xy0.f14628a);
                                                        if (iM8698c != 0) {
                                                            File file = C0661nz.f8742a;
                                                            int i5 = tz0.f12579e;
                                                            C0661nz.m5742s(loginActivity2, "GOOGLE SIGN-IN", "Google Play services problem before sign-in: code=" + iM8698c + " (" + C0926uv.m7815c(iM8698c) + ")", null);
                                                        }
                                                    } catch (Throwable th) {
                                                        File file2 = C0661nz.f8742a;
                                                        C0661nz.m5742s(loginActivity2, "GOOGLE SIGN-IN", "Could not check Google Play services", th);
                                                    }
                                                    String string2 = loginActivity2.getString(R.string.default_web_client_id);
                                                    string2.getClass();
                                                    gx0 gx0Var = new gx0(string2);
                                                    ArrayList arrayList = new ArrayList();
                                                    arrayList.add(gx0Var);
                                                    vw0 vw0Var = new vw0(AbstractC0617ms.m5442b0(arrayList));
                                                    Executor executorM7925e = Build.VERSION.SDK_INT >= 28 ? AbstractC0940v8.m7925e(loginActivity2) : new ExecutorC0674ob(new Handler(loginActivity2.getMainLooper()), 1);
                                                    executorM7925e.getClass();
                                                    my0 my0Var = new my0(loginActivity2, 20);
                                                    d00 d00VarM4616a = k00.m4616a(new k00(loginActivity2), vw0Var);
                                                    if (d00VarM4616a != null) {
                                                        d00VarM4616a.onGetCredential(loginActivity2, vw0Var, null, executorM7925e, my0Var);
                                                    } else {
                                                        my0Var.mo815i(new uw0("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", 1));
                                                    }
                                                    break;
                                                }
                                                break;
                                            default:
                                                LoginActivity loginActivity3 = this.f15463b;
                                                int i6 = LoginActivity.f1818K;
                                                loginActivity3.setResult(0);
                                                loginActivity3.finish();
                                                break;
                                        }
                                    }
                                });
                                C0925uu c0925uu5 = this.f1819G;
                                if (c0925uu5 == null) {
                                    mb1.m5284A("binding");
                                    throw null;
                                }
                                final int i5 = 2;
                                ((MaterialButton) c0925uu5.f12995b).setOnClickListener(new View.OnClickListener(this) { // from class: zf1

                                    /* JADX INFO: renamed from: b */
                                    public final /* synthetic */ LoginActivity f15463b;

                                    {
                                        this.f15463b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        switch (i5) {
                                            case 0:
                                                LoginActivity loginActivity = this.f15463b;
                                                loginActivity.f1822J = true;
                                                loginActivity.m1483w();
                                                break;
                                            case 1:
                                                LoginActivity loginActivity2 = this.f15463b;
                                                if (!loginActivity2.f1821I) {
                                                    loginActivity2.f1821I = true;
                                                    String string = loginActivity2.getString(R.string.signing_in);
                                                    string.getClass();
                                                    loginActivity2.m1480t(string);
                                                    try {
                                                        int iM8698c = wy0.f14149e.m8698c(loginActivity2, xy0.f14628a);
                                                        if (iM8698c != 0) {
                                                            File file = C0661nz.f8742a;
                                                            int i6 = tz0.f12579e;
                                                            C0661nz.m5742s(loginActivity2, "GOOGLE SIGN-IN", "Google Play services problem before sign-in: code=" + iM8698c + " (" + C0926uv.m7815c(iM8698c) + ")", null);
                                                        }
                                                    } catch (Throwable th) {
                                                        File file2 = C0661nz.f8742a;
                                                        C0661nz.m5742s(loginActivity2, "GOOGLE SIGN-IN", "Could not check Google Play services", th);
                                                    }
                                                    String string2 = loginActivity2.getString(R.string.default_web_client_id);
                                                    string2.getClass();
                                                    gx0 gx0Var = new gx0(string2);
                                                    ArrayList arrayList = new ArrayList();
                                                    arrayList.add(gx0Var);
                                                    vw0 vw0Var = new vw0(AbstractC0617ms.m5442b0(arrayList));
                                                    Executor executorM7925e = Build.VERSION.SDK_INT >= 28 ? AbstractC0940v8.m7925e(loginActivity2) : new ExecutorC0674ob(new Handler(loginActivity2.getMainLooper()), 1);
                                                    executorM7925e.getClass();
                                                    my0 my0Var = new my0(loginActivity2, 20);
                                                    d00 d00VarM4616a = k00.m4616a(new k00(loginActivity2), vw0Var);
                                                    if (d00VarM4616a != null) {
                                                        d00VarM4616a.onGetCredential(loginActivity2, vw0Var, null, executorM7925e, my0Var);
                                                    } else {
                                                        my0Var.mo815i(new uw0("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", 1));
                                                    }
                                                    break;
                                                }
                                                break;
                                            default:
                                                LoginActivity loginActivity3 = this.f15463b;
                                                int i7 = LoginActivity.f1818K;
                                                loginActivity3.setResult(0);
                                                loginActivity3.finish();
                                                break;
                                        }
                                    }
                                });
                                if (getIntent().getIntExtra("mode", 0) == 1) {
                                    m1481u();
                                    return;
                                } else {
                                    m1483w();
                                    return;
                                }
                            }
                        }
                        i2 = i3;
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
    }

    @Override // p000.AbstractActivityC1012x6, p000.ks0, android.app.Activity
    public final void onDestroy() throws Exception {
        DialogInterfaceC0787r4 dialogInterfaceC0787r4 = this.f1820H;
        if (dialogInterfaceC0787r4 != null) {
            dialogInterfaceC0787r4.dismiss();
        }
        this.f1820H = null;
        super.onDestroy();
    }

    /* JADX INFO: renamed from: q */
    public final void m1477q(Class cls) {
        Context applicationContext = getApplicationContext();
        RemoteLib remoteLib = RemoteLib.INSTANCE;
        applicationContext.getClass();
        if (!remoteLib.restartLoopDetected(applicationContext)) {
            new Thread(new RunnableC0563lb(applicationContext, this, cls, 16)).start();
            return;
        }
        String installError = remoteLib.getInstallError();
        if (al2.m260O(installError)) {
            installError = "engine files were not found after restart";
        }
        File file = C0661nz.f8742a;
        C0661nz.m5742s(applicationContext, "ENGINE", "Restart loop stopped: ".concat(installError), null);
        m1479s("Could not load the app files.\n\nTap retry to download them again.");
    }

    /* JADX INFO: renamed from: r */
    public final boolean m1478r() {
        try {
            Object systemService = getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasCapability(12);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m1479s(String str) {
        C0925uu c0925uu = this.f1819G;
        if (c0925uu == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((CircularProgressIndicator) c0925uu.f12999f).setVisibility(8);
        C0925uu c0925uu2 = this.f1819G;
        if (c0925uu2 == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((TextView) c0925uu2.f13000m).setVisibility(0);
        C0925uu c0925uu3 = this.f1819G;
        if (c0925uu3 == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((TextView) c0925uu3.f13000m).setText(str);
        C0925uu c0925uu4 = this.f1819G;
        if (c0925uu4 == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((LinearLayout) c0925uu4.f12997d).setVisibility(8);
        C0925uu c0925uu5 = this.f1819G;
        if (c0925uu5 != null) {
            ((MaterialButton) c0925uu5.f12996c).setVisibility(0);
        } else {
            mb1.m5284A("binding");
            throw null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m1480t(String str) {
        C0925uu c0925uu = this.f1819G;
        if (c0925uu == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((CircularProgressIndicator) c0925uu.f12999f).setVisibility(0);
        C0925uu c0925uu2 = this.f1819G;
        if (c0925uu2 == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((TextView) c0925uu2.f13000m).setVisibility(0);
        C0925uu c0925uu3 = this.f1819G;
        if (c0925uu3 == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((TextView) c0925uu3.f13000m).setText(str);
        C0925uu c0925uu4 = this.f1819G;
        if (c0925uu4 == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((LinearLayout) c0925uu4.f12997d).setVisibility(8);
        C0925uu c0925uu5 = this.f1819G;
        if (c0925uu5 != null) {
            ((MaterialButton) c0925uu5.f12996c).setVisibility(8);
        } else {
            mb1.m5284A("binding");
            throw null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m1481u() {
        C0925uu c0925uu = this.f1819G;
        if (c0925uu == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((CircularProgressIndicator) c0925uu.f12999f).setVisibility(8);
        C0925uu c0925uu2 = this.f1819G;
        if (c0925uu2 == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((TextView) c0925uu2.f13000m).setVisibility(8);
        C0925uu c0925uu3 = this.f1819G;
        if (c0925uu3 == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((LinearLayout) c0925uu3.f12997d).setVisibility(0);
        C0925uu c0925uu4 = this.f1819G;
        if (c0925uu4 != null) {
            ((MaterialButton) c0925uu4.f12996c).setVisibility(8);
        } else {
            mb1.m5284A("binding");
            throw null;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m1482v(String str) {
        this.f1821I = false;
        m1481u();
        if (str != null) {
            C0925uu c0925uu = this.f1819G;
            if (c0925uu != null) {
                ci2.m1398f((ConstraintLayout) c0925uu.f12998e, str, 0).m1399g();
            } else {
                mb1.m5284A("binding");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m1483w() {
        if (!m1478r()) {
            String string = getString(R.string.no_internet);
            string.getClass();
            m1479s(string);
            return;
        }
        String string2 = getString(R.string.loading_app);
        string2.getClass();
        m1480t(string2);
        int i = 1;
        boolean z = FirebaseAuth.getInstance().m1721e() != null;
        if (z && !RemoteLib.INSTANCE.getLoadedAtStart()) {
            m1477q(LoginActivity.class);
            return;
        }
        if (z) {
            new Thread(new bo0(9, getApplicationContext(), this)).start();
            return;
        }
        boolean z2 = this.f1822J;
        this.f1822J = false;
        b40 b40Var = b40.INSTANCE;
        xf1 xf1Var = new xf1(this, i);
        b40Var.getClass();
        b40.m906n(15000L, z2, xf1Var);
    }
}
