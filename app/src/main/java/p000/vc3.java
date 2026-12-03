package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class vc3 extends AbstractC0333f1 implements bc3 {
    public static final Parcelable.Creator<vc3> CREATOR = new m73(24);

    /* JADX INFO: renamed from: b */
    public String f13293b;

    /* JADX INFO: renamed from: c */
    public String f13294c;

    /* JADX INFO: renamed from: d */
    public String f13295d;

    /* JADX INFO: renamed from: e */
    public String f13296e;

    /* JADX INFO: renamed from: f */
    public String f13297f;

    /* JADX INFO: renamed from: m */
    public String f13298m;

    /* JADX INFO: renamed from: n */
    public String f13299n;

    /* JADX INFO: renamed from: p */
    public boolean f13301p;

    /* JADX INFO: renamed from: q */
    public String f13302q;

    /* JADX INFO: renamed from: r */
    public String f13303r;

    /* JADX INFO: renamed from: s */
    public String f13304s;

    /* JADX INFO: renamed from: t */
    public String f13305t;

    /* JADX INFO: renamed from: u */
    public boolean f13306u;

    /* JADX INFO: renamed from: v */
    public String f13307v;

    /* JADX INFO: renamed from: a */
    public String f13292a = "http://localhost";

    /* JADX INFO: renamed from: o */
    public boolean f13300o = true;

    public vc3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.f13294c = str;
        this.f13295d = str2;
        this.f13299n = str4;
        this.f13302q = str5;
        this.f13305t = str6;
        this.f13307v = str7;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str5)) {
            pt1.m6581o("idToken, accessToken and authCode cannot all be null");
            throw null;
        }
        do0.m2304g(str3);
        this.f13296e = str3;
        this.f13297f = null;
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append("id_token=");
            sb.append(str);
            sb.append('&');
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append("access_token=");
            sb.append(str2);
            sb.append('&');
        }
        if (!TextUtils.isEmpty(null)) {
            sb.append("identifier=null&");
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("oauth_token_secret=");
            sb.append(str4);
            sb.append('&');
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append("code=");
            sb.append(str5);
            sb.append('&');
        }
        if (!TextUtils.isEmpty(str8)) {
            sb.append("nonce=");
            sb.append(str8);
            sb.append('&');
        }
        this.f13298m = li2.m5071l(sb, "providerId=", str3);
        this.f13301p = true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 2, this.f13292a, false);
        f40.m2904I(parcel, 3, this.f13293b, false);
        f40.m2904I(parcel, 4, this.f13294c, false);
        f40.m2904I(parcel, 5, this.f13295d, false);
        f40.m2904I(parcel, 6, this.f13296e, false);
        f40.m2904I(parcel, 7, this.f13297f, false);
        f40.m2904I(parcel, 8, this.f13298m, false);
        f40.m2904I(parcel, 9, this.f13299n, false);
        boolean z = this.f13300o;
        f40.m2915V(parcel, 10, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f13301p;
        f40.m2915V(parcel, 11, 4);
        parcel.writeInt(z2 ? 1 : 0);
        f40.m2904I(parcel, 12, this.f13302q, false);
        f40.m2904I(parcel, 13, this.f13303r, false);
        f40.m2904I(parcel, 14, this.f13304s, false);
        f40.m2904I(parcel, 15, this.f13305t, false);
        boolean z3 = this.f13306u;
        f40.m2915V(parcel, 16, 4);
        parcel.writeInt(z3 ? 1 : 0);
        f40.m2904I(parcel, 17, this.f13307v, false);
        f40.m2926d0(parcel, iM2916W);
    }

    @Override // p000.bc3
    public final String zza() throws JSONException {
        String str = this.f13304s;
        String str2 = this.f13303r;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoCreate", this.f13301p);
        jSONObject.put("returnSecureToken", this.f13300o);
        String str3 = this.f13293b;
        if (str3 != null) {
            jSONObject.put("idToken", str3);
        }
        String str4 = this.f13298m;
        if (str4 != null) {
            jSONObject.put("postBody", str4);
        }
        String str5 = this.f13305t;
        if (str5 != null) {
            jSONObject.put("tenantId", str5);
        }
        String str6 = this.f13307v;
        if (str6 != null) {
            jSONObject.put("pendingToken", str6);
        }
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("sessionId", str2);
        }
        if (TextUtils.isEmpty(str)) {
            String str7 = this.f13292a;
            if (str7 != null) {
                jSONObject.put("requestUri", str7);
            }
        } else {
            jSONObject.put("requestUri", str);
        }
        jSONObject.put("returnIdpCredential", this.f13306u);
        return jSONObject.toString();
    }
}
