package p000;

import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class jb3 extends ec3 {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f6115n;

    /* JADX INFO: renamed from: o */
    public final Object f6116o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb3(String str, int i) {
        super(1);
        this.f6115n = i;
        switch (i) {
            case 1:
                super(10);
                do0.m2304g("RECAPTCHA_ENTERPRISE");
                this.f6116o = new mg3(11, str, false);
                break;
            default:
                do0.m2305h(str, "refresh token cannot be null");
                this.f6116o = str;
                break;
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: a */
    public final String mo2644a() {
        switch (this.f6115n) {
            case 0:
                return "getAccessToken";
            case 1:
                return "getRecaptchaConfig";
            case 2:
                return "linkPhoneAuthCredential";
            default:
                return "linkEmailAuthCredential";
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: b */
    public final void mo2645b() {
        switch (this.f6115n) {
            case 0:
                if (TextUtils.isEmpty(this.f3420h.f10273a)) {
                    pc3 pc3Var = this.f3420h;
                    String str = (String) this.f6116o;
                    pc3Var.getClass();
                    do0.m2304g(str);
                    pc3Var.f10273a = str;
                }
                this.f3417e.mo817b(this.f3420h, this.f3416d);
                m2649f(ff3.m3055a(this.f3420h.f10274b));
                break;
            case 1:
                m2649f(this.f3424l);
                break;
            case 2:
                va3 va3VarM7375u = sy2.m7375u(this.f3415c, this.f3421i);
                this.f3417e.mo817b(this.f3420h, va3VarM7375u);
                m2649f(new gr3(va3VarM7375u));
                break;
            default:
                va3 va3VarM7375u2 = sy2.m7375u(this.f3415c, this.f3421i);
                this.f3417e.mo817b(this.f3420h, va3VarM7375u2);
                m2649f(new gr3(va3VarM7375u2));
                break;
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: c */
    public final void mo2646c(TaskCompletionSource taskCompletionSource, vb3 vb3Var) {
        int i = this.f6115n;
        wz1 wz1Var = this.f3414b;
        Object obj = this.f6116o;
        int i2 = 17;
        switch (i) {
            case 0:
                this.f3419g = new sy2(i2, this, taskCompletionSource);
                String str = (String) obj;
                vb3Var.getClass();
                do0.m2304g(str);
                do0.m2306i(wz1Var);
                sy2 sy2Var = new sy2(wz1Var, vb3.f13272b);
                z42 z42Var = vb3Var.f13273a;
                z42Var.getClass();
                do0.m2304g(str);
                mg3 mg3Var = new mg3(str, 10);
                wz1 wz1Var2 = new wz1(z42Var, sy2Var);
                C0925uu c0925uu = (C0925uu) z42Var.f15249a;
                ac3 ac3Var = (ac3) c0925uu.f12996c;
                by0.m1234I(ac3Var.m6625t("/token", (String) c0925uu.f12999f), mg3Var, wz1Var2, new pc3(), (ya3) ac3Var.f10622b);
                break;
            case 1:
                this.f3419g = new sy2(i2, this, taskCompletionSource);
                mg3 mg3Var2 = (mg3) obj;
                vb3Var.getClass();
                do0.m2306i(mg3Var2);
                sy2 sy2Var2 = new sy2(wz1Var, vb3.f13272b);
                z42 z42Var2 = vb3Var.f13273a;
                z42Var2.getClass();
                b02 b02Var = new b02();
                b02Var.f1076a = sy2Var2;
                Objects.requireNonNull(z42Var2);
                C0925uu c0925uu2 = (C0925uu) z42Var2.f15249a;
                c0925uu2.getClass();
                ac3 ac3Var2 = (ac3) c0925uu2.f12995b;
                String strConcat = ac3Var2.m6625t("/recaptchaConfig", (String) c0925uu2.f12999f).concat("&clientType=CLIENT_TYPE_ANDROID&version=RECAPTCHA_ENTERPRISE");
                String str2 = mg3Var2.f7790b;
                if (str2 != null && !str2.isEmpty()) {
                    strConcat = li2.m5068i(strConcat, "&tenantId=", str2);
                }
                oc3 oc3Var = new oc3();
                ya3 ya3Var = (ya3) ac3Var2.f10622b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(strConcat).openConnection();
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(60000);
                    ya3Var.m8780c(httpURLConnection);
                    by0.m1235J(httpURLConnection, b02Var, oc3Var);
                } catch (SocketTimeoutException unused) {
                    b02Var.zza("TIMEOUT");
                    return;
                } catch (UnknownHostException unused2) {
                    b02Var.zza("<<Network Error>>");
                    return;
                } catch (IOException e) {
                    b02Var.zza(e.getMessage());
                    return;
                }
                break;
            case 2:
                this.f3419g = new sy2(i2, this, taskCompletionSource);
                String strM6447d = this.f3416d.f13239a.m6447d();
                yc3 yc3VarM2067I = cy0.m2067I((gx1) obj);
                do0.m2304g(strM6447d);
                vb3Var.getClass();
                do0.m2306i(wz1Var);
                do0.m2304g(strM6447d);
                sy2 sy2Var3 = new sy2(wz1Var, vb3.f13272b);
                z42 z42Var3 = vb3Var.f13273a;
                z42Var3.getClass();
                do0.m2304g(strM6447d);
                z42Var3.m9065m(strM6447d, new za3(z42Var3, yc3VarM2067I, sy2Var3));
                break;
            default:
                this.f3419g = new sy2(i2, this, taskCompletionSource);
                de0 de0Var = (de0) obj;
                va3 va3Var = this.f3416d;
                de0Var.getClass();
                de0Var.f2961d = va3Var.f13239a.m6447d();
                de0Var.f2962e = true;
                vb3Var.m7969a(new kc3(de0Var, null, null), wz1Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb3(gx1 gx1Var) {
        super(2);
        this.f6115n = 2;
        do0.m2307j(gx1Var, "credential cannot be null");
        this.f6116o = gx1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb3(de0 de0Var) {
        super(2);
        this.f6115n = 3;
        do0.m2307j(de0Var, "credential cannot be null");
        this.f6116o = de0Var;
    }
}
