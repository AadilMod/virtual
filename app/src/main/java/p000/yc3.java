package p000;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class yc3 implements bc3 {

    /* JADX INFO: renamed from: a */
    public String f14866a;

    /* JADX INFO: renamed from: b */
    public String f14867b;

    /* JADX INFO: renamed from: c */
    public String f14868c;

    /* JADX INFO: renamed from: d */
    public String f14869d;

    /* JADX INFO: renamed from: e */
    public String f14870e;

    /* JADX INFO: renamed from: f */
    public boolean f14871f;

    /* JADX INFO: renamed from: m */
    public String f14872m;

    @Override // p000.bc3
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(this.f14869d)) {
            jSONObject.put("sessionInfo", this.f14867b);
            jSONObject.put("code", this.f14868c);
        } else {
            jSONObject.put("phoneNumber", this.f14866a);
            jSONObject.put("temporaryProof", this.f14869d);
        }
        String str = this.f14870e;
        if (str != null) {
            jSONObject.put("idToken", str);
        }
        if (!this.f14871f) {
            jSONObject.put("operation", 2);
        }
        String str2 = this.f14872m;
        if (str2 != null) {
            jSONObject.put("tenantId", str2);
        }
        return jSONObject.toString();
    }
}
