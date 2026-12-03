package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class zc3 implements cc3 {

    /* JADX INFO: renamed from: a */
    public String f15389a;

    /* JADX INFO: renamed from: b */
    public String f15390b;

    /* JADX INFO: renamed from: c */
    public long f15391c;

    /* JADX INFO: renamed from: d */
    public boolean f15392d;

    /* JADX INFO: renamed from: e */
    public String f15393e;

    /* JADX INFO: renamed from: f */
    public String f15394f;

    @Override // p000.cc3
    public final /* bridge */ /* synthetic */ cc3 zza(String str) throws ib3 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f15389a = zk2.m9217a(jSONObject.optString("idToken", null));
            this.f15390b = zk2.m9217a(jSONObject.optString("refreshToken", null));
            this.f15391c = jSONObject.optLong("expiresIn", 0L);
            zk2.m9217a(jSONObject.optString("localId", null));
            this.f15392d = jSONObject.optBoolean("isNewUser", false);
            this.f15393e = zk2.m9217a(jSONObject.optString("temporaryProof", null));
            this.f15394f = zk2.m9217a(jSONObject.optString("phoneNumber", null));
            return this;
        } catch (NullPointerException | JSONException e) {
            throw v41.m7875A(e, "zc3", str);
        }
    }
}
