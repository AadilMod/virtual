package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class sc3 implements bc3 {

    /* JADX INFO: renamed from: a */
    public final String f11921a;

    /* JADX INFO: renamed from: b */
    public final String f11922b;

    /* JADX INFO: renamed from: c */
    public final String f11923c;

    /* JADX INFO: renamed from: d */
    public final String f11924d;

    /* JADX INFO: renamed from: e */
    public final String f11925e;

    public sc3(String str, String str2, String str3, String str4, String str5, int i) {
        switch (i) {
            case 1:
                this.f11921a = str;
                this.f11922b = str2;
                this.f11923c = str3;
                this.f11924d = str4;
                this.f11925e = str5;
                break;
            default:
                do0.m2304g(str);
                this.f11921a = str;
                do0.m2304g(str2);
                this.f11922b = str2;
                this.f11923c = str3;
                this.f11924d = str4;
                this.f11925e = str5;
                break;
        }
    }

    @Override // p000.bc3
    public String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f11921a;
        if (str != null) {
            jSONObject.put("email", str);
        }
        String str2 = this.f11922b;
        if (str2 != null) {
            jSONObject.put("password", str2);
        }
        String str3 = this.f11923c;
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        String str4 = this.f11924d;
        if (str4 != null) {
            v41.m7879E(jSONObject, "captchaResponse", str4);
        } else {
            jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
        }
        String str5 = this.f11925e;
        if (str5 != null) {
            jSONObject.put("idToken", str5);
        }
        return jSONObject.toString();
    }
}
