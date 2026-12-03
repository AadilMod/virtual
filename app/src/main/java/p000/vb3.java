package p000;

import android.text.TextUtils;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class vb3 {

    /* JADX INFO: renamed from: b */
    public static final e31 f13272b = new e31("FirebaseAuth", new String[]{"FirebaseAuthFallback:"});

    /* JADX INFO: renamed from: a */
    public final z42 f13273a;

    public vb3(hm0 hm0Var, ScheduledExecutorService scheduledExecutorService) throws Throwable {
        do0.m2306i(hm0Var);
        hm0Var.m3763b();
        do0.m2306i(hm0Var.f5066a);
        dv1 dv1VarM2399b = dv1.m2399b();
        C0925uu c0925uu = new C0925uu();
        c0925uu.f12998e = hm0Var;
        hm0Var.m3763b();
        String str = hm0Var.f5068c.f13458a;
        c0925uu.f12999f = str;
        hm0Var.m3763b();
        hm0Var.f5068c.getClass();
        c0925uu.f12997d = dv1VarM2399b;
        c0925uu.f12996c = null;
        c0925uu.f12994a = null;
        c0925uu.f12995b = null;
        String strM2442A = dy0.m2442A("firebear.secureToken");
        if (TextUtils.isEmpty(strM2442A)) {
            C0942va c0942va = ic3.f5476a;
            synchronized (c0942va) {
                if (c0942va.get(str) != null) {
                    throw new ClassCastException();
                }
            }
            strM2442A = "https://".concat("securetoken.googleapis.com/v1");
        } else {
            Log.e("LocalClient", "Found hermetic configuration for secureToken URL: ".concat(String.valueOf(strM2442A)));
        }
        if (((ac3) c0925uu.f12996c) == null) {
            c0925uu.f12996c = new ac3(strM2442A, c0925uu.m7812p());
        }
        String strM2442A2 = dy0.m2442A("firebear.identityToolkit");
        if (TextUtils.isEmpty(strM2442A2)) {
            strM2442A2 = ic3.m4008b(str);
        } else {
            Log.e("LocalClient", "Found hermetic configuration for identityToolkit URL: ".concat(String.valueOf(strM2442A2)));
        }
        if (((ac3) c0925uu.f12994a) == null) {
            c0925uu.f12994a = new ac3(strM2442A2, c0925uu.m7812p());
        }
        String strM2442A3 = dy0.m2442A("firebear.identityToolkitV2");
        if (TextUtils.isEmpty(strM2442A3)) {
            C0942va c0942va2 = ic3.f5476a;
            synchronized (c0942va2) {
                if (c0942va2.get(str) != null) {
                    throw new ClassCastException();
                }
            }
            strM2442A3 = "https://".concat("identitytoolkit.googleapis.com/v2");
        } else {
            Log.e("LocalClient", "Found hermetic configuration for identityToolkitV2 URL: ".concat(String.valueOf(strM2442A3)));
        }
        if (((ac3) c0925uu.f12995b) == null) {
            c0925uu.f12995b = new ac3(strM2442A3, c0925uu.m7812p());
        }
        ((gb3) hm0Var.m3764c(gb3.class)).getClass();
        C0942va c0942va3 = ic3.f5477b;
        synchronized (c0942va3) {
            try {
                if (c0942va3.containsKey(str)) {
                    ((List) c0942va3.get(str)).add(new WeakReference(c0925uu));
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new WeakReference(c0925uu));
                    c0942va3.put(str, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f13273a = new z42(c0925uu);
        new hc3(scheduledExecutorService);
    }

    /* JADX INFO: renamed from: a */
    public final void m7969a(kc3 kc3Var, rb3 rb3Var) {
        do0.m2306i(rb3Var);
        do0.m2306i(kc3Var.f6732c);
        de0 de0Var = kc3Var.f6732c;
        String str = kc3Var.f6734e;
        sy2 sy2Var = new sy2(rb3Var, f13272b);
        z42 z42Var = this.f13273a;
        z42Var.getClass();
        do0.m2306i(de0Var);
        if (de0Var.f2962e) {
            z42Var.m9065m(de0Var.f2961d, new ya3(z42Var, de0Var, str, sy2Var));
        } else {
            z42Var.m9066q(new kc3(de0Var, null, str), sy2Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7970b(gx1 gx1Var, String str, rb3 rb3Var) {
        do0.m2306i(rb3Var);
        do0.m2306i(gx1Var);
        yc3 yc3VarM2067I = cy0.m2067I(gx1Var);
        yc3VarM2067I.f14872m = str;
        sy2 sy2Var = new sy2(rb3Var, f13272b);
        z42 z42Var = this.f13273a;
        z42Var.getClass();
        xa3 xa3Var = new xa3(z42Var, sy2Var, 2);
        C0925uu c0925uu = (C0925uu) z42Var.f15249a;
        ac3 ac3Var = (ac3) c0925uu.f12994a;
        by0.m1234I(ac3Var.m6625t("/verifyPhoneNumber", (String) c0925uu.f12999f), yc3VarM2067I, xa3Var, new zc3(), (ya3) ac3Var.f10622b);
    }

    /* JADX INFO: renamed from: c */
    public final void m7971c(vc3 vc3Var, rb3 rb3Var) {
        do0.m2306i(vc3Var);
        do0.m2306i(rb3Var);
        sy2 sy2Var = new sy2(rb3Var, f13272b);
        z42 z42Var = this.f13273a;
        z42Var.getClass();
        vc3Var.f13306u = true;
        xa3 xa3Var = new xa3(z42Var, sy2Var, 3);
        C0925uu c0925uu = (C0925uu) z42Var.f15249a;
        c0925uu.getClass();
        ac3 ac3Var = (ac3) c0925uu.f12994a;
        by0.m1234I(ac3Var.m6625t("/verifyAssertion", (String) c0925uu.f12999f), vc3Var, xa3Var, new wc3(), (ya3) ac3Var.f10622b);
    }

    /* JADX INFO: renamed from: d */
    public final void m7972d(String str, String str2, String str3, String str4, rb3 rb3Var) {
        do0.m2304g(str);
        do0.m2304g(str2);
        do0.m2306i(rb3Var);
        sy2 sy2Var = new sy2(rb3Var, f13272b);
        z42 z42Var = this.f13273a;
        z42Var.getClass();
        do0.m2304g(str);
        do0.m2304g(str2);
        u12 u12Var = new u12(1, str, str2, str3, str4);
        xa3 xa3Var = new xa3(z42Var, sy2Var, 0);
        C0925uu c0925uu = (C0925uu) z42Var.f15249a;
        c0925uu.getClass();
        ac3 ac3Var = (ac3) c0925uu.f12994a;
        by0.m1234I(ac3Var.m6625t("/verifyPassword", (String) c0925uu.f12999f), u12Var, xa3Var, new xc3(), (ya3) ac3Var.f10622b);
    }
}
