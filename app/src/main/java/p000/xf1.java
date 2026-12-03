package p000;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.aadil.virtual.data.model.UpdateInfo;
import com.aadil.virtual.helper.MaxHeightScrollView;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.google.android.material.button.MaterialButton;
import java.io.File;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xf1 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14373a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LoginActivity f14374b;

    public /* synthetic */ xf1(LoginActivity loginActivity, int i) {
        this.f14373a = i;
        this.f14374b = loginActivity;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        int i = this.f14373a;
        int i2 = 2;
        int i3 = R.string.connect_failed;
        DialogInterfaceC0787r4 dialogInterfaceC0787r4 = null;
        final int i4 = 1;
        final LoginActivity loginActivity = this.f14374b;
        switch (i) {
            case 0:
                final String str = (String) obj;
                int i5 = LoginActivity.f1818K;
                str.getClass();
                final int i6 = 0;
                loginActivity.runOnUiThread(new Runnable() { // from class: yf1
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i7 = i6;
                        String str2 = str;
                        LoginActivity loginActivity2 = loginActivity;
                        switch (i7) {
                            case 0:
                                int i8 = LoginActivity.f1818K;
                                if (!loginActivity2.isDestroyed()) {
                                    loginActivity2.m1480t(str2);
                                }
                                break;
                            default:
                                int i9 = LoginActivity.f1818K;
                                if (!loginActivity2.isDestroyed()) {
                                    loginActivity2.m1480t(str2);
                                }
                                break;
                        }
                    }
                });
                return fu2.f4218a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i7 = LoginActivity.f1818K;
                fu2 fu2Var = fu2.f4218a;
                if (!loginActivity.isFinishing() && !loginActivity.isDestroyed()) {
                    if (zBooleanValue) {
                        C0598m9 c0598m9 = C0598m9.INSTANCE;
                        xf1 xf1Var = new xf1(loginActivity, i2);
                        c0598m9.getClass();
                        C0598m9.m5279k(loginActivity, xf1Var);
                    } else {
                        File file = C0661nz.f8742a;
                        C0661nz.m5742s(loginActivity, "SERVER", "Could not connect to Firebase at app start", null);
                        if (!loginActivity.m1478r()) {
                            i3 = R.string.no_internet;
                        }
                        String string = loginActivity.getString(i3);
                        string.getClass();
                        loginActivity.m1479s(string);
                    }
                }
                return fu2Var;
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i8 = LoginActivity.f1818K;
                if (!loginActivity.isFinishing() && !loginActivity.isDestroyed()) {
                    if (zBooleanValue2) {
                        C0598m9.INSTANCE.getClass();
                        final UpdateInfo updateInfoM5278j = C0598m9.m5278j();
                        if (updateInfoM5278j != null) {
                            String string2 = loginActivity.getString(R.string.update_available);
                            string2.getClass();
                            String string3 = loginActivity.getString(R.string.update_now);
                            string3.getClass();
                            String string4 = loginActivity.getString(R.string.later);
                            string4.getClass();
                            String string5 = loginActivity.getString(R.string.exit);
                            string5.getClass();
                            final nb1 nb1Var = new nb1(loginActivity, 2);
                            final nb1 nb1Var2 = new nb1(loginActivity, 3);
                            if (!loginActivity.isFinishing() && !loginActivity.isDestroyed()) {
                                View viewInflate = loginActivity.getLayoutInflater().inflate(R.layout.dialog_update, (ViewGroup) null, false);
                                int i9 = R.id.btnLeft;
                                MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnLeft);
                                if (materialButton != null) {
                                    i9 = R.id.btnUpdate;
                                    MaterialButton materialButton2 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnUpdate);
                                    if (materialButton2 != null) {
                                        i9 = R.id.scroll;
                                        MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) zx0.m9291g(viewInflate, R.id.scroll);
                                        if (maxHeightScrollView != null) {
                                            i9 = R.id.tvTitle;
                                            TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.tvTitle);
                                            if (textView != null) {
                                                i9 = R.id.web;
                                                WebView webView = (WebView) zx0.m9291g(viewInflate, R.id.web);
                                                if (webView != null) {
                                                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                                                    my0 my0Var = new my0(linearLayout, materialButton, materialButton2, maxHeightScrollView, textView, webView);
                                                    aj1 aj1Var = new aj1(loginActivity);
                                                    C0630n4 c0630n4 = (C0630n4) aj1Var.f12786c;
                                                    c0630n4.f8197j = linearLayout;
                                                    c0630n4.f8193f = false;
                                                    final DialogInterfaceC0787r4 dialogInterfaceC0787r4Mo232d = aj1Var.mo232d();
                                                    Window window = dialogInterfaceC0787r4Mo232d.getWindow();
                                                    if (window != null) {
                                                        window.setBackgroundDrawable(new InsetDrawable((Drawable) new ColorDrawable(0), do0.m2312o(loginActivity, 16)));
                                                    }
                                                    maxHeightScrollView.setMaxHeightFraction(0.5f);
                                                    textView.setText(string2);
                                                    String button = updateInfoM5278j.getButton();
                                                    materialButton2.setText(al2.m260O(button) ? string3 : button);
                                                    materialButton.setText(updateInfoM5278j.getCanClose() ? string4 : string5);
                                                    int color = loginActivity.getColor(R.color.text_color);
                                                    materialButton.setTextColor(color);
                                                    materialButton.setStrokeColor(ColorStateList.valueOf(color));
                                                    materialButton.setStrokeWidth((int) (loginActivity.getResources().getDisplayMetrics().density * 1.5f));
                                                    materialButton2.setOnClickListener(new ViewOnClickListenerC0576lo(7, loginActivity, updateInfoM5278j));
                                                    materialButton.setOnClickListener(new View.OnClickListener() { // from class: dv2
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            dialogInterfaceC0787r4Mo232d.dismiss();
                                                            (updateInfoM5278j.getCanClose() ? nb1Var : nb1Var2).invoke();
                                                        }
                                                    });
                                                    webView.setBackgroundColor(0);
                                                    webView.setFocusable(false);
                                                    webView.setFocusableInTouchMode(false);
                                                    webView.setLongClickable(false);
                                                    webView.setHapticFeedbackEnabled(false);
                                                    webView.setVerticalScrollBarEnabled(false);
                                                    WebSettings settings = webView.getSettings();
                                                    settings.setJavaScriptEnabled(false);
                                                    settings.setAllowFileAccess(false);
                                                    settings.setAllowContentAccess(false);
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        settings.setForceDark(0);
                                                    }
                                                    webView.setWebViewClient(new ev2(loginActivity));
                                                    String message = updateInfoM5278j.getMessage();
                                                    if (al2.m260O(message)) {
                                                        message = "A new version is available.";
                                                    }
                                                    String str2 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(loginActivity.getColor(R.color.text_color3) & 16777215)}, 1));
                                                    String str3 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(loginActivity.getColor(R.color.text_color) & 16777215)}, 1));
                                                    String str4 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(16777215 & loginActivity.getColor(R.color.light_blue))}, 1));
                                                    if ((loginActivity.getResources().getConfiguration().uiMode & 48) != 32) {
                                                        for (wv1 wv1Var : AbstractC0654ns.m5682E(new wv1("ffffff", "000000"), new wv1("fff", "000"), new wv1("cccccc", "333333"), new wv1("ccc", "333"), new wv1("aaaaaa", "555555"), new wv1("aaa", "555"))) {
                                                            String str5 = (String) wv1Var.f14111a;
                                                            String str6 = (String) wv1Var.f14112b;
                                                            message = il2.m4151E(message, true, li2.m5067h("#", str5), "#" + str6);
                                                        }
                                                        Pattern patternCompile = Pattern.compile("(?i)\\bwhite\\b");
                                                        patternCompile.getClass();
                                                        message = patternCompile.matcher(message).replaceAll("#000");
                                                        message.getClass();
                                                    }
                                                    StringBuilder sbM5074o = li2.m5074o("\n            <html><head>\n            <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n            <style>\n              html,body{margin:0;padding:0;background:transparent;}\n              body{color:", str2, ";font-size:14.5px;line-height:1.55;text-align:center;word-wrap:break-word;}\n              b,strong,h1,h2,h3,h4{color:", str3, ";}\n              h1,h2,h3,h4{font-size:16px;margin:12px 0 4px;}\n              a{color:");
                                                    sbM5074o.append(str4);
                                                    sbM5074o.append(";}\n              ul,ol{text-align:left;padding-left:22px;margin:6px 0;}\n              img{max-width:100%;height:auto;}\n              p{margin:6px 0;}\n            </style></head><body>");
                                                    sbM5074o.append(message);
                                                    sbM5074o.append("</body></html>\n        ");
                                                    webView.loadDataWithBaseURL(null, bl2.m1098w(sbM5074o.toString()), "text/html", "UTF-8", null);
                                                    dialogInterfaceC0787r4Mo232d.setOnDismissListener(new DialogInterfaceOnDismissListenerC0635n9(1, my0Var, webView));
                                                    dialogInterfaceC0787r4Mo232d.show();
                                                    dialogInterfaceC0787r4 = dialogInterfaceC0787r4Mo232d;
                                                }
                                            }
                                        }
                                    }
                                }
                                C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i9)));
                                return null;
                            }
                            loginActivity.f1820H = dialogInterfaceC0787r4;
                        } else {
                            loginActivity.startActivity(new Intent(loginActivity, (Class<?>) MainActivity.class));
                            loginActivity.finish();
                        }
                    } else {
                        File file2 = C0661nz.f8742a;
                        C0661nz.m5742s(loginActivity, "SERVER", "App config could not be loaded", null);
                        String string6 = loginActivity.getString(R.string.connect_failed);
                        string6.getClass();
                        loginActivity.m1479s(string6);
                    }
                }
                return fu2.f4218a;
            default:
                final String str7 = (String) obj;
                int i10 = LoginActivity.f1818K;
                str7.getClass();
                loginActivity.runOnUiThread(new Runnable() { // from class: yf1
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i11 = i4;
                        String str8 = str7;
                        LoginActivity loginActivity2 = loginActivity;
                        switch (i11) {
                            case 0:
                                int i12 = LoginActivity.f1818K;
                                if (!loginActivity2.isDestroyed()) {
                                    loginActivity2.m1480t(str8);
                                }
                                break;
                            default:
                                int i13 = LoginActivity.f1818K;
                                if (!loginActivity2.isDestroyed()) {
                                    loginActivity2.m1480t(str8);
                                }
                                break;
                        }
                    }
                });
                return fu2.f4218a;
        }
    }
}
