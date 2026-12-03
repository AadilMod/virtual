package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class tc3 implements cc3 {

    /* JADX INFO: renamed from: a */
    public String f12343a;

    /* JADX INFO: renamed from: b */
    public String f12344b;

    /* JADX INFO: renamed from: c */
    public long f12345c;

    @Override // p000.cc3
    public final /* bridge */ /* synthetic */ cc3 zza(String str) throws ib3 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f12343a = zk2.m9217a(jSONObject.optString("idToken", null));
            zk2.m9217a(jSONObject.optString("displayName", null));
            zk2.m9217a(jSONObject.optString("email", null));
            this.f12344b = zk2.m9217a(jSONObject.optString("refreshToken", null));
            this.f12345c = jSONObject.optLong("expiresIn", 0L);
            return this;
        } catch (NullPointerException | JSONException e) {
            throw v41.m7875A(e, "tc3", str);
        }
    }
}
