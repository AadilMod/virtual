package p000;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h83 extends AbstractC0333f1 implements wv2 {
    public static final Parcelable.Creator<h83> CREATOR = new m73(17);

    /* JADX INFO: renamed from: a */
    public final String f4863a;

    /* JADX INFO: renamed from: b */
    public final String f4864b;

    /* JADX INFO: renamed from: c */
    public final String f4865c;

    /* JADX INFO: renamed from: d */
    public final String f4866d;

    /* JADX INFO: renamed from: e */
    public Uri f4867e;

    /* JADX INFO: renamed from: f */
    public final String f4868f;

    /* JADX INFO: renamed from: m */
    public final String f4869m;

    /* JADX INFO: renamed from: n */
    public final boolean f4870n;

    /* JADX INFO: renamed from: o */
    public final String f4871o;

    public h83(nc3 nc3Var) {
        do0.m2306i(nc3Var);
        do0.m2304g("firebase");
        String str = nc3Var.f8366a;
        do0.m2304g(str);
        this.f4863a = str;
        this.f4864b = "firebase";
        this.f4868f = nc3Var.f8367b;
        this.f4865c = nc3Var.f8369d;
        String str2 = nc3Var.f8370e;
        Uri uri = !TextUtils.isEmpty(str2) ? Uri.parse(str2) : null;
        if (uri != null) {
            this.f4866d = uri.toString();
            this.f4867e = uri;
        }
        this.f4870n = nc3Var.f8368c;
        this.f4871o = null;
        this.f4869m = nc3Var.f8372g;
    }

    @Override // p000.wv2
    /* JADX INFO: renamed from: b */
    public final String mo3643b() {
        return this.f4864b;
    }

    /* JADX INFO: renamed from: c */
    public final String m3644c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("userId", this.f4863a);
            jSONObject.putOpt("providerId", this.f4864b);
            jSONObject.putOpt("displayName", this.f4865c);
            jSONObject.putOpt("photoUrl", this.f4866d);
            jSONObject.putOpt("email", this.f4868f);
            jSONObject.putOpt("phoneNumber", this.f4869m);
            jSONObject.putOpt("isEmailVerified", Boolean.valueOf(this.f4870n));
            jSONObject.putOpt("rawUserInfo", this.f4871o);
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new wa3(e);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f4863a, false);
        f40.m2904I(parcel, 2, this.f4864b, false);
        f40.m2904I(parcel, 3, this.f4865c, false);
        f40.m2904I(parcel, 4, this.f4866d, false);
        f40.m2904I(parcel, 5, this.f4868f, false);
        f40.m2904I(parcel, 6, this.f4869m, false);
        f40.m2915V(parcel, 7, 4);
        parcel.writeInt(this.f4870n ? 1 : 0);
        f40.m2904I(parcel, 8, this.f4871o, false);
        f40.m2926d0(parcel, iM2916W);
    }

    public h83(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        this.f4863a = str;
        this.f4864b = str2;
        this.f4868f = str3;
        this.f4869m = str4;
        this.f4865c = str5;
        this.f4866d = str6;
        if (!TextUtils.isEmpty(str6)) {
            this.f4867e = Uri.parse(str6);
        }
        this.f4870n = z;
        this.f4871o = str7;
    }

    public h83(rc3 rc3Var) {
        do0.m2306i(rc3Var);
        this.f4863a = rc3Var.f11467a;
        String str = rc3Var.f11470d;
        do0.m2304g(str);
        this.f4864b = str;
        this.f4865c = rc3Var.f11468b;
        String str2 = rc3Var.f11469c;
        Uri uri = !TextUtils.isEmpty(str2) ? Uri.parse(str2) : null;
        if (uri != null) {
            this.f4866d = uri.toString();
            this.f4867e = uri;
        }
        this.f4868f = rc3Var.f11473g;
        this.f4869m = rc3Var.f11472f;
        this.f4870n = false;
        this.f4871o = rc3Var.f11471e;
    }
}
