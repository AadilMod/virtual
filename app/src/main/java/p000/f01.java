package p000;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.aadil.virtual.helper.PhoenixActivity;
import com.aadil.virtual.helper.RemoteLib;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f01 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3734a = 2;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f3735b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f3736c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f3737d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f3738e;

    public /* synthetic */ f01(i01 i01Var, ks0 ks0Var, String str, String str2) {
        this.f3737d = i01Var;
        this.f3738e = ks0Var;
        this.f3735b = str;
        this.f3736c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsShowing = false;
        switch (this.f3734a) {
            case 0:
                i01 i01Var = (i01) this.f3737d;
                ks0 ks0Var = (ks0) this.f3738e;
                String str = this.f3735b;
                String str2 = (String) this.f3736c;
                if (i01Var.f5308e0 != null && !ks0Var.isFinishing()) {
                    ae0.m158j(ks0Var, "error_outline", str2, str, null, null, null, "Close", null, null, null, 16240);
                    return;
                }
                Context context = i01Var.f5309f0;
                if (context != null) {
                    Toast.makeText(context, str, 1).show();
                    return;
                } else {
                    mb1.m5284A("appCtx");
                    throw null;
                }
            case 1:
                s31 s31Var = (s31) this.f3737d;
                String str3 = this.f3735b;
                String str4 = (String) this.f3736c;
                String str5 = (String) this.f3738e;
                ks0 ks0Var2 = (ks0) s31Var.f11801b;
                if (ks0Var2.isFinishing() || ks0Var2.isDestroyed()) {
                    return;
                }
                o51 o51Var = (o51) s31Var.f11803d;
                if (o51Var != null) {
                    try {
                        zIsShowing = ((DialogInterfaceC0787r4) o51Var.f8860c).isShowing();
                        break;
                    } catch (Throwable unused) {
                    }
                    if (zIsShowing) {
                        ((ks0) o51Var.f8859b).runOnUiThread(new RunnableC0073bk(str3, str4, (String) s31Var.f11802c, str5, o51Var, 0));
                        return;
                    }
                }
                s31Var.f11803d = ay0.m746P(ks0Var2, str3, str4, (String) s31Var.f11802c, str5);
                return;
            default:
                LoginActivity loginActivity = (LoginActivity) this.f3737d;
                String str6 = this.f3735b;
                Context context2 = (Context) this.f3738e;
                Class cls = (Class) this.f3736c;
                int i = LoginActivity.f1818K;
                if (loginActivity.isFinishing() || loginActivity.isDestroyed()) {
                    return;
                }
                if (str6 != null) {
                    File file = C0661nz.f8742a;
                    C0661nz.m5742s(context2, "ENGINE", hl0.m3743h("Engine download failed: ", C0661nz.m5712J(str6), " | ", RemoteLib.INSTANCE.getLastDetail()), null);
                    loginActivity.m1479s(C0661nz.m5712J(str6));
                    return;
                } else {
                    loginActivity.m1480t("Starting...");
                    RemoteLib.INSTANCE.markRebirth(context2);
                    loginActivity.startActivity(new Intent(loginActivity, (Class<?>) PhoenixActivity.class).addFlags(268468224).putExtra("target", new Intent(loginActivity, (Class<?>) cls)));
                    Runtime.getRuntime().exit(0);
                    return;
                }
        }
    }

    public /* synthetic */ f01(s31 s31Var, String str, String str2, String str3) {
        this.f3737d = s31Var;
        this.f3735b = str;
        this.f3736c = str2;
        this.f3738e = str3;
    }

    public /* synthetic */ f01(LoginActivity loginActivity, String str, Context context, Class cls) {
        this.f3737d = loginActivity;
        this.f3735b = str;
        this.f3738e = context;
        this.f3736c = cls;
    }
}
