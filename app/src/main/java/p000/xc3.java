package p000;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class xc3 implements cc3 {

    /* JADX INFO: renamed from: a */
    public String f14343a;

    /* JADX INFO: renamed from: b */
    public String f14344b;

    /* JADX INFO: renamed from: c */
    public long f14345c;

    /* JADX INFO: renamed from: d */
    public ArrayList f14346d;

    /* JADX INFO: renamed from: e */
    public String f14347e;

    @Override // p000.cc3
    public final /* bridge */ /* synthetic */ cc3 zza(String str) throws ib3 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            zk2.m9217a(jSONObject.optString("localId", null));
            zk2.m9217a(jSONObject.optString("email", null));
            zk2.m9217a(jSONObject.optString("displayName", null));
            this.f14343a = zk2.m9217a(jSONObject.optString("idToken", null));
            zk2.m9217a(jSONObject.optString("photoUrl", null));
            this.f14344b = zk2.m9217a(jSONObject.optString("refreshToken", null));
            this.f14345c = jSONObject.optLong("expiresIn", 0L);
            this.f14346d = qc3.m6725a(jSONObject.optJSONArray("mfaInfo"));
            this.f14347e = jSONObject.optString("mfaPendingCredential", null);
            return this;
        } catch (NullPointerException | JSONException e) {
            throw v41.m7875A(e, "xc3", str);
        }
    }
}
