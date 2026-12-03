package p000;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class wc3 implements cc3 {

    /* JADX INFO: renamed from: a */
    public boolean f13822a;

    /* JADX INFO: renamed from: b */
    public String f13823b;

    /* JADX INFO: renamed from: c */
    public String f13824c;

    /* JADX INFO: renamed from: d */
    public long f13825d;

    /* JADX INFO: renamed from: e */
    public String f13826e;

    /* JADX INFO: renamed from: f */
    public String f13827f;

    /* JADX INFO: renamed from: m */
    public String f13828m;

    /* JADX INFO: renamed from: n */
    public boolean f13829n;

    /* JADX INFO: renamed from: o */
    public String f13830o;

    /* JADX INFO: renamed from: p */
    public String f13831p;

    /* JADX INFO: renamed from: q */
    public String f13832q;

    /* JADX INFO: renamed from: r */
    public String f13833r;

    /* JADX INFO: renamed from: s */
    public String f13834s;

    /* JADX INFO: renamed from: t */
    public String f13835t;

    /* JADX INFO: renamed from: u */
    public ArrayList f13836u;

    /* JADX INFO: renamed from: v */
    public String f13837v;

    /* JADX INFO: renamed from: a */
    public final wh3 m8232a() {
        if (TextUtils.isEmpty(this.f13830o) && TextUtils.isEmpty(this.f13831p)) {
            return null;
        }
        String str = this.f13827f;
        String str2 = this.f13831p;
        String str3 = this.f13830o;
        String str4 = this.f13834s;
        String str5 = this.f13832q;
        do0.m2305h(str, "Must specify a non-empty providerId");
        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            return new wh3(str, str2, str3, null, str4, str5, null);
        }
        pt1.m6581o("Must specify an idToken or an accessToken.");
        return null;
    }

    @Override // p000.cc3
    public final /* bridge */ /* synthetic */ cc3 zza(String str) throws ib3 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f13822a = jSONObject.optBoolean("needConfirmation", false);
            jSONObject.optBoolean("needEmail", false);
            this.f13823b = zk2.m9217a(jSONObject.optString("idToken", null));
            this.f13824c = zk2.m9217a(jSONObject.optString("refreshToken", null));
            this.f13825d = jSONObject.optLong("expiresIn", 0L);
            zk2.m9217a(jSONObject.optString("localId", null));
            this.f13826e = zk2.m9217a(jSONObject.optString("email", null));
            zk2.m9217a(jSONObject.optString("displayName", null));
            zk2.m9217a(jSONObject.optString("photoUrl", null));
            this.f13827f = zk2.m9217a(jSONObject.optString("providerId", null));
            this.f13828m = zk2.m9217a(jSONObject.optString("rawUserInfo", null));
            this.f13829n = jSONObject.optBoolean("isNewUser", false);
            this.f13830o = jSONObject.optString("oauthAccessToken", null);
            this.f13831p = jSONObject.optString("oauthIdToken", null);
            this.f13833r = zk2.m9217a(jSONObject.optString("errorMessage", null));
            this.f13834s = zk2.m9217a(jSONObject.optString("pendingToken", null));
            this.f13835t = zk2.m9217a(jSONObject.optString("tenantId", null));
            this.f13836u = qc3.m6725a(jSONObject.optJSONArray("mfaInfo"));
            this.f13837v = zk2.m9217a(jSONObject.optString("mfaPendingCredential", null));
            this.f13832q = zk2.m9217a(jSONObject.optString("oauthTokenSecret", null));
            return this;
        } catch (NullPointerException | JSONException e) {
            throw v41.m7875A(e, "wc3", str);
        }
    }
}
