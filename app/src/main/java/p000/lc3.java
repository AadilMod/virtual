package p000;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class lc3 implements cc3 {

    /* JADX INFO: renamed from: a */
    public String f7181a;

    /* JADX INFO: renamed from: b */
    public String f7182b;

    /* JADX INFO: renamed from: c */
    public boolean f7183c;

    /* JADX INFO: renamed from: d */
    public long f7184d;

    /* JADX INFO: renamed from: e */
    public ArrayList f7185e;

    /* JADX INFO: renamed from: f */
    public String f7186f;

    @Override // p000.cc3
    public final /* bridge */ /* synthetic */ cc3 zza(String str) throws ib3 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optString("localId", null);
            jSONObject.optString("email", null);
            this.f7181a = jSONObject.optString("idToken", null);
            this.f7182b = jSONObject.optString("refreshToken", null);
            this.f7183c = jSONObject.optBoolean("isNewUser", false);
            this.f7184d = jSONObject.optLong("expiresIn", 0L);
            this.f7185e = qc3.m6725a(jSONObject.optJSONArray("mfaInfo"));
            this.f7186f = jSONObject.optString("mfaPendingCredential", null);
            return this;
        } catch (NullPointerException | JSONException e) {
            throw v41.m7875A(e, "lc3", str);
        }
    }
}
