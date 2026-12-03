package p000;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class kc3 implements bc3 {

    /* JADX INFO: renamed from: a */
    public final String f6730a;

    /* JADX INFO: renamed from: b */
    public final String f6731b;

    /* JADX INFO: renamed from: c */
    public final de0 f6732c;

    /* JADX INFO: renamed from: d */
    public final String f6733d;

    /* JADX INFO: renamed from: e */
    public final String f6734e;

    static {
        String simpleName = kc3.class.getSimpleName();
        String[] strArr = new String[0];
        if (strArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str);
            }
            sb.append("] ");
        }
        Object[] objArr = {simpleName, 23};
        if (!(simpleName.length() <= 23)) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        for (int i = 2; i <= 7 && !Log.isLoggable(simpleName, i); i++) {
        }
    }

    public kc3(de0 de0Var, String str, String str2) {
        do0.m2306i(de0Var);
        this.f6732c = de0Var;
        String str3 = de0Var.f2958a;
        do0.m2304g(str3);
        this.f6730a = str3;
        String str4 = de0Var.f2960c;
        do0.m2304g(str4);
        this.f6731b = str4;
        this.f6733d = str;
        this.f6734e = str2;
    }

    @Override // p000.bc3
    public final String zza() throws JSONException {
        C0372g3 c0372g3;
        int i = C0372g3.f4339c;
        String str = this.f6731b;
        do0.m2304g(str);
        try {
            c0372g3 = new C0372g3(str);
        } catch (IllegalArgumentException unused) {
            c0372g3 = null;
        }
        String str2 = c0372g3 != null ? c0372g3.f4340a : null;
        String str3 = c0372g3 != null ? c0372g3.f4341b : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", this.f6730a);
        if (str2 != null) {
            jSONObject.put("oobCode", str2);
        }
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        String str4 = this.f6733d;
        if (str4 != null) {
            jSONObject.put("idToken", str4);
        }
        String str5 = this.f6734e;
        if (str5 != null) {
            v41.m7879E(jSONObject, "captchaResp", str5);
        } else {
            jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
        }
        return jSONObject.toString();
    }
}
