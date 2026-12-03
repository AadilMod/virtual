package p000;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.common.api.Status;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.firebase.auth.FirebaseAuth;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class z42 implements ry2, kr2, InterfaceC0822s2, cl1, dl3 {

    /* JADX INFO: renamed from: a */
    public final Object f15249a;

    public z42(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            this.f15249a = Collections.EMPTY_LIST;
        } else {
            this.f15249a = Collections.unmodifiableList(arrayList);
        }
    }

    /* JADX INFO: renamed from: s */
    public static z42 m9056s(JSONArray jSONArray) throws JSONException {
        rc3 rc3Var;
        if (jSONArray == null || jSONArray.length() == 0) {
            return new z42(new ArrayList());
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject == null) {
                rc3Var = new rc3();
            } else {
                String strM9217a = zk2.m9217a(jSONObject.optString("federatedId"));
                String strM9217a2 = zk2.m9217a(jSONObject.optString("displayName"));
                String strM9217a3 = zk2.m9217a(jSONObject.optString("photoUrl"));
                String strM9217a4 = zk2.m9217a(jSONObject.optString("providerId"));
                String strM9217a5 = zk2.m9217a(jSONObject.optString("phoneNumber"));
                String strM9217a6 = zk2.m9217a(jSONObject.optString("email"));
                rc3 rc3Var2 = new rc3();
                rc3Var2.f11467a = strM9217a;
                rc3Var2.f11468b = strM9217a2;
                rc3Var2.f11469c = strM9217a3;
                rc3Var2.f11470d = strM9217a4;
                rc3Var2.f11471e = null;
                rc3Var2.f11472f = strM9217a5;
                rc3Var2.f11473g = strM9217a6;
                rc3Var = rc3Var2;
            }
            arrayList.add(rc3Var);
        }
        return new z42(arrayList);
    }

    /* JADX INFO: renamed from: t */
    public static z42 m9057t() {
        Pattern patternCompile = Pattern.compile("[.-]");
        im3 im3Var = new im3(patternCompile);
        Matcher matcher = patternCompile.matcher("");
        matcher.getClass();
        if (!matcher.matches()) {
            return new z42(new b02(im3Var));
        }
        pt1.m6581o(xx0.m8695y("The pattern may not match the empty string: %s", im3Var));
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static z42 m9058u(sy2 sy2Var) {
        try {
            h93 h93VarM7380H = sy2Var.m7380H();
            od3 od3Var = (od3) h93VarM7380H.mo136p(5);
            od3Var.m5852a(h93VarM7380H);
            return new z42((e93) od3Var);
        } catch (GeneralSecurityException e) {
            throw new IllegalArgumentException("Cannot create KeysetManager: key cannot be serialized", e);
        }
    }

    /* JADX INFO: renamed from: v */
    public static z42 m9059v(int i) {
        return new z42(sa3.m7230a(gp3.m3459a(i)));
    }

    /* JADX INFO: renamed from: x */
    public static void m9060x(z42 z42Var, wc3 wc3Var, sy2 sy2Var, fc3 fc3Var) {
        if (!wc3Var.f13822a && TextUtils.isEmpty(wc3Var.f13833r)) {
            z42Var.m9067r(new pc3(wc3Var.f13824c, wc3Var.f13823b, Long.valueOf(wc3Var.f13825d)), wc3Var.f13828m, wc3Var.f13827f, Boolean.valueOf(wc3Var.f13829n), wc3Var.m8232a(), sy2Var, fc3Var);
            return;
        }
        sy2Var.mo6940g(new sy2(wc3Var.f13822a ? new Status(17012, null, null, null) : mb1.m5288F(wc3Var.f13833r), wc3Var.m8232a(), wc3Var.f13826e, wc3Var.f13835t));
    }

    @Override // p000.ry2
    /* JADX INFO: renamed from: a */
    public int mo5494a() {
        b52 b52Var = (b52) this.f15249a;
        return b52Var.f1168o - b52Var.m940D();
    }

    @Override // p000.dl3
    /* JADX INFO: renamed from: b */
    public void mo817b(pc3 pc3Var, va3 va3Var) {
        do0.m2306i(pc3Var);
        do0.m2306i(va3Var);
        va3Var.f13239a = pc3Var;
        FirebaseAuth.m1719i((FirebaseAuth) this.f15249a, va3Var, pc3Var, true, false);
    }

    /* JADX INFO: renamed from: c */
    public zs1 m9061c(HashMap map, ph2 ph2Var) {
        if (map.getClass().isArray()) {
            pt1.m6581o("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was an array");
            return null;
        }
        gx2 gx2VarM9062g = m9062g(e10.m2505h(map, d10.f2807e), ph2Var);
        if (gx2VarM9062g.m3563X()) {
            return new zs1(gx2VarM9062g);
        }
        SecureRandom secureRandom = jw2.f6436a;
        pt1.m6581o("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was of type: ".concat(map.getClass().getName()));
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void mo4795d() {
        View view = (View) this.f15249a;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // p000.kr2
    /* JADX INFO: renamed from: e */
    public void mo4856e(String str) {
        l72 l72Var = (l72) this.f15249a;
        l72Var.f7105i.m7205p("Auth token changed, triggering auth token refresh", null, new Object[0]);
        fx1 fx1Var = l72Var.f7099c;
        fx1Var.f4282y.m7205p("Auth token refreshed.", null, new Object[0]);
        fx1Var.f4274q = str;
        if (fx1Var.m3175a()) {
            if (str != null) {
                fx1Var.m3184j(false);
                return;
            }
            xx0.m8679h(fx1Var.m3175a(), "Must be connected to send unauth.", new Object[0]);
            xx0.m8679h(fx1Var.f4274q == null, "Auth token must not be set.", new Object[0]);
            fx1Var.m3188n("unauth", false, Collections.EMPTY_MAP, null);
        }
    }

    @Override // p000.InterfaceC0822s2
    /* JADX INFO: renamed from: f */
    public boolean mo819f(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f15249a;
        if (!swipeDismissBehavior.mo1540v(view)) {
            return false;
        }
        boolean z = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.f1996e;
        int width = (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth();
        WeakHashMap weakHashMap = fz2.f4305a;
        view.offsetLeftAndRight(width);
        view.setAlpha(0.0f);
        w73 w73Var = swipeDismissBehavior.f1993b;
        if (w73Var != null) {
            w73Var.m8166u(view);
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public gx2 m9062g(Object obj, ph2 ph2Var) {
        nk0 nk0Var = (nk0) ph2Var.f10337d;
        d10 d10Var = (d10) ph2Var.f10336c;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.isEmpty()) {
                if (nk0Var != null && !nk0Var.isEmpty()) {
                    ((HashSet) d10Var.f2810c).add(nk0Var);
                }
                fx2 fx2VarM3539b0 = gx2.m3539b0();
                fx2VarM3539b0.m3194l(ri1.m7001u());
                return (gx2) fx2VarM3539b0.m3525b();
            }
            pi1 pi1VarM7002z = ri1.m7002z();
            for (Map.Entry entry : map.entrySet()) {
                if (!(entry.getKey() instanceof String)) {
                    throw ph2Var.m6487f(String.format("Non-String Map key (%s) is not allowed", entry.getValue()));
                }
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                ph2 ph2Var2 = new ph2(d10Var, nk0Var == null ? null : (nk0) nk0Var.m7279d(str), false);
                if (str.isEmpty()) {
                    throw ph2Var2.m6487f("Document fields must not be empty");
                }
                if (ph2Var2.m6488h() && str.startsWith("__") && str.endsWith("__")) {
                    throw ph2Var2.m6487f("Document fields cannot begin and end with \"__\"");
                }
                gx2 gx2VarM9062g = m9062g(value, ph2Var2);
                if (gx2VarM9062g != null) {
                    pi1VarM7002z.m6495h(gx2VarM9062g, str);
                }
            }
            fx2 fx2VarM3539b1 = gx2.m3539b0();
            fx2VarM3539b1.m3193k(pi1VarM7002z);
            return (gx2) fx2VarM3539b1.m3525b();
        }
        if (obj instanceof xk0) {
            xk0 xk0Var = (xk0) obj;
            if (!ph2Var.m6488h()) {
                throw ph2Var.m6487f(xk0Var.mo7998a().concat("() can only be used with set() and update()"));
            }
            if (nk0Var == null) {
                throw ph2Var.m6487f(xk0Var.mo7998a().concat("() is not currently supported inside arrays"));
            }
            if (xk0Var instanceof uk0) {
                int i = d10Var.f2809b;
                if (i == 2) {
                    ((HashSet) d10Var.f2810c).add(nk0Var);
                    return null;
                }
                if (i != 3) {
                    throw ph2Var.m6487f("FieldValue.delete() can only be used with update() and set() with SetOptions.merge()");
                }
                iw2.m4271v(nk0Var.f11958a.size() > 0, "FieldValue.delete() at the top level should have already been handled.", new Object[0]);
                throw ph2Var.m6487f("FieldValue.delete() can only appear at the top level of your update data");
            }
            if (xk0Var instanceof wk0) {
                ((ArrayList) d10Var.f2811d).add(new rk0(nk0Var, bf2.f1264a));
                return null;
            }
            if (xk0Var instanceof vk0) {
                ((ArrayList) d10Var.f2811d).add(new rk0(nk0Var, new qs1(m9063i(((vk0) xk0Var).f13404b))));
                return null;
            }
            SecureRandom secureRandom = jw2.f6436a;
            iw2.m4262l("Unknown FieldValue type: %s", xk0Var.getClass().getName());
            throw null;
        }
        if (nk0Var != null) {
            ((HashSet) d10Var.f2810c).add(nk0Var);
        }
        if (obj instanceof List) {
            if (ph2Var.f10335b && d10Var.f2809b != 5) {
                throw ph2Var.m6487f("Nested arrays are not supported");
            }
            C0270db c0270dbM2628A = C0306eb.m2628A();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                gx2 gx2VarM9062g2 = m9062g(it.next(), new ph2(d10Var, (nk0) null, true));
                if (gx2VarM9062g2 == null) {
                    fx2 fx2VarM3539b2 = gx2.m3539b0();
                    fx2VarM3539b2.m3195m();
                    gx2VarM9062g2 = (gx2) fx2VarM3539b2.m3525b();
                }
                c0270dbM2628A.m3527d();
                C0306eb.m2629t((C0306eb) c0270dbM2628A.f4710b, gx2VarM9062g2);
            }
            fx2 fx2VarM3539b3 = gx2.m3539b0();
            fx2VarM3539b3.m3190h(c0270dbM2628A);
            return (gx2) fx2VarM3539b3.m3525b();
        }
        if (obj == null) {
            return rx2.f11717c;
        }
        if (obj.getClass().isArray()) {
            throw ph2Var.m6487f("Arrays are not supported; use a List instead");
        }
        if (obj instanceof nb0) {
            nb0 nb0Var = (nb0) obj;
            w30 w30Var = nb0Var.f8350b.f2424c;
            w30 w30Var2 = (w30) this.f15249a;
            if (w30Var.equals(w30Var2)) {
                return rx2.m7127m(nb0Var);
            }
            String str2 = w30Var.f13703a;
            String str3 = w30Var.f13704b;
            String str4 = w30Var2.f13703a;
            String str5 = w30Var2.f13704b;
            StringBuilder sbM5074o = li2.m5074o("Document reference is for database ", str2, "/", str3, " but should be for database ");
            sbM5074o.append(str4);
            sbM5074o.append("/");
            sbM5074o.append(str5);
            throw ph2Var.m6487f(sbM5074o.toString());
        }
        if (obj instanceof ni0) {
            throw ph2Var.m6487f("Pipeline expressions are not supported user objects");
        }
        if (obj instanceof cy2) {
            pi1 pi1VarM7002z2 = ri1.m7002z();
            pi1VarM7002z2.m6495h(rx2.f11720f, "__type__");
            ArrayList arrayList = new ArrayList();
            for (double d : (double[]) ((cy2) obj).f2783a.clone()) {
                arrayList.add(Double.valueOf(d));
            }
            pi1VarM7002z2.m6495h(m9062g(arrayList, ph2Var), "value");
            fx2 fx2VarM3539b4 = gx2.m3539b0();
            fx2VarM3539b4.m3193k(pi1VarM7002z2);
            return (gx2) fx2VarM3539b4.m3525b();
        }
        if (obj instanceof wn1) {
            pi1 pi1VarM7002z3 = ri1.m7002z();
            fx2 fx2VarM3539b5 = gx2.m3539b0();
            fx2VarM3539b5.m3195m();
            pi1VarM7002z3.m6495h((gx2) fx2VarM3539b5.m3525b(), "__min__");
            fx2 fx2VarM3539b6 = gx2.m3539b0();
            fx2VarM3539b6.m3193k(pi1VarM7002z3);
            return (gx2) fx2VarM3539b6.m3525b();
        }
        if (obj instanceof wj1) {
            pi1 pi1VarM7002z4 = ri1.m7002z();
            fx2 fx2VarM3539b7 = gx2.m3539b0();
            fx2VarM3539b7.m3195m();
            pi1VarM7002z4.m6495h((gx2) fx2VarM3539b7.m3525b(), "__max__");
            fx2 fx2VarM3539b8 = gx2.m3539b0();
            fx2VarM3539b8.m3193k(pi1VarM7002z4);
            return (gx2) fx2VarM3539b8.m3525b();
        }
        if (obj instanceof C0682oj) {
            pi1 pi1VarM7002z5 = ri1.m7002z();
            fx2 fx2VarM3539b9 = gx2.m3539b0();
            fx2VarM3539b9.m3197o(((C0682oj) obj).f9048a);
            pi1VarM7002z5.m6495h((gx2) fx2VarM3539b9.m3525b(), "__oid__");
            fx2 fx2VarM3539b10 = gx2.m3539b0();
            fx2VarM3539b10.m3193k(pi1VarM7002z5);
            return (gx2) fx2VarM3539b10.m3525b();
        }
        if (obj instanceof C0727pj) {
            C0727pj c0727pj = (C0727pj) obj;
            pi1 pi1VarM7002z6 = ri1.m7002z();
            fx2 fx2VarM3539b11 = gx2.m3539b0();
            fx2VarM3539b11.m3192j(c0727pj.f10352a);
            pi1VarM7002z6.m6495h((gx2) fx2VarM3539b11.m3525b(), "seconds");
            fx2 fx2VarM3539b12 = gx2.m3539b0();
            fx2VarM3539b12.m3192j(c0727pj.f10353b);
            pi1VarM7002z6.m6495h((gx2) fx2VarM3539b12.m3525b(), "increment");
            pi1 pi1VarM7002z7 = ri1.m7002z();
            fx2 fx2VarM3539b13 = gx2.m3539b0();
            fx2VarM3539b13.m3193k(pi1VarM7002z6);
            pi1VarM7002z7.m6495h((gx2) fx2VarM3539b13.m3525b(), "__request_timestamp__");
            fx2 fx2VarM3539b14 = gx2.m3539b0();
            fx2VarM3539b14.m3193k(pi1VarM7002z7);
            return (gx2) fx2VarM3539b14.m3525b();
        }
        if (obj instanceof C0644ni) {
            C0644ni c0644ni = (C0644ni) obj;
            int i2 = c0644ni.f8486b;
            if (i2 == 0) {
                return rx2.m7126l(c0644ni);
            }
            pi1 pi1VarM7002z8 = ri1.m7002z();
            fx2 fx2VarM3539b15 = gx2.m3539b0();
            AbstractC0074bl abstractC0074blM1091v = AbstractC0074bl.m1078w(new byte[]{(byte) i2}, 0, 1).m1091v(c0644ni.f8485a);
            fx2VarM3539b15.m3527d();
            gx2.m3542v((gx2) fx2VarM3539b15.f4710b, abstractC0074blM1091v);
            pi1VarM7002z8.m6495h((gx2) fx2VarM3539b15.m3525b(), "__binary__");
            fx2 fx2VarM3539b16 = gx2.m3539b0();
            fx2VarM3539b16.m3193k(pi1VarM7002z8);
            return (gx2) fx2VarM3539b16.m3525b();
        }
        if (!(obj instanceof d62)) {
            if (obj instanceof n61) {
                return rx2.m7137w(((n61) obj).f8245a);
            }
            if (obj instanceof g40) {
                return rx2.m7135u(((g40) obj).f4355a);
            }
            try {
                return rx2.m7124j(obj);
            } catch (IllegalArgumentException unused) {
                SecureRandom secureRandom2 = jw2.f6436a;
                throw ph2Var.m6487f("Unsupported type: ".concat(obj.getClass().getName()));
            }
        }
        d62 d62Var = (d62) obj;
        pi1 pi1VarM7002z9 = ri1.m7002z();
        fx2 fx2VarM3539b17 = gx2.m3539b0();
        fx2VarM3539b17.m3197o(d62Var.f2871a);
        pi1VarM7002z9.m6495h((gx2) fx2VarM3539b17.m3525b(), "pattern");
        fx2 fx2VarM3539b18 = gx2.m3539b0();
        fx2VarM3539b18.m3197o(d62Var.f2872b);
        pi1VarM7002z9.m6495h((gx2) fx2VarM3539b18.m3525b(), "options");
        pi1 pi1VarM7002z10 = ri1.m7002z();
        fx2 fx2VarM3539b19 = gx2.m3539b0();
        fx2VarM3539b19.m3193k(pi1VarM7002z9);
        pi1VarM7002z10.m6495h((gx2) fx2VarM3539b19.m3525b(), "__regex__");
        fx2 fx2VarM3539b20 = gx2.m3539b0();
        fx2VarM3539b20.m3193k(pi1VarM7002z10);
        return (gx2) fx2VarM3539b20.m3525b();
    }

    @Override // p000.cl1
    /* JADX INFO: renamed from: h */
    public boolean mo1444h(el1 el1Var, MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: renamed from: i */
    public gx2 m9063i(Object obj) {
        d10 d10Var = new d10(4);
        gx2 gx2VarM9062g = m9062g(e10.m2505h(obj, d10.f2807e), new ph2(d10Var, nk0.f8515e, false));
        iw2.m4271v(gx2VarM9062g != null, "Parsed data should not be null.", new Object[0]);
        iw2.m4271v(((ArrayList) d10Var.f2811d).isEmpty(), "Field transforms should have been disallowed.", new Object[0]);
        return gx2VarM9062g;
    }

    @Override // p000.ry2
    /* JADX INFO: renamed from: j */
    public int mo5496j(View view) {
        return (view.getTop() - ((c52) view.getLayoutParams()).f1573b.top) - ((ViewGroup.MarginLayoutParams) ((c52) view.getLayoutParams())).topMargin;
    }

    @Override // p000.cl1
    /* JADX INFO: renamed from: k */
    public void mo1445k(el1 el1Var) {
        Toolbar toolbar = (Toolbar) this.f15249a;
        C0711p3 c0711p3 = toolbar.f569a.f531z;
        if (c0711p3 == null || !c0711p3.m6400h()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.f558M.f11802c).iterator();
            while (it.hasNext()) {
                ((us0) it.next()).f12980a.m714s();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m9064l(String str, boolean z) {
        hm0 hm0Var = (hm0) this.f15249a;
        hm0Var.m3763b();
        SharedPreferences.Editor editorEdit = ((Application) hm0Var.f5066a).getSharedPreferences("com.google.firebase.inappmessaging", 0).edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: m */
    public void m9065m(String str, fc3 fc3Var) {
        do0.m2304g(str);
        pc3 pc3VarM6446c = pc3.m6446c(str);
        if (pc3VarM6446c.m6448e()) {
            fc3Var.mo821l(pc3VarM6446c);
            return;
        }
        mg3 mg3Var = new mg3(pc3VarM6446c.f10273a, 10);
        C0925uu c0925uu = (C0925uu) this.f15249a;
        s82 s82Var = new s82();
        s82Var.f11874a = fc3Var;
        ac3 ac3Var = (ac3) c0925uu.f12996c;
        by0.m1234I(ac3Var.m6625t("/token", (String) c0925uu.f12999f), mg3Var, s82Var, new pc3(), (ya3) ac3Var.f10622b);
    }

    @Override // p000.ry2
    /* JADX INFO: renamed from: n */
    public View mo5498n(int i) {
        return ((b52) this.f15249a).m959u(i);
    }

    @Override // p000.ry2
    /* JADX INFO: renamed from: o */
    public int mo5499o() {
        return ((b52) this.f15249a).m943G();
    }

    @Override // p000.ry2
    /* JADX INFO: renamed from: p */
    public int mo5500p(View view) {
        return view.getBottom() + ((c52) view.getLayoutParams()).f1573b.bottom + ((ViewGroup.MarginLayoutParams) ((c52) view.getLayoutParams())).bottomMargin;
    }

    /* JADX INFO: renamed from: q */
    public void m9066q(kc3 kc3Var, sy2 sy2Var) {
        xa3 xa3Var = new xa3(this, sy2Var, 1);
        C0925uu c0925uu = (C0925uu) this.f15249a;
        c0925uu.getClass();
        ac3 ac3Var = (ac3) c0925uu.f12994a;
        by0.m1234I(ac3Var.m6625t("/emailLinkSignin", (String) c0925uu.f12999f), kc3Var, xa3Var, new lc3(), (ya3) ac3Var.f10622b);
    }

    /* JADX INFO: renamed from: r */
    public void m9067r(pc3 pc3Var, String str, String str2, Boolean bool, wh3 wh3Var, sy2 sy2Var, fc3 fc3Var) {
        ii3 ii3Var = new ii3(pc3Var.f10274b);
        ur2 ur2Var = new ur2(this, fc3Var, str2, str, bool, wh3Var, sy2Var, pc3Var);
        C0925uu c0925uu = (C0925uu) this.f15249a;
        c0925uu.getClass();
        ac3 ac3Var = (ac3) c0925uu.f12994a;
        by0.m1234I(ac3Var.m6625t("/getAccountInfo", (String) c0925uu.f12999f), ii3Var, ur2Var, new mc3(), (ya3) ac3Var.f10622b);
    }

    /* JADX INFO: renamed from: w */
    public List m9068w(String str) {
        str.getClass();
        Iterator itMo820i = ((sp3) this.f15249a).mo820i(this, str);
        ArrayList arrayList = new ArrayList();
        while (true) {
            io3 io3Var = (io3) itMo820i;
            if (!io3Var.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) io3Var.next());
        }
    }

    public z42() {
        this.f15249a = new ArrayList();
    }

    public z42(FirebaseAuth firebaseAuth) {
        Objects.requireNonNull(firebaseAuth);
        this.f15249a = firebaseAuth;
    }

    public /* synthetic */ z42(Object obj) {
        this.f15249a = obj;
    }

    public z42(LinearLayout linearLayout, TextView textView, EditText editText) {
        this.f15249a = editText;
    }
}
