package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aadil.virtual.data.model.Payments;
import com.aadil.virtual.helper.NativeBridge;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: r */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0782r implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11302a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11303b;

    public /* synthetic */ C0782r(a21 a21Var, String str) {
        this.f11302a = 8;
        this.f11303b = str;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        String strResolve;
        String strM4151E;
        String str;
        int i = this.f11302a;
        Object obj2 = null;
        int i2 = 1;
        fu2 fu2Var = fu2.f4218a;
        Object obj3 = this.f11303b;
        switch (i) {
            case 0:
                return obj == ((AbstractC0819s) obj3) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                Context context = (Context) obj3;
                if (((Boolean) obj).booleanValue()) {
                    C0598m9.INSTANCE.getClass();
                    strResolve = C0598m9.m5277i().resolve("bugreport");
                } else {
                    strResolve = "";
                }
                if (al2.m260O(strResolve)) {
                    Toast.makeText(context, "Guide link not available", 0).show();
                } else {
                    do0.m2317y(context, strResolve);
                }
                return fu2Var;
            case 2:
                i00 i00Var = (i00) obj3;
                tw0 tw0Var = (tw0) obj;
                tw0Var.getClass();
                i00Var.m3916e().execute(new f00(i00Var, tw0Var, i2));
                return fu2Var;
            case 3:
                p00 p00Var = (p00) obj3;
                tw0 tw0Var2 = (tw0) obj;
                tw0Var2.getClass();
                p00Var.m6372e().execute(new o00(p00Var, tw0Var2, 2));
                return fu2Var;
            case 4:
                Context context2 = (Context) obj;
                context2.getClass();
                Handler handler = w70.f13731a;
                return w70.m8146a(context2, (v70) obj3, dx2.f3223a.m2441h(context2));
            case 5:
                String str2 = (String) obj;
                str2.getClass();
                ((EditText) ((z42) obj3).f15249a).setText(str2);
                return fu2Var;
            case 6:
                ((kp1) obj).getClass();
                return new ug0(((mi0) obj3).f7813a);
            case 7:
                kp1 kp1Var = (kp1) obj;
                kp1Var.getClass();
                nk0 nk0Var = ((ik0) obj3).f5631a;
                if (mb1.m5298b(nk0Var, nk0.f8512b)) {
                    obj2.getClass();
                    kp1Var.f6890a.f6106a.mo5642q();
                    throw null;
                }
                if (mb1.m5298b(nk0Var, nk0.f8514d)) {
                    throw null;
                }
                if (mb1.m5298b(nk0Var, nk0.f8513c)) {
                    fr2 fr2Var = kp1Var.f6892c.f4542a;
                    er2 er2VarM7113J = rx2.m7113J(fr2Var.f4185b, fr2Var.f4184a);
                    fx2 fx2VarM3539b0 = gx2.m3539b0();
                    fx2VarM3539b0.m3527d();
                    gx2.m3540t((gx2) fx2VarM3539b0.f4710b, er2VarM7113J);
                    return new ug0((gx2) fx2VarM3539b0.m3525b());
                }
                gx2 gx2VarM9255e = kp1Var.f6894e.m9255e(nk0Var);
                if (gx2VarM9255e != null) {
                    ug0 ug0Var = cy0.m2095z(gx2VarM9255e) ? rg0.f11503c : new ug0(gx2VarM9255e);
                    if (ug0Var != null) {
                        return ug0Var;
                    }
                }
                return tg0.f12374d;
            case 8:
                String str3 = (String) obj3;
                mp1 mp1Var = (mp1) obj;
                mp1Var.m5407c(a21.f25d, str3);
                a21.m45d(mp1Var, str3);
                return null;
            case 9:
                j61 j61Var = (j61) obj3;
                ((Boolean) obj).getClass();
                j61Var.f6029g0 = false;
                C0865t7 c0865t7 = j61Var.f6027e0;
                if (c0865t7 != null) {
                    ((SwipeRefreshLayout) c0865t7.f12276e).setRefreshing(false);
                }
                j61Var.m4388X();
                return fu2Var;
            case 10:
                return ((zi1) obj3).m9215q(((Integer) obj).intValue());
            case 11:
                mo1 mo1Var = (mo1) obj3;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                mo1Var.f7949h0 = false;
                z10 z10Var = mo1Var.f7946e0;
                if (z10Var != null) {
                    ((SwipeRefreshLayout) z10Var.f15211j).setRefreshing(false);
                    mo1Var.f7950i0 = !zBooleanValue;
                    mo1Var.m5388W();
                    if (!zBooleanValue) {
                        C1015x9.INSTANCE.getClass();
                        if (!C1015x9.m8496d().isEmpty()) {
                            ci2.m1398f((LinearLayout) z10Var.f15202a, "Couldn't refresh. Showing saved list.", -1).m1399g();
                        }
                    }
                }
                return fu2Var;
            case 12:
                ((sp1) obj3).m7343g(null);
                return fu2Var;
            case 13:
                ((SharedPreferences) obj3).edit().putBoolean("all_done", true).apply();
                return fu2Var;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                obj.getClass();
                return ((C0294e) obj3).invoke();
            case 15:
                pf2 pf2Var = (pf2) obj3;
                if (((Boolean) obj).booleanValue()) {
                    pf2Var.m6474Y();
                }
                return fu2Var;
            case 16:
                av1 av1Var = (av1) obj;
                av1Var.getClass();
                fx2 fx2VarM3539b1 = gx2.m3539b0();
                pi1 pi1VarM7002z = ri1.m7002z();
                pi1VarM7002z.m6495h(av1Var.f1019b.f15740a, "direction");
                pi1VarM7002z.m6495h(av1Var.f1018a.mo4135c((z42) obj3), "expression");
                fx2VarM3539b1.m3193k(pi1VarM7002z);
                return (gx2) fx2VarM3539b1.m3525b();
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                jv2 jv2Var = (jv2) obj3;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                z10 z10Var2 = jv2Var.f6421e0;
                if (z10Var2 != null) {
                    C0598m9.INSTANCE.getClass();
                    Payments payments = C0598m9.m5275g().getPayments();
                    ((ProgressBar) z10Var2.f15208g).setVisibility(8);
                    if (payments.ready()) {
                        jv2Var.m4596Y(payments);
                    } else if (((ScrollView) z10Var2.f15204c).getVisibility() != 0) {
                        ((LinearLayout) z10Var2.f15205d).setVisibility(0);
                        ((TextView) z10Var2.f15209h).setText(zBooleanValue2 ? "VIP plans are not available right now." : "Could not load VIP plans. Check your connection and try again.");
                    }
                }
                return fu2Var;
            default:
                String str4 = (String) obj;
                str4.getClass();
                File file = new File((File) obj3, str4);
                String strM8885Z = file.exists() ? yl0.m8885Z(file) : "<?xml version='1.0' encoding='utf-8' standalone='yes' ?>\n<map>\n</map>\n";
                Pattern patternCompile = Pattern.compile("<boolean name=\"checkin_enable_service\" value=\"(true|false)\" */>");
                patternCompile.getClass();
                Matcher matcher = patternCompile.matcher(strM8885Z);
                matcher.getClass();
                if2 if2VarM5159c = lt2.m5159c(matcher, 0, strM8885Z);
                if (if2VarM5159c == null || !mb1.m5298b(((yi1) if2VarM5159c.m4040M()).get(1), "true")) {
                    if (if2VarM5159c != null) {
                        String strGroup = ((Matcher) if2VarM5159c.f5506b).group();
                        strGroup.getClass();
                        strM4151E = il2.m4151E(strM8885Z, false, strGroup, "<boolean name=\"checkin_enable_service\" value=\"true\" />");
                    } else {
                        strM4151E = al2.m253H(strM8885Z, "<map />", false) ? il2.m4151E(strM8885Z, false, "<map />", "<map>\n    <boolean name=\"checkin_enable_service\" value=\"true\" />\n</map>") : il2.m4151E(strM8885Z, false, "</map>", "    <boolean name=\"checkin_enable_service\" value=\"true\" />\n</map>");
                    }
                    yl0.m8886a0(file, strM4151E);
                    file.setReadable(true, false);
                    str = if2VarM5159c != null ? "switched on" : "set";
                } else {
                    str = "already on";
                }
                return li2.m5068i(str4, ": ", str);
        }
    }

    public /* synthetic */ C0782r(int i, Object obj, Object obj2) {
        this.f11302a = i;
        this.f11303b = obj;
    }

    public /* synthetic */ C0782r(Object obj, int i) {
        this.f11302a = i;
        this.f11303b = obj;
    }
}
