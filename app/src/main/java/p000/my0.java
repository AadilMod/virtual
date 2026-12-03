package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.aadil.virtual.R;
import com.aadil.virtual.helper.MaxHeightScrollView;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class my0 implements rl1, rq0, InterfaceC0086bx, cg1, eu1, so0, a50, zi0, h72, fo1, b00, ai1, u20, ry2 {

    /* JADX INFO: renamed from: c */
    public static volatile my0 f8101c;

    /* JADX INFO: renamed from: d */
    public static final sg1 f8102d = new sg1(16);

    /* JADX INFO: renamed from: e */
    public static final Object f8103e = new Object();

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8104a;

    /* JADX INFO: renamed from: b */
    public final Object f8105b;

    public my0(int i) {
        this.f8104a = i;
        switch (i) {
            case 8:
                this.f8105b = new AtomicLong();
                break;
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                this.f8105b = new my0(24);
                break;
            case 24:
                this.f8105b = new bo1(500L);
                break;
            default:
                this.f8105b = new HashSet();
                break;
        }
    }

    /* JADX INFO: renamed from: G */
    public static boolean m5479G(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    /* JADX INFO: renamed from: M */
    public static String m5480M(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    /* JADX INFO: renamed from: A */
    public Object[] m5481A(String str) {
        JSONArray jSONArrayM5505y = m5505y(str.concat("_loc_args"));
        if (jSONArrayM5505y == null) {
            return null;
        }
        int length = jSONArrayM5505y.length();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jSONArrayM5505y.optString(i);
        }
        return strArr;
    }

    /* JADX INFO: renamed from: B */
    public String m5482B(String str) {
        return m5485E(str.concat("_loc_key"));
    }

    /* JADX INFO: renamed from: C */
    public Long m5483C() {
        String strM5485E = m5485E("gcm.n.event_time");
        if (TextUtils.isEmpty(strM5485E)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strM5485E));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m5480M("gcm.n.event_time") + "(" + strM5485E + ") into a long");
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    public String m5484D(Resources resources, String str, String str2) {
        String strM5485E = m5485E(str2);
        if (!TextUtils.isEmpty(strM5485E)) {
            return strM5485E;
        }
        String strM5482B = m5482B(str2);
        if (TextUtils.isEmpty(strM5482B)) {
            return null;
        }
        int identifier = resources.getIdentifier(strM5482B, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", m5480M(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        Object[] objArrM5481A = m5481A(str2);
        if (objArrM5481A == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrM5481A);
        } catch (MissingFormatArgumentException e) {
            Log.w("NotificationParams", "Missing format argument for " + m5480M(str2) + ": " + Arrays.toString(objArrM5481A) + " Default value will be used.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public String m5485E(String str) {
        Bundle bundle = (Bundle) this.f8105b;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String strReplace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(strReplace)) {
                str = strReplace;
            }
        }
        return bundle.getString(str);
    }

    /* JADX INFO: renamed from: F */
    public long[] m5486F() {
        JSONArray jSONArrayM5505y = m5505y("gcm.n.vibrate_timings");
        if (jSONArrayM5505y == null) {
            return null;
        }
        try {
            if (jSONArrayM5505y.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayM5505y.length();
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = jSONArrayM5505y.optLong(i);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayM5505y + ". Skipping setting vibrateTimings.");
            return null;
        }
    }

    /* JADX INFO: renamed from: H */
    public void m5487H() {
        ((js0) this.f8105b).f6392p.m680M();
    }

    /* JADX INFO: renamed from: I */
    public Bundle m5488I() {
        Bundle bundle = (Bundle) this.f8105b;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    /* JADX INFO: renamed from: J */
    public void m5489J(q52 q52Var, C0361ft c0361ft, C0361ft c0361ft2) {
        boolean zM4375g;
        RecyclerView recyclerView = (RecyclerView) this.f8105b;
        q52Var.m6652n(false);
        j50 j50Var = (j50) recyclerView.f749R;
        if (c0361ft != null) {
            j50Var.getClass();
            int i = c0361ft.f4204a;
            int i2 = c0361ft2.f4204a;
            if (i == i2 && c0361ft.f4205b == c0361ft2.f4205b) {
                j50Var.m4379l(q52Var);
                q52Var.f10702a.setAlpha(0.0f);
                j50Var.f6008i.add(q52Var);
                zM4375g = true;
            } else {
                zM4375g = j50Var.m4375g(q52Var, i, c0361ft.f4205b, i2, c0361ft2.f4205b);
            }
        } else {
            j50Var.m4379l(q52Var);
            q52Var.f10702a.setAlpha(0.0f);
            j50Var.f6008i.add(q52Var);
            zM4375g = true;
        }
        if (zM4375g) {
            recyclerView.m511Q();
        }
    }

    /* JADX INFO: renamed from: K */
    public void m5490K(q52 q52Var, C0361ft c0361ft, C0361ft c0361ft2) {
        boolean zM4375g;
        RecyclerView recyclerView = (RecyclerView) this.f8105b;
        recyclerView.f757b.m3624k(q52Var);
        recyclerView.m524e(q52Var);
        q52Var.m6652n(false);
        j50 j50Var = (j50) recyclerView.f749R;
        j50Var.getClass();
        int i = c0361ft.f4204a;
        int i2 = c0361ft.f4205b;
        View view = q52Var.f10702a;
        int left = c0361ft2 == null ? view.getLeft() : c0361ft2.f4204a;
        int top = c0361ft2 == null ? view.getTop() : c0361ft2.f4205b;
        if (q52Var.m6646h() || (i == left && i2 == top)) {
            j50Var.m4379l(q52Var);
            j50Var.f6007h.add(q52Var);
            zM4375g = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zM4375g = j50Var.m4375g(q52Var, i, i2, left, top);
        }
        if (zM4375g) {
            recyclerView.m511Q();
        }
    }

    /* JADX INFO: renamed from: L */
    public void m5491L(boolean z) {
        qh1 qh1Var = (qh1) this.f8105b;
        qh1Var.f10954Z.m5866r(qh1Var.f10933E, z);
        if (z) {
            qh1Var.m6769p();
        }
    }

    /* JADX INFO: renamed from: N */
    public void m5492N(int i, Object obj, od2 od2Var) {
        C0397gs c0397gs = (C0397gs) this.f8105b;
        c0397gs.m3478B(i, 3);
        od2Var.mo4827i((AbstractC0820s0) obj, c0397gs.f4670a);
        c0397gs.m3478B(i, 4);
    }

    /* JADX INFO: renamed from: O */
    public synchronized sy2 m5493O() {
        sy2 sy2VarM7371E;
        z42 z42Var = (z42) this.f8105b;
        synchronized (z42Var) {
            sy2VarM7371E = sy2.m7371E((h93) ((e93) z42Var.f15249a).m5853b());
        }
        return sy2VarM7371E;
    }

    @Override // p000.ry2
    /* JADX INFO: renamed from: a */
    public int mo5494a() {
        b52 b52Var = (b52) this.f8105b;
        return b52Var.f1167n - b52Var.m942F();
    }

    @Override // p000.a50
    /* JADX INFO: renamed from: b */
    public int mo88b(byte[] bArr, int i) throws z40 {
        int i2 = 0;
        int i3 = 0;
        while (i2 < i && (i3 = ((InputStream) this.f8105b).read(bArr, i2, i - i2)) != -1) {
            i2 += i3;
        }
        if (i2 == 0 && i3 == -1) {
            throw new z40();
        }
        return i2;
    }

    @Override // p000.h72
    /* JADX INFO: renamed from: c */
    public void mo3640c() {
        dn0 dn0Var = ((bn0) this.f8105b).f1356n;
        l41 l41Var = dn0Var.f3059p;
        if (l41Var == null || dn0Var.f3060q == null) {
            return;
        }
        C1027xl c1027xl = l41Var.f7060b;
        Log.isLoggable("FIAM.Display", 4);
        ((na0) dn0Var.f3060q).m5588d();
    }

    @Override // p000.a50
    /* JADX INFO: renamed from: d */
    public short mo89d() throws IOException {
        int i = ((InputStream) this.f8105b).read();
        if (i != -1) {
            return (short) i;
        }
        throw new z40();
    }

    @Override // p000.zi0
    /* JADX INFO: renamed from: e */
    public Object mo2722e() {
        C0925uu c0925uu = (C0925uu) this.f8105b;
        return new fg0((jy0) c0925uu.f12994a, (jy0) c0925uu.f12995b, (jy0) c0925uu.f12996c, (jy0) c0925uu.f12997d, (bg0) c0925uu.f12998e, (bg0) c0925uu.f12999f, (o51) c0925uu.f13000m);
    }

    @Override // p000.rl1
    /* JADX INFO: renamed from: f */
    public void mo3093f(el1 el1Var, boolean z) {
        if (el1Var instanceof im2) {
            ((im2) el1Var).f5666F.mo2766k().m2758c(false);
        }
        rl1 rl1Var = ((C0711p3) this.f8105b).f10107e;
        if (rl1Var != null) {
            rl1Var.mo3093f(el1Var, z);
        }
    }

    @Override // p000.rq0
    /* JADX INFO: renamed from: h */
    public void mo5495h() {
        zx0.m9300q();
        C0899u4 c0899u4 = (C0899u4) this.f8105b;
        c0899u4.f12642c = c0899u4.f12640a.m4331b(new ae0(21));
    }

    @Override // p000.b00
    /* JADX INFO: renamed from: i */
    public void mo815i(Object obj) {
        tw0 tw0Var = (tw0) obj;
        tw0Var.getClass();
        File file = C0661nz.f8742a;
        LoginActivity loginActivity = (LoginActivity) this.f8105b;
        boolean z = tw0Var instanceof qw0;
        String str = z ? "Cancelled by the user: " : "Credential error: ";
        String simpleName = tw0Var.getClass().getSimpleName();
        String strMo1225a = tw0Var.mo1225a();
        String message = tw0Var.getMessage();
        if (message == null) {
            message = "";
        }
        String strM273b0 = al2.m273b0(300, message);
        String str2 = tw0Var instanceof mr1 ? " (no Google account on this phone, or Google Play services cannot show the sign-in sheet)" : "";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(simpleName);
        sb.append(" type=");
        sb.append(strMo1225a);
        sb.append(" msg=");
        C0661nz.m5742s(loginActivity, "GOOGLE SIGN-IN", li2.m5071l(sb, strM273b0, str2), tw0Var);
        String string = z ? null : loginActivity.getString(R.string.sign_in_failed);
        int i = LoginActivity.f1818K;
        loginActivity.m1482v(string);
    }

    @Override // p000.ry2
    /* JADX INFO: renamed from: j */
    public int mo5496j(View view) {
        return (view.getLeft() - ((c52) view.getLayoutParams()).f1573b.left) - ((ViewGroup.MarginLayoutParams) ((c52) view.getLayoutParams())).leftMargin;
    }

    @Override // p000.u20
    /* JADX INFO: renamed from: k */
    public Object mo5497k(ju0 ju0Var, cn2 cn2Var) {
        return ((u20) this.f8105b).mo5497k(new xy1(ju0Var, null, 0), cn2Var);
    }

    @Override // p000.cg1
    /* JADX INFO: renamed from: l */
    public void mo99l() {
        ((AtomicLong) this.f8105b).getAndAdd(1L);
    }

    @Override // p000.a50
    /* JADX INFO: renamed from: m */
    public int mo90m() {
        return mo89d() | (mo89d() << 8);
    }

    @Override // p000.ry2
    /* JADX INFO: renamed from: n */
    public View mo5498n(int i) {
        return ((b52) this.f8105b).m959u(i);
    }

    @Override // p000.ry2
    /* JADX INFO: renamed from: o */
    public int mo5499o() {
        return ((b52) this.f8105b).m941E();
    }

    @Override // p000.b00
    public void onResult(Object obj) {
        xw0 xw0Var = (xw0) obj;
        xw0Var.getClass();
        LoginActivity loginActivity = (LoginActivity) this.f8105b;
        AbstractC0746q1 abstractC0746q1 = xw0Var.f14601a;
        int i = LoginActivity.f1818K;
        if (!(abstractC0746q1 instanceof g10) || !((String) abstractC0746q1.f10621a).equals("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL")) {
            File file = C0661nz.f8742a;
            C0661nz.m5742s(loginActivity, "GOOGLE SIGN-IN", "Unexpected credential type: ".concat((String) abstractC0746q1.f10621a), null);
            loginActivity.m1482v(loginActivity.getString(R.string.sign_in_failed));
            return;
        }
        try {
            FirebaseAuth.getInstance().m1722f(new bz0(mb1.m5301e((Bundle) abstractC0746q1.f10622b).f7562c, null)).addOnCompleteListener(loginActivity, new C1084z4(loginActivity, 28));
        } catch (mz0 e) {
            File file2 = C0661nz.f8742a;
            C0661nz.m5742s(loginActivity, "GOOGLE SIGN-IN", "Could not read the Google ID token", e);
            loginActivity.m1482v(loginActivity.getString(R.string.sign_in_failed));
        }
    }

    @Override // p000.ry2
    /* JADX INFO: renamed from: p */
    public int mo5500p(View view) {
        return view.getRight() + ((c52) view.getLayoutParams()).f1573b.right + ((ViewGroup.MarginLayoutParams) ((c52) view.getLayoutParams())).rightMargin;
    }

    @Override // p000.u20
    /* JADX INFO: renamed from: q */
    public so0 mo5501q() {
        return ((u20) this.f8105b).mo5501q();
    }

    @Override // p000.eu1
    /* JADX INFO: renamed from: r */
    public y23 mo2816r(View view, y23 y23Var) {
        int i = this.f8104a;
        Object obj = this.f8105b;
        switch (i) {
            case 9:
                AbstractC0459ih abstractC0459ih = (AbstractC0459ih) obj;
                abstractC0459ih.f5548m = y23Var.m8717a();
                abstractC0459ih.f5549n = y23Var.m8718b();
                abstractC0459ih.f5550o = y23Var.m8719c();
                abstractC0459ih.m4103e();
                break;
            default:
                DialogC0608mj dialogC0608mj = (DialogC0608mj) obj;
                C0571lj c0571lj = dialogC0608mj.f7837t;
                if (c0571lj != null) {
                    dialogC0608mj.f7830m.f2027a0.remove(c0571lj);
                }
                C0571lj c0571lj2 = new C0571lj(dialogC0608mj.f7833p, y23Var);
                dialogC0608mj.f7837t = c0571lj2;
                c0571lj2.m5084e(dialogC0608mj.getWindow());
                BottomSheetBehavior bottomSheetBehavior = dialogC0608mj.f7830m;
                C0571lj c0571lj3 = dialogC0608mj.f7837t;
                ArrayList arrayList = bottomSheetBehavior.f2027a0;
                if (!arrayList.contains(c0571lj3)) {
                    arrayList.add(c0571lj3);
                }
                break;
        }
        return y23Var;
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return new d31((my0) this.f8105b);
    }

    @Override // p000.a50
    public long skip(long j) throws IOException {
        InputStream inputStream = (InputStream) this.f8105b;
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                jSkip = 1;
            }
            j2 -= jSkip;
        }
        return j - j2;
    }

    @Override // p000.so0
    /* JADX INFO: renamed from: t */
    public Object mo822t(to0 to0Var, AbstractC0704ox abstractC0704ox) throws Throwable {
        Object objMo822t = ((te0) this.f8105b).mo822t(new f30(to0Var, 0), abstractC0704ox);
        return objMo822t == EnumC0475iy.f5865a ? objMo822t : fu2.f4218a;
    }

    /* JADX INFO: renamed from: u */
    public oz2 m5502u(Class cls) {
        String canonicalName;
        String strM6897e;
        C0845sp c0845spM8739a = y52.m8739a(cls);
        if2 if2Var = (if2) this.f8105b;
        Map map = C0845sp.f12081b;
        Class cls2 = c0845spM8739a.f12082a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            canonicalName = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            canonicalName = (!componentType.isPrimitive() || (strM6897e = r43.m6897e(componentType.getName())) == null) ? null : strM6897e.concat("Array");
            if (canonicalName == null) {
                canonicalName = "kotlin.Array";
            }
        } else {
            String strM6897e2 = r43.m6897e(cls2.getName());
            canonicalName = strM6897e2 == null ? cls2.getCanonicalName() : strM6897e2;
        }
        if (canonicalName != null) {
            return if2Var.m4043S(c0845spM8739a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        }
        pt1.m6581o("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // p000.rl1
    /* JADX INFO: renamed from: v */
    public boolean mo3094v(el1 el1Var) {
        C0711p3 c0711p3 = (C0711p3) this.f8105b;
        if (el1Var == c0711p3.f10105c) {
            return false;
        }
        c0711p3.f10102E = ((im2) el1Var).f5667G.f5040a;
        rl1 rl1Var = c0711p3.f10107e;
        if (rl1Var != null) {
            return rl1Var.mo3094v(el1Var);
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public boolean m5503w(String str) {
        String strM5485E = m5485E(str);
        return "1".equals(strM5485E) || Boolean.parseBoolean(strM5485E);
    }

    /* JADX INFO: renamed from: x */
    public Integer m5504x(String str) {
        String strM5485E = m5485E(str);
        if (TextUtils.isEmpty(strM5485E)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strM5485E));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m5480M(str) + "(" + strM5485E + ") into an int");
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    public JSONArray m5505y(String str) {
        String strM5485E = m5485E(str);
        if (TextUtils.isEmpty(strM5485E)) {
            return null;
        }
        try {
            return new JSONArray(strM5485E);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + m5480M(str) + ": " + strM5485E + ", falling back to default");
            return null;
        }
    }

    /* JADX INFO: renamed from: z */
    public int[] m5506z() {
        JSONArray jSONArrayM5505y = m5505y("gcm.n.light_settings");
        if (jSONArrayM5505y == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayM5505y.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            int color = Color.parseColor(jSONArrayM5505y.optString(0));
            if (color == -16777216) {
                throw new IllegalArgumentException("Transparent color is invalid");
            }
            iArr[0] = color;
            iArr[1] = jSONArrayM5505y.optInt(1);
            iArr[2] = jSONArrayM5505y.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM5505y + ". " + e.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (JSONException unused) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM5505y + ". Skipping setting LightSettings");
            return null;
        }
    }

    public my0(C0463il c0463il) {
        this.f8104a = 2;
        Context context = (Context) c0463il.f5643a;
        String str = (String) c0463il.f5644b;
        String str2 = (String) c0463il.f5645c;
        if (str != null) {
            Context applicationContext = context.getApplicationContext();
            if (str2 == null) {
                PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
            } else {
                applicationContext.getSharedPreferences(str2, 0).edit();
            }
            this.f8105b = (z42) c0463il.f5650h;
            return;
        }
        pt1.m6581o("keysetName cannot be null");
        throw null;
    }

    public my0(C0397gs c0397gs) {
        this.f8104a = 11;
        a71.m104a(c0397gs, "output");
        this.f8105b = c0397gs;
        c0397gs.f4670a = this;
    }

    public /* synthetic */ my0(Object obj, int i) {
        this.f8104a = i;
        this.f8105b = obj;
    }

    public my0(LinearLayout linearLayout, MaterialButton materialButton, MaterialButton materialButton2, MaxHeightScrollView maxHeightScrollView, TextView textView, WebView webView) {
        this.f8104a = 14;
        this.f8105b = maxHeightScrollView;
    }

    public my0(sz2 sz2Var, rz2 rz2Var) {
        this.f8104a = 1;
        sz2Var.getClass();
        C1115zz c1115zz = C1115zz.f15783b;
        c1115zz.getClass();
        this.f8105b = new if2(sz2Var, rz2Var, c1115zz);
    }

    public my0(Bundle bundle) {
        this.f8104a = 25;
        if (bundle != null) {
            this.f8105b = new Bundle(bundle);
        } else {
            C0933v1.m7865l("data");
            throw null;
        }
    }
}
