package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class u12 implements bc3 {

    /* JADX INFO: renamed from: a */
    public final String f12605a;

    /* JADX INFO: renamed from: b */
    public final String f12606b;

    /* JADX INFO: renamed from: c */
    public final String f12607c;

    /* JADX INFO: renamed from: d */
    public final String f12608d;

    public u12(int i, String str, String str2, String str3, String str4) {
        switch (i) {
            case 1:
                do0.m2304g(str);
                this.f12605a = str;
                do0.m2304g(str2);
                this.f12606b = str2;
                this.f12607c = str3;
                this.f12608d = str4;
                break;
            default:
                this.f12605a = str;
                this.f12606b = str2;
                this.f12607c = str3;
                this.f12608d = str4;
                break;
        }
    }

    @Override // p000.bc3
    public String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", this.f12605a);
        jSONObject.put("password", this.f12606b);
        jSONObject.put("returnSecureToken", true);
        String str = this.f12607c;
        if (str != null) {
            jSONObject.put("tenantId", str);
        }
        String str2 = this.f12608d;
        if (str2 != null) {
            v41.m7879E(jSONObject, "captchaResponse", str2);
        } else {
            jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
        }
        return jSONObject.toString();
    }
}
